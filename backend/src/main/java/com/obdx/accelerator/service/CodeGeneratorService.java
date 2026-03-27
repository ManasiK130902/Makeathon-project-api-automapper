package com.obdx.accelerator.service;

import com.obdx.accelerator.dto.FieldMapping;
import com.obdx.accelerator.dto.GeneratedComponent;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CodeGeneratorService {

    public GeneratedComponent generateFormComponent(String componentName, List<FieldMapping> fields) {
        GeneratedComponent component = new GeneratedComponent();
        component.setComponentName(componentName);
        component.setComponentType("FORM");
        component.setFieldMappings(fields);
        component.setHtmlTemplate(generateFormHtml(componentName, fields));
        component.setTypescriptCode(generateFormTs(componentName, fields));
        component.setCssCode(generateFormCss(componentName));
        return component;
    }

    public GeneratedComponent generateTableComponent(String componentName, List<FieldMapping> fields) {
        GeneratedComponent component = new GeneratedComponent();
        component.setComponentName(componentName);
        component.setComponentType("TABLE");
        component.setFieldMappings(fields);
        component.setHtmlTemplate(generateTableHtml(componentName, fields));
        component.setTypescriptCode(generateTableTs(componentName, fields));
        component.setCssCode(generateTableCss(componentName));
        return component;
    }

    private String generateFormHtml(String name, List<FieldMapping> fields) {
        StringBuilder sb = new StringBuilder();
        sb.append("<div class=\"obdx-form-container\">\n");
        sb.append("  <h2>").append(camelToTitle(name)).append("</h2>\n");
        sb.append("  <form [formGroup]=\"").append(name).append("Form\" (ngSubmit)=\"onSubmit()\">\n");

        for (FieldMapping f : fields) {
            sb.append("    <div class=\"form-group\">\n");
            sb.append("      <label for=\"").append(f.getFieldName()).append("\">").append(f.getLabel()).append("</label>\n");

            switch (f.getUiComponent()) {
                case "textarea":
                    sb.append("      <textarea formControlName=\"").append(f.getFieldName()).append("\" id=\"").append(f.getFieldName()).append("\" rows=\"3\"></textarea>\n");
                    break;
                case "dropdown":
                    sb.append("      <select formControlName=\"").append(f.getFieldName()).append("\" id=\"").append(f.getFieldName()).append("\">\n");
                    sb.append("        <option value=\"\">Select ").append(f.getLabel()).append("</option>\n");
                    sb.append("      </select>\n");
                    break;
                case "toggle":
                    sb.append("      <input type=\"checkbox\" formControlName=\"").append(f.getFieldName()).append("\" id=\"").append(f.getFieldName()).append("\" />\n");
                    break;
                case "datepicker":
                    sb.append("      <input type=\"date\" formControlName=\"").append(f.getFieldName()).append("\" id=\"").append(f.getFieldName()).append("\" />\n");
                    break;
                case "number-input":
                case "currency-input":
                    sb.append("      <input type=\"number\" formControlName=\"").append(f.getFieldName()).append("\" id=\"").append(f.getFieldName()).append("\" />\n");
                    break;
                default:
                    sb.append("      <input type=\"text\" formControlName=\"").append(f.getFieldName()).append("\" id=\"").append(f.getFieldName()).append("\" />\n");
                    break;
            }

            if (f.isRequired()) {
                sb.append("      <span class=\"error\" *ngIf=\"").append(name).append("Form.get('").append(f.getFieldName()).append("')?.invalid\">").append(f.getLabel()).append(" is required</span>\n");
            }
            sb.append("    </div>\n");
        }

        sb.append("    <button type=\"submit\" [disabled]=\"").append(name).append("Form.invalid\">Submit</button>\n");
        sb.append("  </form>\n");
        sb.append("</div>\n");
        return sb.toString();
    }

    private String generateFormTs(String name, List<FieldMapping> fields) {
        StringBuilder sb = new StringBuilder();
        sb.append("import { Component, OnInit } from '@angular/core';\n");
        sb.append("import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';\n");
        sb.append("import { CommonModule } from '@angular/common';\n\n");
        sb.append("@Component({\n");
        sb.append("  selector: 'app-").append(toKebab(name)).append("',\n");
        sb.append("  standalone: true,\n");
        sb.append("  imports: [CommonModule, ReactiveFormsModule],\n");
        sb.append("  templateUrl: './").append(toKebab(name)).append(".component.html',\n");
        sb.append("  styleUrls: ['./").append(toKebab(name)).append(".component.css']\n");
        sb.append("})\n");
        sb.append("export class ").append(capitalize(name)).append("Component implements OnInit {\n");
        sb.append("  ").append(name).append("Form!: FormGroup;\n\n");
        sb.append("  constructor(private fb: FormBuilder) {}\n\n");
        sb.append("  ngOnInit(): void {\n");
        sb.append("    this.").append(name).append("Form = this.fb.group({\n");

        for (int i = 0; i < fields.size(); i++) {
            FieldMapping f = fields.get(i);
            String validators = f.isRequired() ? "[Validators.required]" : "[]";
            sb.append("      ").append(f.getFieldName()).append(": ['', ").append(validators).append("]");
            if (i < fields.size() - 1) sb.append(",");
            sb.append("\n");
        }

        sb.append("    });\n");
        sb.append("  }\n\n");
        sb.append("  onSubmit(): void {\n");
        sb.append("    if (this.").append(name).append("Form.valid) {\n");
        sb.append("      console.log('Form Data:', this.").append(name).append("Form.value);\n");
        sb.append("    }\n");
        sb.append("  }\n");
        sb.append("}\n");
        return sb.toString();
    }

    private String generateTableHtml(String name, List<FieldMapping> fields) {
        StringBuilder sb = new StringBuilder();
        sb.append("<div class=\"obdx-table-container\">\n");
        sb.append("  <h2>").append(camelToTitle(name)).append(" List</h2>\n");
        sb.append("  <table>\n");
        sb.append("    <thead>\n      <tr>\n");
        for (FieldMapping f : fields) {
            sb.append("        <th>").append(f.getLabel()).append("</th>\n");
        }
        sb.append("      </tr>\n    </thead>\n");
        sb.append("    <tbody>\n");
        sb.append("      <tr *ngFor=\"let item of data\">\n");
        for (FieldMapping f : fields) {
            sb.append("        <td>{{ item.").append(f.getFieldName()).append(" }}</td>\n");
        }
        sb.append("      </tr>\n");
        sb.append("    </tbody>\n");
        sb.append("  </table>\n");
        sb.append("</div>\n");
        return sb.toString();
    }

    private String generateTableTs(String name, List<FieldMapping> fields) {
        StringBuilder sb = new StringBuilder();
        sb.append("import { Component, Input } from '@angular/core';\n");
        sb.append("import { CommonModule } from '@angular/common';\n\n");
        sb.append("@Component({\n");
        sb.append("  selector: 'app-").append(toKebab(name)).append("-table',\n");
        sb.append("  standalone: true,\n");
        sb.append("  imports: [CommonModule],\n");
        sb.append("  templateUrl: './").append(toKebab(name)).append("-table.component.html',\n");
        sb.append("  styleUrls: ['./").append(toKebab(name)).append("-table.component.css']\n");
        sb.append("})\n");
        sb.append("export class ").append(capitalize(name)).append("TableComponent {\n");
        sb.append("  @Input() data: any[] = [];\n");
        sb.append("}\n");
        return sb.toString();
    }

    private String generateFormCss(String name) {
        return ".obdx-form-container {\n  max-width: 600px;\n  margin: 20px auto;\n  padding: 24px;\n  border: 1px solid #ddd;\n  border-radius: 8px;\n  background: #fff;\n}\n\n.form-group {\n  margin-bottom: 16px;\n}\n\n.form-group label {\n  display: block;\n  font-weight: 600;\n  margin-bottom: 4px;\n  color: #1a2744;\n}\n\n.form-group input,\n.form-group select,\n.form-group textarea {\n  width: 100%;\n  padding: 8px 12px;\n  border: 1px solid #ccc;\n  border-radius: 4px;\n  font-size: 14px;\n}\n\n.error {\n  color: #e53e3e;\n  font-size: 12px;\n}\n\nbutton[type='submit'] {\n  background: #1a2744;\n  color: #f5c518;\n  padding: 10px 24px;\n  border: none;\n  border-radius: 4px;\n  font-weight: 600;\n  cursor: pointer;\n}\n\nbutton[type='submit']:hover {\n  background: #0f1a30;\n}\n";
    }

    private String generateTableCss(String name) {
        return ".obdx-table-container {\n  margin: 20px auto;\n  max-width: 900px;\n  padding: 24px;\n}\n\ntable {\n  width: 100%;\n  border-collapse: collapse;\n}\n\nth {\n  background: #1a2744;\n  color: #f5c518;\n  padding: 10px 14px;\n  text-align: left;\n  font-weight: 600;\n}\n\ntd {\n  padding: 10px 14px;\n  border-bottom: 1px solid #e2e8f0;\n}\n\ntr:hover {\n  background: #f7fafc;\n}\n";
    }

    private String camelToTitle(String s) {
        return s.replaceAll("([A-Z])", " $1").trim();
    }

    private String toKebab(String s) {
        return s.replaceAll("([A-Z])", "-$1").toLowerCase().replaceAll("^-", "");
    }

    private String capitalize(String s) {
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }
}
