// File: base-service/src/main/java/com/ele/baseservice/messaging/BaseEventProducer.java
package com.ele.baseservice.messaging;

import com.ele.common.events.BaseEvent;
import com.ele.common.filters.CorrelationIdFilter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class BaseEventProducer {

  private final KafkaTemplate<String, Object> kafkaTemplate;

  @Value("${spring.application.name}")
  private String serviceName;

  public <T> void send(String topic, String eventType, T payload) {
    BaseEvent<T> event =
        BaseEvent.<T>builder()
            .eventType(eventType)
            .sourceService(serviceName)
            .correlationId(MDC.get(CorrelationIdFilter.MDC_KEY))
            .payload(payload)
            .build();
    log.info("Sending Kafka event [{}] to topic [{}]", event.getEventId(), topic);
    kafkaTemplate.send(topic, event.getEventId(), event);
  }
}
