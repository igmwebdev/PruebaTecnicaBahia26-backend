package org.example.pruebatecnicabahia26.adapter.out.batch;

import org.example.pruebatecnicabahia26.adapter.out.persistence.OrderEntity;
import org.example.pruebatecnicabahia26.adapter.out.persistence.SpringDataOrderRepository;
import org.example.pruebatecnicabahia26.domain.model.OrderStatus;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.item.data.builder.RepositoryItemWriterBuilder;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.database.JpaPagingItemReader;
import org.springframework.batch.item.database.builder.JpaPagingItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.persistence.EntityManagerFactory;

@Configuration
@EnableBatchProcessing
public class BatchConfiguration {

    @Bean
    public JpaPagingItemReader<OrderEntity> orderReader(EntityManagerFactory entityManagerFactory) {
        return new JpaPagingItemReaderBuilder<OrderEntity>()
                .name("orderReader")
                .entityManagerFactory(entityManagerFactory)
                .queryString("select o from OrderEntity o where o.status = :status order by o.createdAt asc")
                .parameterValues(java.util.Collections.singletonMap("status", OrderStatus.NEW))
                .pageSize(20)
                .build();
    }

    @Bean
    public RepositoryItemWriter<OrderEntity> orderWriter(SpringDataOrderRepository repository) {
        return new RepositoryItemWriterBuilder<OrderEntity>()
                .repository(repository)
                .methodName("save")
                .build();
    }

    @Bean
    public Step processOrdersStep(StepBuilderFactory stepBuilderFactory,
                                  JpaPagingItemReader<OrderEntity> orderReader,
                                  BatchOrderProcessor processor,
                                  RepositoryItemWriter<OrderEntity> orderWriter) {
        return stepBuilderFactory.get("processOrdersStep")
                .<OrderEntity, OrderEntity>chunk(20)
                .reader(orderReader)
                .processor(processor)
                .writer(orderWriter)
                .build();
    }

    @Bean
    public Job processOrdersJob(JobBuilderFactory jobBuilderFactory, Step processOrdersStep) {
        return jobBuilderFactory.get("processOrdersJob")
                .start(processOrdersStep)
                .build();
    }
}
