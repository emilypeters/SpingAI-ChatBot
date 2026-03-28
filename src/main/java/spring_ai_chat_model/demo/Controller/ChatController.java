package spring_ai_chat_model.demo.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import spring_ai_chat_model.demo.Service.ChatService;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("ask-me")
    public String getResponse(@RequestParam String userMessage) {
        return chatService.getChatResponse(userMessage);
    }

    @GetMapping("ask-by-prompt")
    public String getPromptResponse(@RequestParam String prompt) {
        return chatService.getPromptResponse(prompt);
    }

    @GetMapping("chat-response")
    public ResponseEntity<String> getModelResponse(@RequestParam String input){
        String response=chatService.getChatResponse(input);
        return ResponseEntity.ok(response);
    }
}
