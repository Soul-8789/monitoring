//package com.example.syntheticmonitoring.service;
//
//import com.example.syntheticmonitoring.dto.*;
//import com.example.syntheticmonitoring.entity.ApiMonitor;
//import com.example.syntheticmonitoring.entity.ApiStep;
//import com.example.syntheticmonitoring.entity.MonitorType;
//import com.example.syntheticmonitoring.repository.ApiMonitorRepository;
//import com.example.syntheticmonitoring.repository.ApiStepRepository;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.UUID;
//
//@Service
//@Transactional
//public class MonitorService {
//
//    private final ApiMonitorRepository monitorRepo;
//    private final ApiStepRepository stepRepo;
//
//    public MonitorService(ApiMonitorRepository monitorRepo, ApiStepRepository stepRepo) {
//        this.monitorRepo = monitorRepo;
//        this.stepRepo = stepRepo;
//    }
//
//    /* ---------------- CREATE ---------------- */
//
//    public UUID createSingle(SingleMonitorRequest request) {
//        ApiMonitor monitor = new ApiMonitor();
//        monitor.setName(request.getName());
//        monitor.setType(MonitorType.SINGLE);
//        monitor.setFrequencySeconds(request.getFrequencySeconds());
//        monitorRepo.save(monitor);
//
//        ApiStep step = toStep(request.getStep(), monitor, 1);
//        monitor.setSteps(List.of(step));
//
//        return monitor.getId();
//    }
//
//    public UUID createMulti(MultiMonitorRequest request) {
//        ApiMonitor monitor = new ApiMonitor();
//        monitor.setName(request.getName());
//        monitor.setType(MonitorType.MULTI);
//        monitor.setFrequencySeconds(request.getFrequencySeconds());
//
//        List<ApiStep> steps = new ArrayList<>();
//        int order = 1;
//        for (StepRequest sr : request.getSteps()) {
//            steps.add(toStep(sr, monitor, order++));
//        }
//
//        monitor.setSteps(steps);
//        monitorRepo.save(monitor);
//
//        return monitor.getId();
//    }
//
//    /* ---------------- READ ---------------- */
//
//    @Transactional(readOnly = true)
//    public List<MonitorResponse> getAll() {
//        return monitorRepo.findAll()
//                .stream()
//                .map(this::toResponse)
//                .toList();
//    }
//
//    @Transactional(readOnly = true)
//    public MonitorResponse getById(UUID id) {
//        ApiMonitor monitor = monitorRepo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Monitor not found"));
//        return toResponse(monitor);
//    }
//
//    /* ---------------- UPDATE ---------------- */
//
//    public void update(UUID id, UpdateMonitorRequest request) {
//        ApiMonitor monitor = monitorRepo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Monitor not found"));
//
//        monitor.setName(request.getName());
//        monitor.setFrequencySeconds(request.getFrequencySeconds());
//        monitor.setEnabled(request.getEnabled());
//
//        // Update steps logic
//        monitor.getSteps().clear();
//        if (request.getStep() != null) {
//            monitor.getSteps().add(toStep(request.getStep(), monitor, 1));
//        } else if (request.getSteps() != null) {
//            int order = 1;
//            for (StepRequest sr : request.getSteps()) {
//                monitor.getSteps().add(toStep(sr, monitor, order++));
//            }
//        }
//        monitorRepo.save(monitor);
//    }
//
//    /* ---------------- DELETE ---------------- */
//
//    public void delete(UUID id) {
//        if (!monitorRepo.existsById(id)) {
//            throw new RuntimeException("Monitor not found");
//        }
//        monitorRepo.deleteById(id);
//    }
//
//    /* ---------------- EXECUTION SUPPORT ---------------- */
//
//    // Fetch entity for execution
//    public ApiMonitor getMonitorEntityById(UUID id) {
//        return monitorRepo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Monitor not found"));
//    }
//
//    // Convert ApiStep entity to StepRequest DTO
//    public StepRequest toStepRequest(ApiStep step) {
//        StepRequest sr = new StepRequest();
//        sr.setName(step.getName());
//        sr.setMethod(step.getMethod());
//        sr.setUrl(step.getUrl());
//        sr.setHeaders(step.getHeaders());
//        sr.setBody(step.getBody());
//        sr.setAssertions(step.getAssertions());
//        sr.setExtractors(step.getExtractors());
//        return sr;
//    }
//
//    // Trigger a monitor (single or multi-step)
//    public List<StepExecutionResult> triggerMonitor(ApiMonitor monitor, ApiExecutionService apiExecutionService) {
//        List<StepExecutionResult> results = new ArrayList<>();
//        if (monitor.getSteps() != null) {
//            monitor.getSteps().forEach(step -> {
//                StepExecutionResult result = apiExecutionService.executeStep(toStepRequest(step));
//                results.add(result);
//            });
//        }
//        return results;
//    }
//
//    /* ---------------- MAPPERS ---------------- */
//
//    private ApiStep toStep(StepRequest sr, ApiMonitor monitor, int order) {
//        ApiStep step = new ApiStep();
//        step.setMonitor(monitor);
//        step.setStepOrder(order);
//        step.setName(sr.getName());
//        step.setMethod(sr.getMethod());
//        step.setUrl(sr.getUrl());
//        step.setHeaders(sr.getHeaders());
//        step.setBody(sr.getBody());
//        step.setAssertions(sr.getAssertions());
//        step.setExtractors(sr.getExtractors());
//        return step;
//    }
//
//    private MonitorResponse toResponse(ApiMonitor monitor) {
//        MonitorResponse res = new MonitorResponse();
//        res.setId(monitor.getId());
//        res.setName(monitor.getName());
//        res.setType(monitor.getType().name());
//        res.setFrequencySeconds(monitor.getFrequencySeconds());
//        res.setEnabled(monitor.getEnabled());
//        res.setSteps(
//                monitor.getSteps().stream().map(this::toStepRequest).toList()
//        );
//        return res;
//    }
//}

//
//package com.example.syntheticmonitoring.service;
//
//import com.example.syntheticmonitoring.dto.*;
//import com.example.syntheticmonitoring.entity.ApiMonitor;
//import com.example.syntheticmonitoring.entity.ApiStep;
//import com.example.syntheticmonitoring.entity.MonitorType;
//import com.example.syntheticmonitoring.repository.ApiMonitorRepository;
//import com.example.syntheticmonitoring.repository.ApiStepRepository;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.*;
//
//@Service
//@Transactional
//public class MonitorService {
//
//    private final ApiMonitorRepository monitorRepo;
//    private final ApiStepRepository stepRepo;
//
//    public MonitorService(ApiMonitorRepository monitorRepo, ApiStepRepository stepRepo) {
//        this.monitorRepo = monitorRepo;
//        this.stepRepo = stepRepo;
//    }
//
//    /* ---------------- CREATE ---------------- */
//
//    public UUID createSingle(SingleMonitorRequest request) {
//        ApiMonitor monitor = new ApiMonitor();
//        monitor.setName(request.getName());
//        monitor.setType(MonitorType.SINGLE);
//        monitor.setFrequencySeconds(request.getFrequencySeconds());
//
//        monitorRepo.save(monitor);
//
//        ApiStep step = toStep(request.getStep(), monitor, 1);
//        monitor.setSteps(List.of(step));
//
//        return monitor.getId();
//    }
//
//    public UUID createMulti(MultiMonitorRequest request) {
//        ApiMonitor monitor = new ApiMonitor();
//        monitor.setName(request.getName());
//        monitor.setType(MonitorType.MULTI);
//        monitor.setFrequencySeconds(request.getFrequencySeconds());
//
//        List<ApiStep> steps = new ArrayList<>();
//        int order = 1;
//        for (StepRequest sr : request.getSteps()) {
//            steps.add(toStep(sr, monitor, order++));
//        }
//
//        monitor.setSteps(steps);
//        monitorRepo.save(monitor);
//
//        return monitor.getId();
//    }
//
//    /* ---------------- READ ---------------- */
//
//    @Transactional(readOnly = true)
//    public List<MonitorResponse> getAll() {
//        return monitorRepo.findAll()
//                .stream()
//                .map(this::toResponse)
//                .toList();
//    }
//
//    @Transactional(readOnly = true)
//    public MonitorResponse getById(UUID id) {
//        ApiMonitor monitor = monitorRepo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Monitor not found"));
//        return toResponse(monitor);
//    }
//
//    /* ---------------- UPDATE ---------------- */
//
//    public void update(UUID id, UpdateMonitorRequest request) {
//        ApiMonitor monitor = monitorRepo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Monitor not found"));
//
//        monitor.setName(request.getName());
//        monitor.setFrequencySeconds(request.getFrequencySeconds());
//        monitor.setEnabled(request.getEnabled());
//
//        // Clear existing steps
//        monitor.getSteps().clear();
//
//        if (request.getStep() != null) {
//            monitor.getSteps().add(toStep(request.getStep(), monitor, 1));
//        } else if (request.getSteps() != null && !request.getSteps().isEmpty()) {
//            int order = 1;
//            for (StepRequest sr : request.getSteps()) {
//                monitor.getSteps().add(toStep(sr, monitor, order++));
//            }
//        }
//
//        monitorRepo.save(monitor);
//    }
//
//    /* ---------------- DELETE ---------------- */
//
//    public void delete(UUID id) {
//        if (!monitorRepo.existsById(id)) {
//            throw new RuntimeException("Monitor not found");
//        }
//        monitorRepo.deleteById(id);
//    }
//
//    /* ---------------- EXECUTION SUPPORT ---------------- */
//
//    public ApiMonitor getMonitorEntityById(UUID id) {
//        return monitorRepo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Monitor not found"));
//    }
//
//    /**
//     * Convert ApiStep entity to StepRequest DTO
//     */
//    public StepRequest toStepRequest(ApiStep step) {  // Made public
//        StepRequest sr = new StepRequest();
//        sr.setName(step.getName());
//        sr.setMethod(step.getMethod());
//        sr.setUrl(step.getUrl());
//        sr.setHeaders(step.getHeaders() != null ? step.getHeaders() : new HashMap<>());
//        sr.setBody(step.getBody() != null ? step.getBody() : new HashMap<>());
//        sr.setAssertions(step.getAssertions() != null ? step.getAssertions() : new HashMap<>());
//        sr.setExtractors(step.getExtractors() != null ? step.getExtractors() : new HashMap<>());
//        return sr;
//    }
//
//    /**
//     * Trigger monitor execution (single or multi-step)
//     * - Each step shares the same globalVariables map
//     * - Variables extracted from one step can be used in the next
//     * - Returns detailed StepExecutionResult list
//     */
//    public List<StepExecutionResult> triggerMonitor(ApiMonitor monitor, ApiExecutionService apiExecutionService) {
//        List<StepExecutionResult> results = new ArrayList<>();
//        Map<String, String> globalVariables = new HashMap<>(); // shared across steps
//
//        if (monitor.getSteps() != null && !monitor.getSteps().isEmpty()) {
//            monitor.getSteps().stream()
//                    .sorted(Comparator.comparingInt(ApiStep::getStepOrder)) // ensure proper order
//                    .forEach(step -> {
//                        StepRequest stepRequest = toStepRequest(step);
//                        StepExecutionResult result = apiExecutionService.executeStep(stepRequest, globalVariables);
//                        results.add(result);
//                    });
//        }
//
//        return results;
//    }
//
//    /* ---------------- MAPPERS ---------------- */
//
//    private ApiStep toStep(StepRequest sr, ApiMonitor monitor, int order) {
//        ApiStep step = new ApiStep();
//        step.setMonitor(monitor);
//        step.setStepOrder(order);
//        step.setName(sr.getName());
//        step.setMethod(sr.getMethod());
//        step.setUrl(sr.getUrl());
//        step.setHeaders(sr.getHeaders() != null ? sr.getHeaders() : new HashMap<>());
//        step.setBody(sr.getBody() != null ? sr.getBody() : new HashMap<>());
//        step.setAssertions(sr.getAssertions() != null ? sr.getAssertions() : new HashMap<>());
//        step.setExtractors(sr.getExtractors() != null ? sr.getExtractors() : new HashMap<>());
//        return step;
//    }
//
//    private MonitorResponse toResponse(ApiMonitor monitor) {
//        MonitorResponse res = new MonitorResponse();
//        res.setId(monitor.getId());
//        res.setName(monitor.getName());
//        res.setType(monitor.getType().name());
//        res.setFrequencySeconds(monitor.getFrequencySeconds());
//        res.setEnabled(monitor.getEnabled());
//        res.setSteps(
//                monitor.getSteps().stream()
//                        .map(this::toStepRequest)
//                        .toList()
//        );
//        return res;
//    }
//}
//

//
//package com.example.syntheticmonitoring.service;
//
//import com.example.syntheticmonitoring.dto.*;
//import com.example.syntheticmonitoring.entity.ApiMonitor;
//import com.example.syntheticmonitoring.entity.ApiStep;
//import com.example.syntheticmonitoring.entity.MonitorType;
//import com.example.syntheticmonitoring.repository.ApiMonitorRepository;
//import com.example.syntheticmonitoring.scheduler.MonitorSchedulerService;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.*;
//import java.util.stream.Collectors;
//import java.util.UUID;
//
//@Service
//@Transactional
//public class MonitorService {
//
//    private final ApiMonitorRepository monitorRepo;
//    private final MonitorSchedulerService schedulerService;
//
//    public MonitorService(ApiMonitorRepository monitorRepo,
//                          MonitorSchedulerService schedulerService) {
//        this.monitorRepo = monitorRepo;
//        this.schedulerService = schedulerService;
//    }
//
//    /* ---------------- CREATE ---------------- */
//
//    public UUID createSingle(SingleMonitorRequest request) {
//        ApiMonitor monitor = new ApiMonitor();
//        monitor.setName(request.getName());
//        monitor.setType(MonitorType.SINGLE);
//        monitor.setFrequencySeconds(request.getFrequencySeconds());
//
//        ApiStep step = toStep(request.getStep(), monitor, 1);
//        monitor.setSteps(List.of(step));
//
//        monitorRepo.save(monitor);
//
//        try {
//            schedulerService.scheduleMonitor(monitor);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return monitor.getId();
//    }
//
//    public UUID createMulti(MultiMonitorRequest request) {
//        ApiMonitor monitor = new ApiMonitor();
//        monitor.setName(request.getName());
//        monitor.setType(MonitorType.MULTI);
//        monitor.setFrequencySeconds(request.getFrequencySeconds());
//
//        List<ApiStep> steps = new ArrayList<>();
//        int order = 1;
//        for (StepRequest sr : request.getSteps()) {
//            steps.add(toStep(sr, monitor, order++));
//        }
//        monitor.setSteps(steps);
//
//        monitorRepo.save(monitor);
//
//        try {
//            schedulerService.scheduleMonitor(monitor);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return monitor.getId();
//    }
//
//    /* ---------------- READ ---------------- */
//
//    @Transactional(readOnly = true)
//    public List<MonitorResponse> getAll() {
//        // Fetch all monitors along with steps to avoid lazy loading issues
//        return monitorRepo.findAll().stream()
//                .map(this::toResponse)
//                .collect(Collectors.toList());
//    }
//
//    @Transactional(readOnly = true)
//    public MonitorResponse getById(UUID id) {
//        ApiMonitor monitor = getMonitorEntityById(id);
//        return toResponse(monitor);
//    }
//
//    /* ---------------- UPDATE ---------------- */
//
//    public void update(UUID id, UpdateMonitorRequest request) {
//        ApiMonitor monitor = getMonitorEntityById(id);
//
//        monitor.setName(request.getName());
//        monitor.setFrequencySeconds(request.getFrequencySeconds());
//        monitor.setEnabled(request.getEnabled());
//
//        monitor.getSteps().clear();
//
//        if (request.getStep() != null) {
//            monitor.getSteps().add(toStep(request.getStep(), monitor, 1));
//        } else if (request.getSteps() != null && !request.getSteps().isEmpty()) {
//            int order = 1;
//            for (StepRequest sr : request.getSteps()) {
//                monitor.getSteps().add(toStep(sr, monitor, order++));
//            }
//        }
//
//        monitorRepo.save(monitor);
//
//        try {
//            schedulerService.rescheduleMonitor(monitor);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    /* ---------------- DELETE ---------------- */
//
//    public void delete(UUID id) {
//        ApiMonitor monitor = getMonitorEntityById(id);
//
//        try {
//            schedulerService.unscheduleMonitor(monitor.getId());
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        monitorRepo.deleteById(id);
//    }
//
//    /* ---------------- FETCH MONITOR ---------------- */
//
//    @Transactional(readOnly = true)
//    public ApiMonitor getMonitorEntityById(UUID id) {
//        return monitorRepo.findByIdWithSteps(id)
//                .orElseThrow(() -> new RuntimeException("Monitor not found"));
//    }
//
//    public List<StepExecutionResult> triggerMonitor(ApiMonitor monitor, ApiExecutionService apiExecutionService) {
//        List<StepExecutionResult> results = new ArrayList<>();
//        Map<String, String> globalVariables = new HashMap<>();
//
//        if (monitor.getSteps() != null && !monitor.getSteps().isEmpty()) {
//            monitor.getSteps().stream()
//                    .sorted(Comparator.comparingInt(ApiStep::getStepOrder))
//                    .forEach(step -> {
//                        StepRequest stepRequest = toStepRequest(step);
//                        StepExecutionResult result = apiExecutionService.executeStep(stepRequest, globalVariables);
//                        results.add(result);
//                    });
//        }
//
//        return results;
//    }
//
//    public Map<String, Object> triggerMonitorWithLog(ApiMonitor monitor, ApiExecutionService apiExecutionService) {
//        List<StepExecutionResult> results = triggerMonitor(monitor, apiExecutionService);
//        return apiExecutionService.buildMonitorExecutionLog(monitor, results);
//    }
//
//
//    @Transactional
//    public void executeMonitorJob(UUID monitorId, ApiExecutionService apiExecutionService) {
//        ApiMonitor monitor = getMonitorEntityById(monitorId); // steps loaded eagerly
//        List<StepExecutionResult> results = triggerMonitor(monitor, apiExecutionService);
//        apiExecutionService.logMonitorExecution(monitor, results, java.time.Instant.now());
//    }
//
//    /* ---------------- SCHEDULER CONTROL ---------------- */
//
//    public void pauseMonitor(UUID monitorId) {
//        try {
//            schedulerService.pauseMonitor(monitorId);
//        } catch (Exception e) {
//            throw new RuntimeException("Failed to pause monitor: " + e.getMessage(), e);
//        }
//    }
//
//    public void resumeMonitor(UUID monitorId) {
//        try {
//            schedulerService.resumeMonitor(monitorId);
//        } catch (Exception e) {
//            throw new RuntimeException("Failed to resume monitor: " + e.getMessage(), e);
//        }
//    }
//
//    public void scheduleMonitor(UUID monitorId) {
//        ApiMonitor monitor = getMonitorEntityById(monitorId);
//        try {
//            schedulerService.scheduleMonitor(monitor);
//        } catch (Exception e) {
//            throw new RuntimeException("Failed to schedule monitor: " + e.getMessage(), e);
//        }
//    }
//
//    /* ---------------- MAPPERS ---------------- */
//
//    private ApiStep toStep(StepRequest sr, ApiMonitor monitor, int order) {
//        ApiStep step = new ApiStep();
//        step.setMonitor(monitor);
//        step.setStepOrder(order);
//        step.setName(sr.getName());
//        step.setMethod(sr.getMethod());
//        step.setUrl(sr.getUrl());
//        step.setHeaders(sr.getHeaders() != null ? sr.getHeaders() : new HashMap<>());
//        step.setBody(sr.getBody() != null ? sr.getBody() : new HashMap<>());
//        step.setAssertions(sr.getAssertions() != null ? sr.getAssertions() : new HashMap<>());
//        step.setExtractors(sr.getExtractors() != null ? sr.getExtractors() : new HashMap<>());
//        return step;
//    }
//
//    private StepRequest toStepRequest(ApiStep step) {
//        StepRequest sr = new StepRequest();
//        sr.setName(step.getName());
//        sr.setMethod(step.getMethod());
//        sr.setUrl(step.getUrl());
//        sr.setHeaders(step.getHeaders() != null ? step.getHeaders() : new HashMap<>());
//        sr.setBody(step.getBody() != null ? step.getBody() : new HashMap<>());
//        sr.setAssertions(step.getAssertions() != null ? step.getAssertions() : new HashMap<>());
//        sr.setExtractors(step.getExtractors() != null ? step.getExtractors() : new HashMap<>());
//        return sr;
//    }
//
//    private MonitorResponse toResponse(ApiMonitor monitor) {
//        MonitorResponse res = new MonitorResponse();
//        res.setId(monitor.getId());
//        res.setName(monitor.getName());
//        res.setType(monitor.getType().name());
//        res.setFrequencySeconds(monitor.getFrequencySeconds());
//        res.setEnabled(monitor.getEnabled());
//        res.setSteps(
//                monitor.getSteps().stream()
//                        .map(this::toStepRequest)
//                        .collect(Collectors.toList())
//        );
//        return res;
//    }
//}

package com.example.syntheticmonitoring.service;

import com.example.syntheticmonitoring.dto.*;
import com.example.syntheticmonitoring.entity.ApiMonitor;
import com.example.syntheticmonitoring.entity.ApiStep;
import com.example.syntheticmonitoring.entity.MonitorType;
import com.example.syntheticmonitoring.repository.ApiMonitorRepository;
import com.example.syntheticmonitoring.scheduler.MonitorSchedulerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;
import java.util.UUID;

@Service
@Transactional
public class MonitorService {

    private final ApiMonitorRepository monitorRepo;
    private final MonitorSchedulerService schedulerService;

    public MonitorService(ApiMonitorRepository monitorRepo,
                          MonitorSchedulerService schedulerService) {
        this.monitorRepo = monitorRepo;
        this.schedulerService = schedulerService;
    }

    /* ---------------- CREATE ---------------- */

    public UUID createSingle(SingleMonitorRequest request) {
        ApiMonitor monitor = new ApiMonitor();
        monitor.setName(request.getName());
        monitor.setType(MonitorType.SINGLE);
        monitor.setFrequencySeconds(request.getFrequencySeconds());

        ApiStep step = toStep(request.getStep(), monitor, 1);
        monitor.setSteps(List.of(step));

        monitorRepo.save(monitor);

        try {
            schedulerService.scheduleMonitor(monitor);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return monitor.getId();
    }

    public UUID createMulti(MultiMonitorRequest request) {
        ApiMonitor monitor = new ApiMonitor();
        monitor.setName(request.getName());
        monitor.setType(MonitorType.MULTI);
        monitor.setFrequencySeconds(request.getFrequencySeconds());

        List<ApiStep> steps = new ArrayList<>();
        int order = 1;
        for (StepRequest sr : request.getSteps()) {
            steps.add(toStep(sr, monitor, order++));
        }
        monitor.setSteps(steps);

        monitorRepo.save(monitor);

        try {
            schedulerService.scheduleMonitor(monitor);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return monitor.getId();
    }

    /* ---------------- READ ---------------- */

    @Transactional(readOnly = true)
    public List<MonitorResponse> getAll() {
        // Fetch all monitors along with steps to avoid lazy loading issues
        return monitorRepo.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public MonitorResponse getById(UUID id) {
        ApiMonitor monitor = getMonitorEntityById(id);
        return toResponse(monitor);
    }

    /* ---------------- UPDATE ---------------- */

    public void update(UUID id, UpdateMonitorRequest request) {
        ApiMonitor monitor = getMonitorEntityById(id);

        monitor.setName(request.getName());
        monitor.setFrequencySeconds(request.getFrequencySeconds());
        monitor.setEnabled(request.getEnabled());

        monitor.getSteps().clear();

        if (request.getStep() != null) {
            monitor.getSteps().add(toStep(request.getStep(), monitor, 1));
        } else if (request.getSteps() != null && !request.getSteps().isEmpty()) {
            int order = 1;
            for (StepRequest sr : request.getSteps()) {
                monitor.getSteps().add(toStep(sr, monitor, order++));
            }
        }

        monitorRepo.save(monitor);

        try {
            schedulerService.rescheduleMonitor(monitor);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* ---------------- DELETE ---------------- */

    public void delete(UUID id) {
        ApiMonitor monitor = getMonitorEntityById(id);

        try {
            schedulerService.unscheduleMonitor(monitor.getId());
        } catch (Exception e) {
            e.printStackTrace();
        }

        monitorRepo.deleteById(id);
    }

    /* ---------------- EXECUTION ---------------- */

    public ApiMonitor getMonitorEntityById(UUID id) {
        // Use a custom repository method to fetch steps eagerly
        return monitorRepo.findByIdWithSteps(id)
                .orElseThrow(() -> new RuntimeException("Monitor not found"));
    }

    public List<StepExecutionResult> triggerMonitor(ApiMonitor monitor, ApiExecutionService apiExecutionService) {
        List<StepExecutionResult> results = new ArrayList<>();
        Map<String, String> globalVariables = new HashMap<>();

        if (monitor.getSteps() != null && !monitor.getSteps().isEmpty()) {
            monitor.getSteps().stream()
                    .sorted(Comparator.comparingInt(ApiStep::getStepOrder))
                    .forEach(step -> {
                        StepRequest stepRequest = toStepRequest(step);
                        StepExecutionResult result = apiExecutionService.executeStep(stepRequest, globalVariables);
                        results.add(result);
                    });
        }

        return results;
    }

    public Map<String, Object> triggerMonitorWithLog(ApiMonitor monitor, ApiExecutionService apiExecutionService) {
        List<StepExecutionResult> results = triggerMonitor(monitor, apiExecutionService);
        return apiExecutionService.buildMonitorExecutionLog(monitor, results);
    }

    /* ---------------- SCHEDULER CONTROL ---------------- */

    public void pauseMonitor(UUID monitorId) {
        try {
            schedulerService.pauseMonitor(monitorId);
        } catch (Exception e) {
            throw new RuntimeException("Failed to pause monitor: " + e.getMessage(), e);
        }
    }

    public void resumeMonitor(UUID monitorId) {
        try {
            schedulerService.resumeMonitor(monitorId);
        } catch (Exception e) {
            throw new RuntimeException("Failed to resume monitor: " + e.getMessage(), e);
        }
    }

    public void scheduleMonitor(UUID monitorId) {
        ApiMonitor monitor = getMonitorEntityById(monitorId);
        try {
            schedulerService.scheduleMonitor(monitor);
        } catch (Exception e) {
            throw new RuntimeException("Failed to schedule monitor: " + e.getMessage(), e);
        }
    }

    /* ---------------- MAPPERS ---------------- */

    private ApiStep toStep(StepRequest sr, ApiMonitor monitor, int order) {
        ApiStep step = new ApiStep();
        step.setMonitor(monitor);
        step.setStepOrder(order);
        step.setName(sr.getName());
        step.setMethod(sr.getMethod());
        step.setUrl(sr.getUrl());
        step.setHeaders(sr.getHeaders() != null ? sr.getHeaders() : new HashMap<>());
        step.setBody(sr.getBody() != null ? sr.getBody() : new HashMap<>());
        step.setAssertions(sr.getAssertions() != null ? sr.getAssertions() : new HashMap<>());
        step.setExtractors(sr.getExtractors() != null ? sr.getExtractors() : new HashMap<>());
        return step;
    }

    private StepRequest toStepRequest(ApiStep step) {
        StepRequest sr = new StepRequest();
        sr.setName(step.getName());
        sr.setMethod(step.getMethod());
        sr.setUrl(step.getUrl());
        sr.setHeaders(step.getHeaders() != null ? step.getHeaders() : new HashMap<>());
        sr.setBody(step.getBody() != null ? step.getBody() : new HashMap<>());
        sr.setAssertions(step.getAssertions() != null ? step.getAssertions() : new HashMap<>());
        sr.setExtractors(step.getExtractors() != null ? step.getExtractors() : new HashMap<>());
        return sr;
    }

    private MonitorResponse toResponse(ApiMonitor monitor) {
        MonitorResponse res = new MonitorResponse();
        res.setId(monitor.getId());
        res.setName(monitor.getName());
        res.setType(monitor.getType().name());
        res.setFrequencySeconds(monitor.getFrequencySeconds());
        res.setEnabled(monitor.getEnabled());
        res.setSteps(
                monitor.getSteps().stream()
                        .map(this::toStepRequest)
                        .collect(Collectors.toList())
        );
        return res;
    }
}



//
//package com.example.syntheticmonitoring.service;
//
//import com.example.syntheticmonitoring.assertions.AssertionOperator;
//import com.example.syntheticmonitoring.assertions.AssertionType;
//import com.example.syntheticmonitoring.assertions.StepAssertion;
//import com.example.syntheticmonitoring.dto.*;
//import com.example.syntheticmonitoring.entity.ApiMonitor;
//import com.example.syntheticmonitoring.entity.ApiStep;
//import com.example.syntheticmonitoring.entity.MonitorType;
//import com.example.syntheticmonitoring.repository.ApiMonitorRepository;
//import com.example.syntheticmonitoring.scheduler.MonitorSchedulerService;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.*;
//import java.util.stream.Collectors;
//import java.util.UUID;
//
//@Service
//@Transactional
//public class MonitorService {
//
//    private final ApiMonitorRepository monitorRepo;
//    private final MonitorSchedulerService schedulerService;
//
//    public MonitorService(ApiMonitorRepository monitorRepo,
//                          MonitorSchedulerService schedulerService) {
//        this.monitorRepo = monitorRepo;
//        this.schedulerService = schedulerService;
//    }
//
//    /* ---------------- CREATE ---------------- */
//
//    public UUID createSingle(SingleMonitorRequest request) {
//        ApiMonitor monitor = new ApiMonitor();
//        monitor.setName(request.getName());
//        monitor.setType(MonitorType.SINGLE);
//        monitor.setFrequencySeconds(request.getFrequencySeconds());
//
//        ApiStep step = toStep(request.getStep(), monitor, 1);
//        monitor.setSteps(List.of(step));
//
//        monitorRepo.save(monitor);
//
//        try {
//            schedulerService.scheduleMonitor(monitor);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return monitor.getId();
//    }
//
//    public UUID createMulti(MultiMonitorRequest request) {
//        ApiMonitor monitor = new ApiMonitor();
//        monitor.setName(request.getName());
//        monitor.setType(MonitorType.MULTI);
//        monitor.setFrequencySeconds(request.getFrequencySeconds());
//
//        List<ApiStep> steps = new ArrayList<>();
//        int order = 1;
//        for (StepRequest sr : request.getSteps()) {
//            steps.add(toStep(sr, monitor, order++));
//        }
//        monitor.setSteps(steps);
//
//        monitorRepo.save(monitor);
//
//        try {
//            schedulerService.scheduleMonitor(monitor);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return monitor.getId();
//    }
//
//    /* ---------------- READ ---------------- */
//
//    @Transactional(readOnly = true)
//    public List<MonitorResponse> getAll() {
//        return monitorRepo.findAll().stream()
//                .map(this::toResponse)
//                .collect(Collectors.toList());
//    }
//
//    @Transactional(readOnly = true)
//    public MonitorResponse getById(UUID id) {
//        ApiMonitor monitor = getMonitorEntityById(id);
//        return toResponse(monitor);
//    }
//
//    /* ---------------- UPDATE ---------------- */
//
//    public void update(UUID id, UpdateMonitorRequest request) {
//        ApiMonitor monitor = getMonitorEntityById(id);
//
//        monitor.setName(request.getName());
//        monitor.setFrequencySeconds(request.getFrequencySeconds());
//        monitor.setEnabled(request.getEnabled());
//
//        monitor.getSteps().clear();
//
//        if (request.getStep() != null) {
//            monitor.getSteps().add(toStep(request.getStep(), monitor, 1));
//        } else if (request.getSteps() != null && !request.getSteps().isEmpty()) {
//            int order = 1;
//            for (StepRequest sr : request.getSteps()) {
//                monitor.getSteps().add(toStep(sr, monitor, order++));
//            }
//        }
//
//        monitorRepo.save(monitor);
//
//        try {
//            schedulerService.rescheduleMonitor(monitor);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    /* ---------------- DELETE ---------------- */
//
//    public void delete(UUID id) {
//        ApiMonitor monitor = getMonitorEntityById(id);
//
//        try {
//            schedulerService.unscheduleMonitor(monitor.getId());
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        monitorRepo.deleteById(id);
//    }
//
//    /* ---------------- FETCH MONITOR ---------------- */
//
//    @Transactional(readOnly = true)
//    public ApiMonitor getMonitorEntityById(UUID id) {
//        return monitorRepo.findByIdWithSteps(id)
//                .orElseThrow(() -> new RuntimeException("Monitor not found"));
//    }
//
//    public List<StepExecutionResult> triggerMonitor(ApiMonitor monitor, ApiExecutionService apiExecutionService) {
//        List<StepExecutionResult> results = new ArrayList<>();
//        Map<String, String> globalVariables = new HashMap<>();
//
//        if (monitor.getSteps() != null && !monitor.getSteps().isEmpty()) {
//            monitor.getSteps().stream()
//                    .sorted(Comparator.comparingInt(ApiStep::getStepOrder))
//                    .forEach(step -> {
//                        StepRequest stepRequest = toStepRequest(step);
//                        StepExecutionResult result = apiExecutionService.executeStep(stepRequest, globalVariables);
//                        results.add(result);
//                    });
//        }
//
//        return results;
//    }
//
//    public Map<String, Object> triggerMonitorWithLog(ApiMonitor monitor, ApiExecutionService apiExecutionService) {
//        List<StepExecutionResult> results = triggerMonitor(monitor, apiExecutionService);
//        return apiExecutionService.buildMonitorExecutionLog(monitor, results);
//    }
//
//    @Transactional
//    public void executeMonitorJob(UUID monitorId, ApiExecutionService apiExecutionService) {
//        ApiMonitor monitor = getMonitorEntityById(monitorId);
//        List<StepExecutionResult> results = triggerMonitor(monitor, apiExecutionService);
//        apiExecutionService.logMonitorExecution(monitor, results, java.time.Instant.now());
//    }
//
//    /* ---------------- SCHEDULER CONTROL ---------------- */
//
//    public void pauseMonitor(UUID monitorId) {
//        try {
//            schedulerService.pauseMonitor(monitorId);
//        } catch (Exception e) {
//            throw new RuntimeException("Failed to pause monitor: " + e.getMessage(), e);
//        }
//    }
//
//    public void resumeMonitor(UUID monitorId) {
//        try {
//            schedulerService.resumeMonitor(monitorId);
//        } catch (Exception e) {
//            throw new RuntimeException("Failed to resume monitor: " + e.getMessage(), e);
//        }
//    }
//
//    public void scheduleMonitor(UUID monitorId) {
//        ApiMonitor monitor = getMonitorEntityById(monitorId);
//        try {
//            schedulerService.scheduleMonitor(monitor);
//        } catch (Exception e) {
//            throw new RuntimeException("Failed to schedule monitor: " + e.getMessage(), e);
//        }
//    }
//
//    /* ---------------- MAPPERS ---------------- */
//    /* ---------------- MAPPERS ---------------- */
//
//    private ApiStep toStep(StepRequest sr, ApiMonitor monitor, int order) {
//        ApiStep step = new ApiStep();
//        step.setMonitor(monitor);
//        step.setStepOrder(order);
//        step.setName(sr.getName());
//        step.setMethod(sr.getMethod());
//        step.setUrl(sr.getUrl());
//        step.setHeaders(sr.getHeaders() != null ? sr.getHeaders() : new HashMap<>());
//        step.setBody(sr.getBody() != null ? sr.getBody() : new HashMap<>());
//        step.setExtractors(sr.getExtractors() != null ? sr.getExtractors() : new HashMap<>());
//
//        // ✅ DIRECT assignment of StepAssertion list
//        step.setAssertions(sr.getAssertions() != null ? sr.getAssertions() : new ArrayList<>());
//
//        return step;
//    }
//
//    private StepRequest toStepRequest(ApiStep step) {
//        StepRequest sr = new StepRequest();
//        sr.setName(step.getName());
//        sr.setMethod(step.getMethod());
//        sr.setUrl(step.getUrl());
//        sr.setHeaders(step.getHeaders() != null ? step.getHeaders() : new HashMap<>());
//        sr.setBody(step.getBody() != null ? step.getBody() : new HashMap<>());
//        sr.setExtractors(step.getExtractors() != null ? step.getExtractors() : new HashMap<>());
//
//        // ✅ DIRECT assignment of StepAssertion list
//        sr.setAssertions(step.getAssertions() != null ? step.getAssertions() : new ArrayList<>());
//
//        return sr;
//    }
//
//
//    private MonitorResponse toResponse(ApiMonitor monitor) {
//        MonitorResponse res = new MonitorResponse();
//        res.setId(monitor.getId());
//        res.setName(monitor.getName());
//        res.setType(monitor.getType().name());
//        res.setFrequencySeconds(monitor.getFrequencySeconds());
//        res.setEnabled(monitor.getEnabled());
//        res.setSteps(
//                monitor.getSteps().stream()
//                        .map(this::toStepRequest)
//                        .collect(Collectors.toList())
//        );
//        return res;
//    }
//}
