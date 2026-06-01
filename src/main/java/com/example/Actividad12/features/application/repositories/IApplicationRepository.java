package com.example.Actividad12.features.application.repositories;

import com.example.Actividad12.features.application.models.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IApplicationRepository extends JpaRepository<Application, Long> {

    Optional<Application> findByApiKey(String apiKey);
}