//package com.example.syntheticmonitoring.service;
//
//import com.example.syntheticmonitoring.jobs.MonitorTriggerJob;
//import org.quartz.*;
//import org.springframework.stereotype.Service;
//
//@Service
//public class QuartzSchedulerService {
//
//    private final Scheduler scheduler;
//
//    public QuartzSchedulerService(Scheduler scheduler) {
//        this.scheduler = scheduler;
//    }
//
//    public void scheduleMonitor(String monitorId, int frequencySeconds) throws SchedulerException {
//        JobDetail jobDetail = JobBuilder.newJob(MonitorTriggerJob.class)
//                .withIdentity("monitorJob-" + monitorId)
//                .usingJobData("monitorId", monitorId)
//                .build();
//
//        Trigger trigger = TriggerBuilder.newTrigger()
//                .withIdentity("monitorTrigger-" + monitorId)
//                .startNow()
//                .withSchedule(SimpleScheduleBuilder.simpleSchedule()
//                        .withIntervalInSeconds(frequencySeconds)
//                        .repeatForever())
//                .build();
//
//        scheduler.scheduleJob(jobDetail, trigger);
//    }
//
//    public void unscheduleMonitor(String monitorId) throws SchedulerException {
//        scheduler.deleteJob(new JobKey("monitorJob-" + monitorId));
//    }
//}
