package com.obdx.accelerator.dto;

public class ApiSchemaRequest {
    private String jsonSchema;
    private String apiUrl;
    private String componentType; // FORM, TABLE, BOTH

    public ApiSchemaRequest() {}

    public String getJsonSchema() { return jsonSchema; }
    public void setJsonSchema(String jsonSchema) { this.jsonSchema = jsonSchema; }
    public String getApiUrl() { return apiUrl; }
    public void setApiUrl(String apiUrl) { this.apiUrl = apiUrl; }
    public String getComponentType() { return componentType; }
    public void setComponentType(String componentType) { this.componentType = componentType; }
}
