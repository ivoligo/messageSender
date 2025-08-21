package com.ivoligo.messagesender.controller;

import com.ivoligo.messagesender.model.MessageRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@Slf4j
@RestController
@RequestMapping("/api")
public class MessageController {

    @Value("${service.receiver.url}")
    private String serverUrl;

    @PostMapping("/send")
    public ResponseEntity<String> send(@RequestBody MessageRequest message) {

        RestTemplate restTemplate = new RestTemplate();

        log.info("Отправляю сообщение: \"{}\" по адресу: {}", message.text(), serverUrl);
        try {
            ResponseEntity<String> response = restTemplate.postForEntity(
                    serverUrl, message, String.class
            );

            log.info("Ответ от получателя: {}", response.getBody());
            return ResponseEntity.ok(response.getBody());
        } catch (Exception ex) {

            log.error("Ошибка при отправке сообщения на сервер {}: {}", serverUrl, ex);
            return ResponseEntity.status(500).body("ОШИБКА: " + ex.getMessage());
        }
    }
}
