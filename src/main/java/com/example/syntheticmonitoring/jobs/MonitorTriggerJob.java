package com.example.syntheticmonitoring.jobs;

//package com.example.syntheticmonitoring.jobs;

import com.example.syntheticmonitoring.entity.ApiMonitor;
import com.example.syntheticmonitoring.service.ApiExecutionService;
import com.example.syntheticmonitoring.service.MonitorService;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class MonitorTriggerJob implements Job {

    @Autowired
    private MonitorService monitorService;

    @Autowired
    private ApiExecutionService apiExecutionService;

    @Override
    public void execute(JobExecutionContext context) {
        // Get monitorId from JobDataMap
        String monitorIdStr = context.getMergedJobDataMap().getString("monitorId");
        if (monitorIdStr == null) return;

        try {
            ApiMonitor monitor = monitorService.getMonitorEntityById(java.util.UUID.fromString(monitorIdStr));

            // Trigger the monitor
            List results = monitorService.triggerMonitor(monitor, apiExecutionService);

            // Log automatically
            apiExecutionService.logMonitorExecution(monitor, results);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
