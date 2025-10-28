package com.example.mcp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class McpJavaServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(McpJavaServerApplication.class, args);
        System.out.println("✅ Java MCP Server running on http://localhost:8080");
    }
}
