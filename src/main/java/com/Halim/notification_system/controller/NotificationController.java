package com.Halim.notification_system.controller;


import com.Halim.notification_system.model.Notification;
import com.Halim.notification_system.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notification")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @PostMapping
    public ResponseEntity<Notification> createNotification(@RequestBody Notification notification) {
        Notification savedNotification = notificationService.save(notification);
        return new ResponseEntity<>(savedNotification, HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Notification>> findAllNotifications(){
        List<Notification> notifications = notificationService.findAll();
        return ResponseEntity.ok(notifications);
    }

}
