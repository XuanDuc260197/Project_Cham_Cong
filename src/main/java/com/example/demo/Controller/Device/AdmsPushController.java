package com.example.demo.Controller.Device;

import com.example.demo.DTO.Response.AttendanceLogResponse;
import com.example.demo.Parser.AdmsDataParser;
import com.example.demo.Repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
@RequestMapping("/iclock")
@RequiredArgsConstructor
public class AdmsPushController {
    private final AdmsDataParser parser;
    private final RestClient restClient = RestClient.create();
    private final AttendaneJsonParser attendaneJsonParser;
    private final EmployeeRepository employeeRepository;

    @PostMapping(value = "/cdata", consumes = MediaType.TEXT_PLAIN_VALUE, produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> receiveDeviceData(
            @RequestParam("SN") String serialNumber,
            @RequestParam("table") String table,
            @RequestBody String rawPayload){
        if ("ATTLOG".equalsIgnoreCase(table)){
            // 1. Parse Plain Text to List DTO
            List<AttendanceLogResponse> jsonPayloadList = parser.parseAttendanceLogs(serialNumber, rawPayload);
            // 2. Send to RESTful API JSON standard of master system
            restClient.post()
                    .uri("http://localhost:8080/api/v1/attendances/batch")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(jsonPayloadList)
                    .retrieve()
                    .toBodilessEntity();
        }
        // Must return "OK" in plain text format so the time clock knows it has been received successfully
        return ResponseEntity.ok("OK");
    }
}
