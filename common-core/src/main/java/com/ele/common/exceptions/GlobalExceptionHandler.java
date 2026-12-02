// File: common-core/src/main/java/com/ele/common/exceptions/GlobalExceptionHandler.java
package com.ele.common.exceptions;

import com.ele.common.businesscode.CommonCode;
import com.ele.common.dtos.ApiResponse;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(AppException.class)
  public ResponseEntity<ApiResponse<Void>> handleAppException(AppException ex) {
    return ResponseEntity.status(ex.getBaseCode().getHttpStatus())
        .body(ApiResponse.error(ex.getBaseCode().getCode(), ex.getMessage()));
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiResponse<Void>> handleValidation(MethodArgumentNotValidException ex) {
    String details =
        ex.getBindingResult().getFieldErrors().stream()
            .map(err -> err.getField() + ": " + err.getDefaultMessage())
            .collect(Collectors.joining("; "));
    return ResponseEntity.status(CommonCode.VALIDATION_ERROR.getHttpStatus())
        .body(ApiResponse.error(CommonCode.VALIDATION_ERROR.getCode(), details));
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiResponse<Void>> handleGlobalException(Exception ex) {
    log.error("Unhandled exception", ex);
    return ResponseEntity.status(CommonCode.INTERNAL_ERROR.getHttpStatus())
        .body(ApiResponse.error(CommonCode.INTERNAL_ERROR));
  }
}
