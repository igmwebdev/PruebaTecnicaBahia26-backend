package org.example.pruebatecnicabahia26.adapter.out.batch;

import org.example.pruebatecnicabahia26.application.port.out.OrderBatchLauncherPort;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.stereotype.Component;

@Component
public class OrderBatchLauncherAdapter implements OrderBatchLauncherPort {

    private final JobLauncher jobLauncher;
    private final Job processOrdersJob;

    public OrderBatchLauncherAdapter(JobLauncher jobLauncher, Job processOrdersJob) {
        this.jobLauncher = jobLauncher;
        this.processOrdersJob = processOrdersJob;
    }

    @Override
    public Long launch() {
        try {
            JobParameters parameters = new JobParametersBuilder()
                    .addLong("timestamp", System.currentTimeMillis())
                    .toJobParameters();

            JobExecution execution = jobLauncher.run(processOrdersJob, parameters);
            return execution.getId();
        } catch (Exception exception) {
            throw new IllegalStateException("Batch execution failed", exception);
        }
    }
}
