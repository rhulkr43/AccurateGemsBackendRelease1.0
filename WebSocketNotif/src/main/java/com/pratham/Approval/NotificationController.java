package com.pratham.Approval;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(
	    origins = "http://localhost:3000",
	    allowedHeaders = "*"
	)
public class NotificationController {

    private final SimpMessagingTemplate messagingTemplate;

    public NotificationController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @PostMapping("/notify")
    public void sendNotification() {
        System.out.println("🔥 Notify API called");

        messagingTemplate.convertAndSend(
            "/topic/notifications",
            new NotificationMessage("Category Updated", "New category added")
        );
    }
}

