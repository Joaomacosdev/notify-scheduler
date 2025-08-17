package br.com.joao.notifyscheduler.service;

import br.com.joao.notifyscheduler.dto.ScheduleNotificationDto;
import br.com.joao.notifyscheduler.entity.Notification;
import br.com.joao.notifyscheduler.entity.Status;
import br.com.joao.notifyscheduler.repository.NotificationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Transactional(readOnly = false)
    public void scheduleNotification(ScheduleNotificationDto dto) {
        notificationRepository.save(dto.toNotification());
    }

    @Transactional(readOnly = true)
    public Optional<Notification> findById(Long id) {
        return notificationRepository.findById(id);
    }

    @Transactional(readOnly = false)
    public void cancelNotification(Long notificationId) {
        var notification = notificationRepository.findById(notificationId);

        if (notification.isPresent()) {
            notification.get().setStatus(Status.Values.CANCELED.toStatus());
            notificationRepository.save(notification.get());
        }

    }

    public void checkAndSend(LocalDateTime dateTime) {
       var notification = notificationRepository.findByStatusInAndDateTimeBefore(
                List.of(
                        Status.Values.PENDING.toStatus(),
                        Status.Values.ERROR.toStatus()

                ),
                dateTime
        );

        notification.forEach(sendNotification());
    }

    private  Consumer<Notification> sendNotification() {
        return n -> {
            n.setStatus(Status.Values.SUCCESS.toStatus());
            notificationRepository.save(n);
        };
    }
}
