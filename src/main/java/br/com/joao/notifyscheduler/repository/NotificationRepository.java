package br.com.joao.notifyscheduler.repository;

import br.com.joao.notifyscheduler.entity.Notification;
import br.com.joao.notifyscheduler.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByStatusInAndDateTimeBefore(List<Status> status, LocalDateTime dateTime);
}
