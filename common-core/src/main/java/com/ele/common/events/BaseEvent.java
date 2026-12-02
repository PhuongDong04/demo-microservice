// File: common-core/src/main/java/com/ele/common/events/BaseEvent.java
package com.ele.common.events;

import java.time.Instant;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaseEvent<T> {
  @Builder.Default private String eventId = UUID.randomUUID().toString();
  private String eventType;
  private String sourceService;
  private String correlationId;
  @Builder.Default private Instant timestamp = Instant.now();
  private T payload;
}
