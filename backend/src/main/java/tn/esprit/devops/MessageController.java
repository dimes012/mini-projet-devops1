package tn.esprit.devops;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MessageController {

    private final MessageRepository repository;

    public MessageController(MessageRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/hello")
    public Map<String, String> hello() {
        return Map.of("message", "Bonjour depuis le backend Spring Boot !");
    }

    @GetMapping("/messages")
    public List<Message> list() {
        return repository.findAll();
    }

    @PostMapping("/messages")
    public Message add(@RequestBody Message message) {
        return repository.save(new Message(message.getText()));
    }
}
