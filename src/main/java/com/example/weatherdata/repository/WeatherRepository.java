package com.example.weatherdata.repository;

import com.example.weatherdata.model.Weather;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface WeatherRepository extends JpaRepository<Weather, Long> {

    // ✅ With pagination
    Page<Weather> findByDateTimeBetween(LocalDateTime start, LocalDateTime end, Pageable pageable);

    Page<Weather> findByWeatherConditionContainingIgnoreCase(String condition, Pageable pageable);
}
