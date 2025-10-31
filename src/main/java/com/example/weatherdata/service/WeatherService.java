package com.example.weatherdata.service;

import com.example.weatherdata.model.Weather;
import com.example.weatherdata.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
public class WeatherService {

    @Autowired
    private WeatherRepository weatherRepository;

    // ✅ Search by date with pagination
    public Page<Weather> searchByDate(LocalDate date, int page, int size) {
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.atTime(LocalTime.MAX);
        Pageable pageable = PageRequest.of(page, size);
        return weatherRepository.findByDateTimeBetween(start, end, pageable);
    }

    // ✅ Search by condition with pagination
    public Page<Weather> searchByCondition(String condition, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return weatherRepository.findByWeatherConditionContainingIgnoreCase(condition, pageable);
    }

    // ✅ Optional: get all records with pagination
    public Page<Weather> getAllWeather(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return weatherRepository.findAll(pageable);
    }
}
