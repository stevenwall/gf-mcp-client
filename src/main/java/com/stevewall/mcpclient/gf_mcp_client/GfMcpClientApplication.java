package com.stevewall.mcpclient.gf_mcp_client;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.google.genai.Chat;

@SpringBootApplication
public class GfMcpClientApplication {

	public static void main(String[] args) {
		SpringApplication.run(GfMcpClientApplication.class, args);
	}

//    @Bean
//    public ChatClient chatClient(ChatClient.Builder chatClientBuilder)
//    {
//        return chatClientBuilder.build();
//    }

    String userPrompt = """
            Find the best gluten free restaurants in Minneapolis, Minnesota and summarize the reviews.
            """;

//    @Bean
//    public CommandLineRunner predefinedQuestions(ChatClient chatClient, ToolCallbackProvider mcpToolProvider)
//    {
//        String tempPrompt = "Tell me a joke about the weather";
//        return args -> System.out.println(chatClient.prompt(tempPrompt)
//                                                  .call()
//                                                  .content());
//    }

}
