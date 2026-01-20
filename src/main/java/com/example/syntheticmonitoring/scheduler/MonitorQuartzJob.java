package com.example.syntheticmonitoring.scheduler;

import com.example.syntheticmonitoring.entity.ApiMonitor;
import com.example.syntheticmonitoring.dto.StepExecutionResult;
import com.example.syntheticmonitoring.service.ApiExecutionService;
import com.example.syntheticmonitoring.service.MonitorService;
import jakarta.transaction.Transactional;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Component
public class MonitorQuartzJob implements Job {

    private static final Logger logger = LoggerFactory.getLogger(MonitorQuartzJob.class);

    @Autowired
    private MonitorService monitorService;

    @Autowired
    private ApiExecutionService apiExecutionService;

    @Override
    @Transactional
    public void execute(JobExecutionContext context) throws JobExecutionException {
        String monitorIdStr = context.getJobDetail().getJobDataMap().getString("monitorId");
        logger.info("Starting scheduled execution for monitorId={}", monitorIdStr);

        try {
            UUID monitorId = UUID.fromString(monitorIdStr);

            ApiMonitor monitor = monitorService.getMonitorEntityById(monitorId);
            if (monitor == null) {
                logger.warn("Monitor not found for id: {}", monitorId);
                return;
            }

            List<StepExecutionResult> results = monitorService.triggerMonitor(monitor, apiExecutionService);

            // Log execution to file with timestamp
            apiExecutionService.logMonitorExecution(monitor, results, Instant.now());

            logger.info("Completed scheduled execution for monitorId={}", monitorIdStr);
        } catch (Exception e) {
            logger.error("Error executing scheduled job for monitorId=" + monitorIdStr, e);
            throw new JobExecutionException(e);
        }
    }
}
