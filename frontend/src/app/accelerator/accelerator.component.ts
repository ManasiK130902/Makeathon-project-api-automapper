import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AcceleratorService } from './accelerator.service';

@Component({
  selector: 'app-accelerator',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './accelerator.component.html',
  styleUrls: ['./accelerator.component.css']
})
export class AcceleratorComponent {
  jsonInput = '';
  componentName = 'accountDetails';
  activeTab = 'input';
  previewTab = 'form';
  loading = false;
  error = '';
  fieldMappings: any[] = [];
  generatedComponents: any = null;
  backendStatus = 'checking...';

  sampleJson = JSON.stringify({
    accountNumber: "123456789",
    customerName: "John Doe",
    emailAddress: "john@example.com",
    mobileNumber: "9876543210",
    balance: 50000.75,
    accountType: "Savings",
    isActive: true,
    openingDate: "2024-01-15",
    remarks: "Primary account"
  }, null, 2);

  constructor(private service: AcceleratorService) {
    this.checkBackend();
  }

  checkBackend() {
    this.service.healthCheck().subscribe({
      next: () => this.backendStatus = 'connected',
      error: () => this.backendStatus = 'offline'
    });
  }

  loadSample() {
    this.jsonInput = this.sampleJson;
  }

  parseAndGenerate() {
    if (!this.jsonInput.trim()) {
      this.error = 'Please paste JSON data';
      return;
    }

    try {
      JSON.parse(this.jsonInput);
    } catch {
      this.error = 'Invalid JSON format';
      return;
    }

    this.loading = true;
    this.error = '';

    this.service.generateComponents(this.jsonInput, this.componentName).subscribe({
      next: (result) => {
        this.generatedComponents = result;
        this.fieldMappings = result.form?.fieldMappings || [];
        this.activeTab = 'result';
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Backend error. Make sure Spring Boot is running on port 8080.';
        this.loading = false;
      }
    });
  }

  copyCode(code: string) {
    navigator.clipboard.writeText(code);
  }
}
