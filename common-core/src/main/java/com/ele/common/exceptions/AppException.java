// File: common-core/src/main/java/com/ele/common/exceptions/AppException.java
package com.ele.common.exceptions;

import com.ele.common.businesscode.BaseCode;
import lombok.Getter;

@Getter
public class AppException extends RuntimeException {
  private final BaseCode baseCode;

  public AppException(BaseCode baseCode) {
    super(baseCode.getMessage());
    this.baseCode = baseCode;
  }

  public AppException(BaseCode baseCode, String customMessage) {
    super(customMessage);
    this.baseCode = baseCode;
  }
}
