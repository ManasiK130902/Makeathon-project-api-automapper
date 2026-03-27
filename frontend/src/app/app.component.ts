import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AcceleratorComponent } from './accelerator/accelerator.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, AcceleratorComponent],
  template: `
    <header class="app-header">
      <div class="header-content">
        <div class="logo">
          <span class="logo-icon">⚡</span>
          <div>
            <h1>OBDX UI Accelerator</h1>
            <p>API Auto Mapper</p>
          </div>
        </div>
        <span class="badge">Hackathon POC</span>
      </div>
    </header>
    <main>
      <app-accelerator></app-accelerator>
    </main>
  `,
  styles: [`
    .app-header {
      background: var(--navy);
      color: white;
      padding: 16px 32px;
      border-bottom: 3px solid var(--gold);
    }
    .header-content {
      max-width: 1200px;
      margin: 0 auto;
      display: flex;
      justify-content: space-between;
      align-items: center;
    }
    .logo {
      display: flex;
      align-items: center;
      gap: 12px;
    }
    .logo-icon {
      font-size: 28px;
      background: var(--gold);
      color: var(--navy);
      width: 44px;
      height: 44px;
      display: flex;
      align-items: center;
      justify-content: center;
      border-radius: 10px;
      font-weight: bold;
    }
    .logo h1 {
      font-size: 20px;
      font-weight: 700;
      margin: 0;
    }
    .logo p {
      font-size: 12px;
      opacity: 0.7;
      margin: 0;
    }
    .badge {
      background: var(--gold);
      color: var(--navy);
      padding: 4px 14px;
      border-radius: 20px;
      font-size: 12px;
      font-weight: 600;
    }
    main {
      max-width: 1200px;
      margin: 0 auto;
      padding: 24px 32px;
    }
  `]
})
export class AppComponent {}
