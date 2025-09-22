package com.itzi.mailmcp.Config;

import com.itzi.mailmcp.Tools.EmailUtil;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ToolsConfig {
    @Bean
    public ToolCallbackProvider timeTools(EmailUtil emailUtil) {
        return MethodToolCallbackProvider.builder().toolObjects(emailUtil).build();
    }
}
