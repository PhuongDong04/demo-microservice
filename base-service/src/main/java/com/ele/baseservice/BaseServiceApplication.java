package com.ele.baseservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class BaseServiceApplication {
  public static void main(String[] args) {
    SpringApplication.run(BaseServiceApplication.class, args);
  }
}
