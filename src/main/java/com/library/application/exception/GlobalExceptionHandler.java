package com.library.application.exception;


import com.library.application.response.ErrorMessage;
import com.library.application.response.util.ResponseUtils;
import jakarta.servlet.http.HttpServletRequest;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.BadSqlGrammarException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.sql.SQLException;
import java.util.*;

import static com.library.application.constant.ErrorConstants.*;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {


    private final ResponseUtils responseUtils;

    public GlobalExceptionHandler(ResponseUtils responseUtils) {
        this.responseUtils = responseUtils;
    }


    /**
     * Catch HttpRequestMethodNotSupportedException
     *
     * @param @{@link HttpRequestMethodNotSupportedException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorMessage> methodNotAllowedExceptionHandler(HttpRequestMethodNotSupportedException ex,
                                                                         HttpServletRequest request) {

        log.error(EXCEPTION_REQUEST_TERMINATED,ex.getMessage(),ex.getStatusCode(),ex);
        return responseUtils.wrapErrors(
            Collections.singletonList(
                ErrorField.of(METHOD_NOT_ALLOWED_ERROR_CODE, null, METHOD_NOT_ALLOWED_ERROR_MESSAGE)),
            METHOD_NOT_ALLOWED_ERROR_TYPE,
            METHOD_NOT_ALLOWED_ERROR_MESSAGE,
            METHOD_NOT_ALLOWED_ERROR_CODE,
            HttpStatus.METHOD_NOT_ALLOWED);
    }


    /**
     * Catch NullPointerException
     *
     * @param @{@link NullPointerException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<ErrorMessage> nullPointerExceptionHandler(NullPointerException ex,
                                                                    HttpServletRequest request) {
        log.error(EXCEPTION_REQUEST_TERMINATED,ex.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR,ex);
        return responseUtils.wrapErrors(
            Collections.singletonList(ErrorField.of(NULL_POINT_ERROR_CODE, null, NULL_POINT_ERROR_MESSAGE)),
            VALIDATION_ERROR_TYPE,
            NULL_POINT_ERROR_MESSAGE,
            NULL_POINT_ERROR_CODE,
            HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Catch SQLException
     *
     * @param @{@link SQLException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(SQLException.class)
    public ResponseEntity<ErrorMessage> sqlExceptionHandler(SQLException ex, HttpServletRequest request) {
        log.error(EXCEPTION_REQUEST_TERMINATED,ex.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR,ex);
        return responseUtils.wrapErrors(
            Collections.singletonList(ErrorField.of(SQL_EXCEPTION_ERROR_CODE, null, SQL_EXCEPTION_ERROR_MESSAGE)),
            DB_ERROR_TYPE,
            SQL_EXCEPTION_ERROR_MESSAGE,
            SQL_EXCEPTION_ERROR_CODE,
            HttpStatus.INTERNAL_SERVER_ERROR);
    }


    /**
     * Catch BadSqlGrammarException
     *
     * @param @{@link BadSqlGrammarException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(BadSqlGrammarException.class)
    public ResponseEntity<ErrorMessage> badSqlGrammarExceptionHandler(BadSqlGrammarException ex,
                                                                      HttpServletRequest request) {
        log.error(EXCEPTION_REQUEST_TERMINATED,ex.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR,ex);
        return responseUtils.wrapErrors(
            Collections.singletonList(ErrorField.of(SQL_EXCEPTION_ERROR_CODE, null, SQL_EXCEPTION_ERROR_MESSAGE)),
            DB_ERROR_TYPE,
            SQL_EXCEPTION_ERROR_MESSAGE,
            SQL_EXCEPTION_ERROR_CODE,
            HttpStatus.INTERNAL_SERVER_ERROR);
    }


    /**
     * Catch Global Exceptions
     *
     * @param @{@link Exception}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorMessage> globalExceptionHandler(Exception ex, HttpServletRequest request) {
        log.error(EXCEPTION_REQUEST_TERMINATED,ex.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR,ex);
        return responseUtils.wrapErrors(
            Collections.singletonList(
                ErrorField.of(GLOBAL_ERROR_CODE, null, GLOBAL_ERROR_MESSAGE)),
            GLOBAL_ERROR_TYPE,
            GLOBAL_ERROR_MESSAGE,
            GLOBAL_ERROR_CODE,
            HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorMessage> noResourceExceptionHandler(NoResourceFoundException ex, HttpServletRequest request) {
        log.error(EXCEPTION_REQUEST_TERMINATED,ex.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR,ex);
        return responseUtils.wrapErrors(
                Collections.singletonList(
                        ErrorField.of(PATH_PARAM_VALIDATE, null, PATH_PARAM_VALIDATE_MASSAGE)),
                VALIDATION_ERROR_TYPE,
                PATH_PARAM_VALIDATE_MASSAGE,
                PATH_PARAM_VALIDATE,
                HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorMessage> orderNotFoundExceptionHandler(NotFoundException ex,
                                                                      HttpServletRequest request) {
        log.error(EXCEPTION_REQUEST_TERMINATED,ex.getMessage(),ex.getStatus(),ex);
        return responseUtils.wrapErrors(
                Collections.singletonList(ErrorField.of(ex.getCode(), null, ex.getMessage())),
                VALIDATION_ERROR_TYPE,
                ex.getMessage(),
                ex.getCode(),
                HttpStatus.NOT_FOUND);
    }
    /**
     * Catch UncategorizedSQLException
     *
     * @param @{@link UncategorizedSQLException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(UncategorizedSQLException.class)
    public ResponseEntity<ErrorMessage> uncategorizedSQLExceptionHandler(UncategorizedSQLException ex,
                                                                      HttpServletRequest request) {
        log.error(EXCEPTION_REQUEST_TERMINATED,ex.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR,ex);
        return responseUtils.wrapErrors(
                Collections.singletonList(ErrorField.of(SQL_EXCEPTION_ERROR_CODE, null,
                        SQL_EXCEPTION_ERROR_MESSAGE)),
                DB_ERROR_TYPE,
                SQL_EXCEPTION_ERROR_MESSAGE,
                SQL_EXCEPTION_ERROR_CODE,
                HttpStatus.INTERNAL_SERVER_ERROR);
    }
    /**
     * Catch HttpMediaTypeNotSupportedException
     *
     * @param @{@link HttpMediaTypeNotSupportedException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<ErrorMessage> handleHttpMediaTypeNotSupportedExceptionHandler(HttpMediaTypeNotSupportedException ex, HttpServletRequest request) {

        log.error(EXCEPTION_REQUEST_TERMINATED,ex.getMessage(),ex.getStatusCode(),ex);
        return responseUtils.wrapErrors(
                Collections.singletonList(ErrorField.of(MEDIA_TYPE_NOT_SUPPORTED_CODE, null,MEDIA_TYPE_NOT_SUPPORTED_MSG)),
                VALIDATION_ERROR_TYPE,
                MEDIA_TYPE_NOT_SUPPORTED_MSG,
                MEDIA_TYPE_NOT_SUPPORTED_CODE,
                HttpStatus.BAD_REQUEST);
    }

    /**
     * Catch CommonException
     *
     * @param @{@link CommonException}
     * @param @{@link HttpServletRequest}
     * @return @{@link ErrorMessage}
     */
    @ExceptionHandler(CommonException.class)
    public ResponseEntity<ErrorMessage> commonExceptionHandler(CommonException ex, HttpServletRequest request) {


        log.error(EXCEPTION_REQUEST_TERMINATED,ex.getMessage(),ex.getStatus(),ex);
        return responseUtils.wrapErrors(
                Collections.singletonList(ErrorField.of(null,
                        null,
                        ex.getMessage())),
                VALIDATION_ERROR_TYPE,
                "Validation",
                "0999",
                ex.getStatus());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorMessage>  handleValidationExceptions(MethodArgumentNotValidException ex) {
        log.error(EXCEPTION_REQUEST_TERMINATED,ex.getMessage(),ex.getStatusCode(),ex);
        List<ErrorField> errorFields = new ArrayList<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
                    ErrorField err = new ErrorField();
                    err.setMessage(error.getDefaultMessage());
                    err.setField(error.getField());
                    errorFields.add(err);
                });
        return responseUtils.wrapErrors(
                errorFields,
                null,
                VALIDATION_ERROR_TYPE,
                "0999",
                HttpStatus.BAD_REQUEST);
    }
}
