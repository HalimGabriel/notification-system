package com.Halim.notification_system.service;

import com.Halim.notification_system.model.Notification;
import com.Halim.notification_system.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    public Notification save(Notification notification) {
        Notification saved = notificationRepository.save(notification);
        redisTemplate.convertAndSend("notifications",
                "{\"id\":" + saved.getId() +
                        ",\"title\":\"" + saved.getTitle() +
                        "\",\"message\":\"" + saved.getMessage() + "\"}");
        return saved;
    }
    public List<Notification> findAll() {
        return notificationRepository.findAll();
    }

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

}
