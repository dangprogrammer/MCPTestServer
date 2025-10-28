package com.example.mcp.model;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class McpResponse {
    private String jsonrpc = "2.0";
    private Object id;
    private Object result;
    private Map<String, String> error;

    public McpResponse() {}

    public static McpResponse ok(Object id, Object result) {
        McpResponse r = new McpResponse();
        r.id = id;
        r.result = result;
        return r;
    }

    public static McpResponse error(Object id, String message) {
        McpResponse r = new McpResponse();
        r.id = id;
        r.error = Map.of("message", message);
        return r;
    }

    public String getJsonrpc() { return jsonrpc; }
    public Object getId() { return id; }
    public Object getResult() { return result; }
    public Map<String, String> getError() { return error; }
}
