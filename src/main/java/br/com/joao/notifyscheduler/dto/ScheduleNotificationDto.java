package br.com.joao.notifyscheduler.dto;

import br.com.joao.notifyscheduler.entity.Channel;
import br.com.joao.notifyscheduler.entity.Notification;
import br.com.joao.notifyscheduler.entity.Status;

import java.time.LocalDateTime;

public record ScheduleNotificationDto(
        LocalDateTime dateTime,
        String destination,
        String message,
        Channel.Values channel
) {
    public Notification toNotification() {
        return new Notification(
                dateTime,
                destination,
                message,
                channel.toChannel(),
                Status.Values.PENDING.toStatus()
        );
    }
}
