package com.obdx.accelerator.dto;

import java.util.List;

public class GeneratedComponent {
    private String componentName;
    private String componentType;
    private String htmlTemplate;
    private String typescriptCode;
    private String cssCode;
    private List<FieldMapping> fieldMappings;

    public GeneratedComponent() {}

    public String getComponentName() { return componentName; }
    public void setComponentName(String componentName) { this.componentName = componentName; }
    public String getComponentType() { return componentType; }
    public void setComponentType(String componentType) { this.componentType = componentType; }
    public String getHtmlTemplate() { return htmlTemplate; }
    public void setHtmlTemplate(String htmlTemplate) { this.htmlTemplate = htmlTemplate; }
    public String getTypescriptCode() { return typescriptCode; }
    public void setTypescriptCode(String typescriptCode) { this.typescriptCode = typescriptCode; }
    public String getCssCode() { return cssCode; }
    public void setCssCode(String cssCode) { this.cssCode = cssCode; }
    public List<FieldMapping> getFieldMappings() { return fieldMappings; }
    public void setFieldMappings(List<FieldMapping> fieldMappings) { this.fieldMappings = fieldMappings; }
}
