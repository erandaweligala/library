package com.library.application.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ErrorConstants {
    /* Error Messages */
    public static final String NULL_POINT_ERROR_MESSAGE = "Null Pointer Exception Occurred";
    public static final String GLOBAL_ERROR_MESSAGE = "Global Exception Occurred";
    public static final String SQL_EXCEPTION_ERROR_MESSAGE = "Database error";
    public static final String METHOD_NOT_ALLOWED_ERROR_MESSAGE = "Method Not Allowed";
   public static final String MEDIA_TYPE_NOT_SUPPORTED_MSG = "Media type is not supported";
    /* Error Types */
    public static final String GLOBAL_ERROR_TYPE = "Global";
    public static final String VALIDATION_ERROR_TYPE = "Validation";
    public static final String DB_ERROR_TYPE = "DB";
    public static final String METHOD_NOT_ALLOWED_ERROR_TYPE = "Not Allowed";

    /* Error Codes */

    public static final String NULL_POINT_ERROR_CODE = "0001";
    public static final String METHOD_NOT_ALLOWED_ERROR_CODE = "0023";
    public static final String GLOBAL_ERROR_CODE = "0006";
    public static final String PATH_PARAM_VALIDATE = "0010";
    public static final String PATH_PARAM_VALIDATE_MASSAGE = "Path Param Not Found";
    public static final String SQL_EXCEPTION_ERROR_CODE = "0007";
    public static final String MEDIA_TYPE_NOT_SUPPORTED_CODE = "0019";

    public static final String EXCEPTION_REQUEST_TERMINATED = "EXCEPTION|REQUEST_TERMINATED|ERROR_MESSAGE : {}|HTTP_STATUS : {}| ms";




}
