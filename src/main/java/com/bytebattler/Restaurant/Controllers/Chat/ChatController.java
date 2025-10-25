package com.bytebattler.Restaurant.Controllers.Chat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.Message;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ChatController {

	@Autowired
	private SimpMessagingTemplate messagingTemplate;

	// Endpoint to retrieve chat history or other data if needed
	@GetMapping("/chat/history")
	public List<String> getChatHistory() {
		// Implement logic to retrieve chat history
		return new ArrayList<>();
	}

	// WebSocket message handling
	@MessageMapping("/chat")
	@SendTo("/topic/messages")
	public Message send(Message message) {
		return message;
	}

	// To send a message programmatically to a specific topic
	public void sendMessageToUser(String message) {
		messagingTemplate.convertAndSend("/topic/messages", message);
	}
}
