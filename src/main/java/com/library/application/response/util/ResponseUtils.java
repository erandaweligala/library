package com.library.application.response.util;

import com.library.application.response.ErrorMessage;
import com.library.application.response.SuccessMessage;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Collections;

import static com.library.application.constant.AppConstants.*;

@Component
public class ResponseUtils {


    public ResponseEntity<SuccessMessage> wrapSuccess(Object value, HttpStatus httpStatus) {
        SuccessMessage successMessage = SuccessMessage
                .builder()
                .code(SUCCESS)
                .data(value)
                .message(SUCCESS_MESSAGE)
                .timestamp(LocalDateTime.now().toString())
                .build();
        return new ResponseEntity<>(successMessage, httpStatus);
    }

    public ResponseEntity<ErrorMessage> wrapErrors(Object value, String type, String globalMessage, String errorCode,
                                                   HttpStatus httpStatus) {
        ErrorMessage errorMessage = ErrorMessage
                .builder()
                .code(errorCode)
                .message(globalMessage)
                .data(Collections.singletonMap(ERROR, value))
                .timestamp(LocalDateTime.now().toString())
                .build();
        return new ResponseEntity<>(errorMessage, httpStatus);
    }
}
