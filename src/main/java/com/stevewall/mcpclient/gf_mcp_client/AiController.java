package com.stevewall.mcpclient.gf_mcp_client;

import java.util.Arrays;
import java.util.Map;
import java.util.Random;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class AiController
{
    private static final Logger log = LoggerFactory.getLogger(AiController.class);

    private final ChatClient chatClient;

    public AiController(ChatClient.Builder chatClientBuilder, ToolCallbackProvider tools)
    {
        Arrays.stream(tools.getToolCallbacks()).forEach(t -> {
            log.info("Tool Callback {}", t.getToolDefinition());
        });

        this.chatClient = chatClientBuilder
                .defaultToolCallbacks(tools)
                .build();
    }

    @GetMapping(path = "/steve", produces = "text/plain")
    @ResponseStatus(HttpStatus.OK)
    public String steve()
    {
        return "Hello Steve";
    }

    @GetMapping("/ai")
    String generation(String userInput)
    {
        userInput = "What are some Gluten Free French restaurants in Minneapolis MN";
//        String response = this.chatClient.prompt()
//                .user(userInput)
//                .call()
//                .content();

        // This is using the Google Gemini Library - This works!
        // Commenting out since proven to work
//        Client client = new Client();
//        GenerateContentResponse responseGoogle =
//                client.models.generateContent(
//                        "gemini-2.5-flash",
//                        "Tell me a joke about the weather",
//                        null
//                );
//        System.out.println(responseGoogle.text());


        String response = this.chatClient.prompt(
                new Prompt(
                        userInput,
                        GoogleGenAiChatOptions.builder().temperature(0.4)
                                .build()
                )
        )
                .toolContext(Map.of("progressToken", "token-" + new Random().nextInt()))
                .call()
        .content();

        System.out.println("\n\n" + response);
        return response;
    }
}
