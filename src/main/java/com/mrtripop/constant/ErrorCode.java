package com.mrtripop.constant;

import lombok.Getter;

@Getter
public enum ErrorCode implements BaseStatusCode {
  GB4041_REQUEST_BODY_IS_NOT_VALID("GB4041", "Request body is not valid"),
  GB4042_QUERY_PARAMETER_IS_NOT_VALID("GB4042", "Query parameter is not valid"),
  GB4043_METHOD_ARGUMENT_TYPE_MISMATCH("GB4043", "Method argument type mismatch"),
  GB4044_GLOBAL_ERROR_IS_OCCURRED("GB4044", "Global error is occurred"),
  CANNOT_GET_ALL_SONG_BY_INTERRUPT_EXCEPTION("SBI4001", "Cannot get song by interrupt exception"),
  CANNOT_GET_ALL_SONG_EXCEPTION("SBE4002", "Cannot get song exception"),
  USER5000_RETRIEVE_USERS_IS_FAILED("USER5000", "Cannot get users from database");

  private final String code;
  private final String message;

  ErrorCode(String code, String message) {
    this.code = code;
    this.message = message;
  }
}
