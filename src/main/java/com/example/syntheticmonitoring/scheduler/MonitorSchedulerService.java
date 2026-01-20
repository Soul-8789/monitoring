package com.example.syntheticmonitoring.scheduler;

import com.example.syntheticmonitoring.entity.ApiMonitor;
import org.quartz.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.UUID;

import static org.quartz.JobBuilder.newJob;
import static org.quartz.TriggerBuilder.newTrigger;

@Service
public class MonitorSchedulerService {

    private static final Logger logger = LoggerFactory.getLogger(MonitorSchedulerService.class);

    private static final String JOB_GROUP = "MONITOR_JOBS";
    private static final String TRIGGER_GROUP = "MONITOR_TRIGGERS";

    private final Scheduler scheduler;

    public MonitorSchedulerService(Scheduler scheduler) {
        if (scheduler == null) {
            throw new IllegalArgumentException("Quartz Scheduler must not be null");
        }
        this.scheduler = scheduler;
    }

    /* ---------------- SCHEDULE ---------------- */

    public void scheduleMonitor(ApiMonitor monitor) throws SchedulerException {
        if (monitor == null) {
            logger.warn("Attempted to schedule null monitor");
            return;
        }

        JobKey jobKey = jobKey(monitor.getId());
        TriggerKey triggerKey = triggerKey(monitor.getId());

        if (scheduler.checkExists(jobKey)) {
            logger.info("Monitor job already scheduled: {}", monitor.getId());
            return; // already scheduled
        }

        JobDetail jobDetail = newJob(MonitorQuartzJob.class)
                .withIdentity(jobKey)
                .usingJobData("monitorId", monitor.getId().toString())
                .build();

        Trigger trigger = newTrigger()
                .withIdentity(triggerKey)
                .startNow()
                .withSchedule(SimpleScheduleBuilder.simpleSchedule()
                        .withIntervalInSeconds(monitor.getFrequencySeconds())
                        .repeatForever())
                .build();

        scheduler.scheduleJob(jobDetail, trigger);
        logger.info("Scheduled monitor job: {}", monitor.getId());
    }

    /* ---------------- RESCHEDULE ---------------- */

    public void rescheduleMonitor(ApiMonitor monitor) throws SchedulerException {
        if (monitor == null) {
            logger.warn("Attempted to reschedule null monitor");
            return;
        }

        TriggerKey triggerKey = triggerKey(monitor.getId());

        Trigger newTrigger = newTrigger()
                .withIdentity(triggerKey)
                .startNow()
                .withSchedule(SimpleScheduleBuilder.simpleSchedule()
                        .withIntervalInSeconds(monitor.getFrequencySeconds())
                        .repeatForever())
                .build();

        if (!scheduler.checkExists(triggerKey)) {
            logger.info("Trigger not found for monitor {}. Scheduling new job.", monitor.getId());
            scheduleMonitor(monitor);
        } else {
            scheduler.rescheduleJob(triggerKey, newTrigger);
            logger.info("Rescheduled monitor job: {}", monitor.getId());
        }
    }

    /* ---------------- UNSCHEDULE ---------------- */

    public void unscheduleMonitor(UUID monitorId) throws SchedulerException {
        JobKey jobKey = jobKey(monitorId);
        if (scheduler.checkExists(jobKey)) {
            scheduler.deleteJob(jobKey);
            logger.info("Unscheduled monitor job: {}", monitorId);
        } else {
            logger.warn("No job found to unschedule for monitor: {}", monitorId);
        }
    }

    /* ---------------- PAUSE ---------------- */

    public void pauseMonitor(UUID monitorId) throws SchedulerException {
        JobKey jobKey = jobKey(monitorId);
        if (scheduler.checkExists(jobKey)) {
            scheduler.pauseJob(jobKey);
            logger.info("Paused monitor job: {}", monitorId);
        } else {
            logger.warn("No job found to pause for monitor: {}", monitorId);
        }
    }

    /* ---------------- RESUME ---------------- */

    public void resumeMonitor(UUID monitorId) throws SchedulerException {
        JobKey jobKey = jobKey(monitorId);
        if (scheduler.checkExists(jobKey)) {
            scheduler.resumeJob(jobKey);
            logger.info("Resumed monitor job: {}", monitorId);
        } else {
            logger.warn("No job found to resume for monitor: {}", monitorId);
        }
    }

    /* ---------------- HELPERS ---------------- */

    private JobKey jobKey(UUID monitorId) {
        return JobKey.jobKey("monitor-" + monitorId, JOB_GROUP);
    }

    private TriggerKey triggerKey(UUID monitorId) {
        return TriggerKey.triggerKey("trigger-" + monitorId, TRIGGER_GROUP);
    }
}
