package com.example.demo.DTO.Response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data
public class AttendanceLogResponse {
    @JsonProperty("device_sn")
    private String deviceSn;

    @JsonProperty("employee_id")
    private  String employeeId;

    @JsonProperty("check_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime checkTime;

    @JsonProperty("status")
    private Integer status; // 0: Check-in, 1: Check-out...

    @JsonProperty("verify_mode")
    private Integer verifyMode; // 1: Fingerprint, 15: Face_Id...
}
