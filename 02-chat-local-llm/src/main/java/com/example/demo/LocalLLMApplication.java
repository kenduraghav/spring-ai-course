package com.example.demo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class LocalLLMApplication {

    public static void main(String[] args) {
        SpringApplication.run(LocalLLMApplication.class, args);
    }

}


@RestController
@RequestMapping
class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }


    @RequestMapping("/api/chat")
    Output chat(@RequestBody Input input){
        String response = chatClient.prompt(input.prompt()).call().content();
        return new Output(response);
    }



    record Input(String prompt){}
    record Output(String content){}
}
