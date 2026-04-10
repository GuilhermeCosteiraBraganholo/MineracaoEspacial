package com.spacemining.mining_service.repository;

import com.spacemining.mining_service.entity.CommandEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommandRepository extends JpaRepository<CommandEntity, Long> {
}
