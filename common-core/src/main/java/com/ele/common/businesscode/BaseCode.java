// File: common-core/src/main/java/com/ele/common/businesscode/BaseCode.java
package com.ele.common.businesscode;

import org.springframework.http.HttpStatus;

public interface BaseCode {
  String getCode();

  String getMessage();

  HttpStatus getHttpStatus();

  boolean isSilent();
}
