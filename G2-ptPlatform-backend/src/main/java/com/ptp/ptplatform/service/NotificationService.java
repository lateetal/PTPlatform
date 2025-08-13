package com.ptp.ptplatform.service;

import com.ptp.ptplatform.entity.Notification;
import java.util.List;

public interface NotificationService {
    void saveNotification(Notification notification);
    List<Notification> listByUser(String userId);
    Notification markAsRead(Integer id);
}