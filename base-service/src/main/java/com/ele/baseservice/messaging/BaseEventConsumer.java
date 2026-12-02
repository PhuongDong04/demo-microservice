// File: base-service/src/main/java/com/ele/baseservice/messaging/BaseEventConsumer.java
package com.ele.baseservice.messaging;

import com.ele.common.events.BaseEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class BaseEventConsumer {

  @KafkaListener(topics = "base.ping.topic", groupId = "${spring.application.name}-group")
  public void onPingEvent(BaseEvent<String> event) {
    log.info(
        "Received Kafka event [id={}, type={}, correlationId={}, payload={}]",
        event.getEventId(),
        event.getEventType(),
        event.getCorrelationId(),
        event.getPayload());
  }
}
