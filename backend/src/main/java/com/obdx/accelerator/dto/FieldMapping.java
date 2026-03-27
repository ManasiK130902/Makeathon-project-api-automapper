package com.obdx.accelerator.dto;

public class FieldMapping {
    private String fieldName;
    private String fieldType;
    private String uiComponent;
    private String label;
    private boolean required;
    private String validation;

    public FieldMapping() {}

    public FieldMapping(String fieldName, String fieldType, String uiComponent, String label, boolean required, String validation) {
        this.fieldName = fieldName;
        this.fieldType = fieldType;
        this.uiComponent = uiComponent;
        this.label = label;
        this.required = required;
        this.validation = validation;
    }

    public String getFieldName() { return fieldName; }
    public void setFieldName(String fieldName) { this.fieldName = fieldName; }
    public String getFieldType() { return fieldType; }
    public void setFieldType(String fieldType) { this.fieldType = fieldType; }
    public String getUiComponent() { return uiComponent; }
    public void setUiComponent(String uiComponent) { this.uiComponent = uiComponent; }
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
    public boolean isRequired() { return required; }
    public void setRequired(boolean required) { this.required = required; }
    public String getValidation() { return validation; }
    public void setValidation(String validation) { this.validation = validation; }
}
