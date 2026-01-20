//package com.example.syntheticmonitoring.controller;
//
//import com.example.syntheticmonitoring.dto.*;
//import com.example.syntheticmonitoring.entity.ApiMonitor;
//import com.example.syntheticmonitoring.service.ApiExecutionService;
//import com.example.syntheticmonitoring.service.MonitorService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.UUID;
//
//@RestController
//@RequestMapping("/api/monitors")
//public class MonitorController {
//
//    private final MonitorService service;
//    private final ApiExecutionService apiExecutionService;
//
//    public MonitorController(MonitorService service, ApiExecutionService apiExecutionService) {
//        this.service = service;
//        this.apiExecutionService = apiExecutionService;
//    }
//
//    /* -------- CREATE -------- */
//
//    @PostMapping("/single")
//    public ResponseEntity<UUID> createSingle(@RequestBody SingleMonitorRequest req) {
//        return ResponseEntity.ok(service.createSingle(req));
//    }
//
//    @PostMapping("/multi")
//    public ResponseEntity<UUID> createMulti(@RequestBody MultiMonitorRequest req) {
//        return ResponseEntity.ok(service.createMulti(req));
//    }
//
//    /* -------- READ -------- */
//
//    @GetMapping
//    public ResponseEntity<List<MonitorResponse>> getAll() {
//        return ResponseEntity.ok(service.getAll());
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<MonitorResponse> getById(@PathVariable UUID id) {
//        return ResponseEntity.ok(service.getById(id));
//    }
//
//    /* -------- UPDATE -------- */
//
//    @PutMapping("/{id}")
//    public ResponseEntity<Void> update(@PathVariable UUID id, @RequestBody UpdateMonitorRequest req) {
//        service.update(id, req);
//        return ResponseEntity.noContent().build();
//    }
//
//    /* -------- DELETE -------- */
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> delete(@PathVariable UUID id) {
//        service.delete(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    /* -------- TRIGGER API -------- */
//
//    @PostMapping("/trigger/{id}")
//    public ResponseEntity<List<StepExecutionResult>> triggerMonitor(@PathVariable UUID id) {
//        ApiMonitor monitor = service.getMonitorEntityById(id);
//        List<StepExecutionResult> results = service.triggerMonitor(monitor, apiExecutionService);
//        return ResponseEntity.ok(results);
//    }
//}


//
//
//package com.example.syntheticmonitoring.controller;
//
//import com.example.syntheticmonitoring.dto.*;
//import com.example.syntheticmonitoring.entity.ApiMonitor;
//import com.example.syntheticmonitoring.service.ApiExecutionService;
//import com.example.syntheticmonitoring.service.MonitorService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.*;
//
//@RestController
//@RequestMapping("/api/monitors")
//public class MonitorController {
//
//    private final MonitorService service;
//    private final ApiExecutionService apiExecutionService;
//
//    public MonitorController(MonitorService service, ApiExecutionService apiExecutionService) {
//        this.service = service;
//        this.apiExecutionService = apiExecutionService;
//    }
//
//    /* -------- CREATE -------- */
//
//    @PostMapping("/single")
//    public ResponseEntity<UUID> createSingle(@RequestBody SingleMonitorRequest req) {
//        return ResponseEntity.ok(service.createSingle(req));
//    }
//
//    @PostMapping("/multi")
//    public ResponseEntity<UUID> createMulti(@RequestBody MultiMonitorRequest req) {
//        return ResponseEntity.ok(service.createMulti(req));
//    }
//
//    /* -------- READ -------- */
//
//    @GetMapping
//    public ResponseEntity<List<MonitorResponse>> getAll() {
//        return ResponseEntity.ok(service.getAll());
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<MonitorResponse> getById(@PathVariable UUID id) {
//        return ResponseEntity.ok(service.getById(id));
//    }
//
//    /* -------- UPDATE -------- */
//
//    @PutMapping("/{id}")
//    public ResponseEntity<Void> update(@PathVariable UUID id, @RequestBody UpdateMonitorRequest req) {
//        service.update(id, req);
//        return ResponseEntity.noContent().build();
//    }
//
//    /* -------- DELETE -------- */
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> delete(@PathVariable UUID id) {
//        service.delete(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    /* -------- TRIGGER MONITOR -------- */
//
//    @PostMapping("/trigger/{id}")
//    public ResponseEntity<Map<String, Object>> triggerMonitor(@PathVariable UUID id) {
//        ApiMonitor monitor = service.getMonitorEntityById(id);
//
//        List<StepExecutionResult> results = service.triggerMonitor(monitor, apiExecutionService);
//
//        Map<String, Object> response = new HashMap<>();
//        response.put("monitorId", monitor.getId());
//        response.put("monitorName", monitor.getName());
//        response.put("monitorType", monitor.getType().name());
//        response.put("frequencySeconds", monitor.getFrequencySeconds());
//        response.put("enabled", monitor.getEnabled());
//        response.put("steps", results);
//
//        return ResponseEntity.ok(response);
//    }
//
//
//
//}






//package com.example.syntheticmonitoring.controller;
//
//import com.example.syntheticmonitoring.dto.*;
//import com.example.syntheticmonitoring.entity.ApiMonitor;
//import com.example.syntheticmonitoring.service.ApiExecutionService;
//import com.example.syntheticmonitoring.service.MonitorService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.*;
//
//@RestController
//@RequestMapping("/api/monitors")
//public class MonitorController {
//
//    private final MonitorService service;
//    private final ApiExecutionService apiExecutionService;
//
//    public MonitorController(MonitorService service, ApiExecutionService apiExecutionService) {
//        this.service = service;
//        this.apiExecutionService = apiExecutionService;
//    }
//
//    /* -------- CREATE -------- */
//
//    @PostMapping("/single")
//    public ResponseEntity<UUID> createSingle(@RequestBody SingleMonitorRequest req) {
//        return ResponseEntity.ok(service.createSingle(req));
//    }
//
//    @PostMapping("/multi")
//    public ResponseEntity<UUID> createMulti(@RequestBody MultiMonitorRequest req) {
//        return ResponseEntity.ok(service.createMulti(req));
//    }
//
//    /* -------- READ -------- */
//
//    @GetMapping
//    public ResponseEntity<List<MonitorResponse>> getAll() {
//        return ResponseEntity.ok(service.getAll());
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<MonitorResponse> getById(@PathVariable UUID id) {
//        return ResponseEntity.ok(service.getById(id));
//    }
//
//    /* -------- UPDATE -------- */
//
//    @PutMapping("/{id}")
//    public ResponseEntity<Void> update(@PathVariable UUID id, @RequestBody UpdateMonitorRequest req) {
//        service.update(id, req);
//        return ResponseEntity.noContent().build();
//    }
//
//    /* -------- DELETE -------- */
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> delete(@PathVariable UUID id) {
//        service.delete(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    /* -------- TRIGGER MONITOR -------- */
//
//    @PostMapping("/trigger/{id}")
//    public ResponseEntity<Map<String, Object>> triggerMonitor(@PathVariable UUID id) {
//        // 1️⃣ Get monitor entity
//        ApiMonitor monitor = service.getMonitorEntityById(id);
//
//        // 2️⃣ Execute all steps and get StepExecutionResult list
//        List<StepExecutionResult> results = service.triggerMonitor(monitor, apiExecutionService);
//
//        // 3️⃣ Automatically log the structured monitor execution to file
//        apiExecutionService.logMonitorExecution(monitor, results);
//
//        // 4️⃣ Build response to return via API
//        Map<String, Object> response = apiExecutionService.buildMonitorExecutionLog(monitor, results);
//
//        return ResponseEntity.ok(response);
//    }
//
//}
//


package com.example.syntheticmonitoring.controller;

import com.example.syntheticmonitoring.dto.*;
import com.example.syntheticmonitoring.entity.ApiMonitor;
import com.example.syntheticmonitoring.service.ApiExecutionService;
import com.example.syntheticmonitoring.service.MonitorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.*;

@RestController
@RequestMapping("/api/monitors")
public class MonitorController {

    private final MonitorService service;
    private final ApiExecutionService apiExecutionService;

    public MonitorController(MonitorService service, ApiExecutionService apiExecutionService) {
        this.service = service;
        this.apiExecutionService = apiExecutionService;
    }

    /* -------- CREATE -------- */
    @PostMapping("/single")
    public ResponseEntity<?> createSingle(@RequestBody SingleMonitorRequest req) {
        try {
            UUID id = service.createSingle(req);
            return ResponseEntity.ok(id);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to create or schedule monitor: " + e.getMessage());
        }
    }

    @PostMapping("/multi")
    public ResponseEntity<?> createMulti(@RequestBody MultiMonitorRequest req) {
        try {
            UUID id = service.createMulti(req);
            return ResponseEntity.ok(id);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to create or schedule monitor: " + e.getMessage());
        }
    }

    /* -------- READ -------- */
    @GetMapping
    public ResponseEntity<List<MonitorResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MonitorResponse> getById(@PathVariable UUID id) {
        try {
            return ResponseEntity.ok(service.getById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    /* -------- UPDATE -------- */
    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody UpdateMonitorRequest req) {
        try {
            service.update(id, req);
            return ResponseEntity.ok("Monitor updated successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    /* -------- DELETE -------- */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        try {
            service.delete(id);
            return ResponseEntity.ok("Monitor deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    /* -------- TRIGGER MONITOR -------- */
    @PostMapping("/trigger/{id}")
    public ResponseEntity<?> triggerMonitor(@PathVariable UUID id) {
        try {
            ApiMonitor monitor = service.getMonitorEntityById(id);

            List<StepExecutionResult> results = service.triggerMonitor(monitor, apiExecutionService);

            // Log execution with timestamp
            apiExecutionService.logMonitorExecution(monitor, results, Instant.now());

            Map<String, Object> response = apiExecutionService.buildMonitorExecutionLog(monitor, results);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to execute monitor: " + e.getMessage());
        }
    }

    /* -------- PAUSE MONITOR -------- */
    @PostMapping("/pause/{id}")
    public ResponseEntity<String> pauseMonitor(@PathVariable UUID id) {
        try {
            service.getMonitorEntityById(id); // check existence
            service.pauseMonitor(id);
            return ResponseEntity.ok("Monitor paused successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage());
        }
    }

    /* -------- RESUME MONITOR -------- */
    @PostMapping("/resume/{id}")
    public ResponseEntity<String> resumeMonitor(@PathVariable UUID id) {
        try {
            service.getMonitorEntityById(id); // check existence
            service.resumeMonitor(id);
            return ResponseEntity.ok("Monitor resumed successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage());
        }
    }


    /* -------- SCHEDULE MONITOR -------- */
    @PostMapping("/schedule/{id}")
    public ResponseEntity<String> scheduleMonitor(@PathVariable UUID id) {
        try {
            service.scheduleMonitor(id);
            return ResponseEntity.ok("Monitor scheduled successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage());
        }
    }

}
