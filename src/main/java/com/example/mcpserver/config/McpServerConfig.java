package com.example.mcpserver.config;

import com.example.mcpserver.tools.CalculatorService;
import com.example.mcpserver.tools.DateTimeService;
import com.example.mcpserver.tools.TextUtilityService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpServerConfig {

    @Bean
    public ToolCallbackProvider deterministicToolsProvider(
            CalculatorService calculatorService,
            TextUtilityService textUtilityService,
            DateTimeService dateTimeService) {

        return MethodToolCallbackProvider.builder()
                .toolObjects(calculatorService, textUtilityService, dateTimeService)
                .build();
    }
}
