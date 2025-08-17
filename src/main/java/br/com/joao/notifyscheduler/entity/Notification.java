package br.com.joao.notifyscheduler.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "tb_notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long notificationId;

    private LocalDateTime dateTime;

    private String destination;

    private String message;

    @ManyToOne
    @JoinColumn(name = "channel_id")
    private Channel channel;

    @ManyToOne
    @JoinColumn(name = "status_id")
    private Status status;

    public Notification() {
    }

    public Notification(LocalDateTime dateTime, String destination, String message, Channel channel, Status status) {
        this.dateTime = dateTime;
        this.destination = destination;
        this.message = message;
        this.channel = channel;
        this.status = status;
    }

    public Long getNotificationId() {
        return notificationId;
    }

    public Notification setNotificationId(Long notificationId) {
        this.notificationId = notificationId;
        return this;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public Notification setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
        return this;
    }

    public String getDestination() {
        return destination;
    }

    public Notification setDestination(String destination) {
        this.destination = destination;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public Notification setMessage(String message) {
        this.message = message;
        return this;
    }

    public Channel getChannel() {
        return channel;
    }

    public Notification setChannel(Channel channel) {
        this.channel = channel;
        return this;
    }

    public Status getStatus() {
        return status;
    }

    public Notification setStatus(Status status) {
        this.status = status;
        return this;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof Notification that)) return false;
        return Objects.equals(getNotificationId(), that.getNotificationId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getNotificationId());
    }
}
