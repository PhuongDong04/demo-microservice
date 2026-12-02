// File: common-core/src/main/java/com/ele/common/dtos/ApiResponse.java
package com.ele.common.dtos;

import com.ele.common.businesscode.BaseCode;
import com.ele.common.businesscode.CommonCode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
  private String code;
  private String message;
  private T result;

  public static <T> ApiResponse<T> success(T result) {
    return ApiResponse.<T>builder()
        .code(CommonCode.SUCCESS.getCode())
        .message(CommonCode.SUCCESS.getMessage())
        .result(result)
        .build();
  }

  public static <T> ApiResponse<T> error(BaseCode baseCode) {
    return ApiResponse.<T>builder().code(baseCode.getCode()).message(baseCode.getMessage()).build();
  }

  public static <T> ApiResponse<T> error(String code, String message) {
    return ApiResponse.<T>builder().code(code).message(message).build();
  }
}
