package com.example.mcp.model;

import com.fasterxml.jackson.databind.JsonNode;

public class McpToolResult {
    private JsonNode output;

    public McpToolResult(JsonNode output) {
        this.output = output;
    }

    public JsonNode getOutput() {
        return output;
    }

    public void setOutput(JsonNode output) {
        this.output = output;
    }
}
