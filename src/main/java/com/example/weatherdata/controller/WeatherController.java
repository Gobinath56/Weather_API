package com.example.weatherdata.controller;

import com.example.weatherdata.model.Weather;
import com.example.weatherdata.service.CsvService;
import com.example.weatherdata.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private CsvService csvService;

    @Autowired
    private WeatherService weatherService;

    // ✅ Upload CSV file
    @PostMapping("/upload")
    public String uploadCsv(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return "❌ Please upload a valid CSV file!";
        }

        csvService.readCsvAndSave(file);
        return "✅ CSV uploaded and saved successfully!";
    }

    // ✅ Search by date with pagination
    @GetMapping("/search/date")
    public Page<Weather> searchByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return weatherService.searchByDate(date, page, size);
    }

    // ✅ Search by condition with pagination
    @GetMapping("/search/condition")
    public Page<Weather> searchByCondition(
            @RequestParam String condition,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return weatherService.searchByCondition(condition, page, size);
    }

    // ✅ Optional: get all weather data with pagination
    @GetMapping("/all")
    public Page<Weather> getAllWeather(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return weatherService.getAllWeather(page, size);
    }
}
