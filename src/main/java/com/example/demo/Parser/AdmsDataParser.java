package com.example.demo.Parser;

import com.example.demo.DTO.Response.AttendanceLogResponse;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
@Component

public class AdmsDataParser {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public List<AttendanceLogResponse> parseAttendanceLogs(String deviceSn, String rawBody){
        List<AttendanceLogResponse> Logs = new ArrayList<>();
        if (rawBody == null || rawBody.isBlank()){
            return Logs;
        }
        String[] lines = rawBody.split("\\r?\\n");
        for (String line : lines){
            if(line.isBlank()) continue;
            //Tách các trường dữ liệu bằng dấu Tab
            String[] fields = line.split("\\t");
            //Đảm bảo dòng dữ liệu có đủ các trường tối thiểu
            if (fields.length >= 4){
                AttendanceLogResponse Dto = AttendanceLogResponse.builder()
                        .deviceSn(deviceSn)
                        .employeeId(fields[0].trim())
                        .checkTime(LocalDateTime.parse(fields[1].trim(),FORMATTER))
                        .status(Integer.parseInt(fields[2].trim()))
                        .verifyMode(Integer.parseInt(fields[3].trim()))
                        .build();
                Logs.add(Dto);
            }
        }
        return Logs;
    }
}
