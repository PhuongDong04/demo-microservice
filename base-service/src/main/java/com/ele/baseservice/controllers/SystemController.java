package com.ele.baseservice.controllers;

import com.ele.baseservice.messaging.BaseEventProducer;
import com.ele.common.businesscode.CommonCode;
import com.ele.common.dtos.ApiResponse;
import com.ele.common.exceptions.AppException;
import java.time.Duration;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/system")
@RequiredArgsConstructor
public class SystemController {

  private final RedisTemplate<String, Object> redisTemplate;
  private final BaseEventProducer producer;

  @GetMapping("/ping")
  public ApiResponse<String> ping() {
    return ApiResponse.success("base-service is running");
  }

  @PostMapping("/test-redis")
  public ApiResponse<Object> testRedis(@RequestParam(defaultValue = "hello") String value) {
    String key = "base-service:ping";
    redisTemplate.opsForValue().set(key, value, Duration.ofSeconds(60));
    return ApiResponse.success(redisTemplate.opsForValue().get(key));
  }

  @PostMapping("/test-kafka")
  public ApiResponse<String> testKafka(@RequestParam(defaultValue = "ping-msg") String msg) {
    producer.send("base.ping.topic", "PING_EVENT", msg);
    return ApiResponse.success("Event sent to Kafka");
  }

  @GetMapping("/test-error")
  public ApiResponse<Void> testError() {
    throw new AppException(CommonCode.NOT_FOUND, "Test lỗi 404 từ base");
  }
}
