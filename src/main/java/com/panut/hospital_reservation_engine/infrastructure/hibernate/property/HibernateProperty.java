package com.panut.hospital_reservation_engine.infrastructure.hibernate.property;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "spring.jpa.properties.hibernate.jdbc")
@Data
public class HibernateProperty {
    private int batchSize;



}
