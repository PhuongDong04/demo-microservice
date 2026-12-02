// File: common-core/src/main/java/com/ele/common/businesscode/CommonCode.java
package com.ele.common.businesscode;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum CommonCode implements BaseCode {
  SUCCESS("200", "Thao tác thành công", HttpStatus.OK, false),
  BAD_REQUEST("400", "Yêu cầu không hợp lệ", HttpStatus.BAD_REQUEST, false),
  UNAUTHORIZED("401", "Chưa xác thực", HttpStatus.UNAUTHORIZED, false),
  FORBIDDEN("403", "Không có quyền truy cập", HttpStatus.FORBIDDEN, false),
  NOT_FOUND("404", "Không tìm thấy tài nguyên", HttpStatus.NOT_FOUND, false),
  CONFLICT("409", "Dữ liệu bị trùng lặp", HttpStatus.CONFLICT, false),
  VALIDATION_ERROR("422", "Dữ liệu không hợp lệ", HttpStatus.UNPROCESSABLE_ENTITY, false),
  INTERNAL_ERROR("500", "Lỗi hệ thống", HttpStatus.INTERNAL_SERVER_ERROR, false);

  private final String code;
  private final String message;
  private final HttpStatus httpStatus;
  private final boolean silent;

  CommonCode(String code, String message, HttpStatus httpStatus, boolean silent) {
    this.code = code;
    this.message = message;
    this.httpStatus = httpStatus;
    this.silent = silent;
  }
}
