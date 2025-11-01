package br.com.fiap.springai.langchain4j;

import br.com.fiap.springai.dto.PromptDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/langchain4j")
public class Lang4jChatController {
    private final Lang4jChatService lang4jChatService;
    public Lang4jChatController(Lang4jChatService lang4jChatService){
        this.lang4jChatService = lang4jChatService;
    }

    @PostMapping("/generate")
    public ResponseEntity<Map> generate(@RequestBody PromptDTO promptDTO){
        return new ResponseEntity<>(Map.of("ollama", lang4jChatService.rum(promptDTO.userPrompt())), HttpStatus.OK);
        
    }
}
