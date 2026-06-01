package com.example.Actividad12.features.logs.repositories;

import com.example.Actividad12.features.logs.models.Log;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ILogRepository extends JpaRepository<Log, Long> {

    List<Log> findByApplication_Id(Long appId);

    List<Log> findByCreatedAtBetween(LocalDateTime desde, LocalDateTime hasta);

    List<Log> findByApplication_IdAndCreatedAtBetween(Long appId, LocalDateTime desde, LocalDateTime hasta);
}