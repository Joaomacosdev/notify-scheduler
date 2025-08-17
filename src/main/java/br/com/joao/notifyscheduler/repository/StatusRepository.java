package br.com.joao.notifyscheduler.repository;

import br.com.joao.notifyscheduler.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatusRepository extends JpaRepository<Status, Long> {
}
