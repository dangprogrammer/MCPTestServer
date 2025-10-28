package com.example.mcp.controller;

import com.example.mcp.model.McpRequest;
import com.example.mcp.model.McpResponse;
import com.example.mcp.model.McpToolResult;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class McpController {

    @PostMapping("/")
    public McpResponse handleRequest(@RequestBody McpRequest request) {
        String method = request.getMethod();

        switch (method) {
            case "mcp.handshake":
                return McpResponse.ok(request.getId(), Map.of(
                        "serverMetadata", Map.of(
                                "name", "Java MCP Server",
                                "version", "0.1.0"
                        ),
                        "tools", Map.of(
                                "echo", Map.of("description", "Echo input text back to you")
                        )
                ));

            case "tool.invoke":
                String tool = request.getParams().get("tool").asText();
                var input = request.getParams().get("input");

                if ("echo".equals(tool)) {
                    return McpResponse.ok(request.getId(), new McpToolResult(input));
                } else {
                    return McpResponse.error(request.getId(), "Unknown tool: " + tool);
                }

            default:
                return McpResponse.error(request.getId(), "Unsupported method: " + method);
        }
    }
}
