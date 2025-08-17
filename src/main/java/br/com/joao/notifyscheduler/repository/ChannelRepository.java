package br.com.joao.notifyscheduler.repository;

import br.com.joao.notifyscheduler.entity.Channel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChannelRepository extends JpaRepository<Channel, Long> {
}
