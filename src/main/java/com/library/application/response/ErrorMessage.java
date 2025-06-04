package com.library.application.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@Builder
public class ErrorMessage {
    private String code;
    private String message;
    private String timestamp;
    private Object data;
}
