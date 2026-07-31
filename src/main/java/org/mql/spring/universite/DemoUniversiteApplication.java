package org.mql.spring.universite;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoUniversiteApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoUniversiteApplication.class, args);
	}

	@Bean
    public ToolCallbackProvider universityToolsProvider(UniversityTools tools) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(tools)
                .build();
    }
}
