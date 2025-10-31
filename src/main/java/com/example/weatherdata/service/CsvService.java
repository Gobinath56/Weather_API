package com.example.weatherdata.service;

import com.example.weatherdata.model.Weather;
import com.example.weatherdata.repository.WeatherRepository;
import com.opencsv.CSVReader;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReaderBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class CsvService {

    @Autowired
    private WeatherRepository repository;

    public String readCsvAndSave(MultipartFile file) {
        try {
            // Use comma as the separator
            CSVReader reader = new CSVReaderBuilder(new InputStreamReader(file.getInputStream()))
                    .withCSVParser(new CSVParserBuilder().withSeparator(',').build())
                    .build();

            String[] line;
            List<Weather> dataList = new ArrayList<>();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

            boolean isFirst = true;

            while ((line = reader.readNext()) != null) {
                // Skip header
                if (isFirst && line[0].toLowerCase().contains("datetime")) {
                    isFirst = false;
                    continue;
                }

                if (line.length < 5) continue;

                try {
                    Weather data = new Weather();
                    data.setDateTime(LocalDateTime.parse(line[0].trim(), formatter));
                    data.setWeatherCondition(line[1].trim());
                    data.setTemperature(Double.parseDouble(line[2].trim()));
                    data.setHumidity(Double.parseDouble(line[3].trim()));
                    data.setPressure(Double.parseDouble(line[4].trim()));
                    dataList.add(data);
                } catch (Exception e) {
                    System.out.println("Skipping bad row: " + String.join(",", line));
                }
            }

            repository.saveAll(dataList);
            return "✅ " + dataList.size() + " records saved successfully to MySQL.";

        } catch (Exception e) {
            e.printStackTrace();
            return "❌ Error while reading CSV: " + e.getMessage();
        }
    }


}
