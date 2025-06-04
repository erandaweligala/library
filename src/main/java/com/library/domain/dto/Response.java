package com.library.domain.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Response {
    private Long id;
    private String name;
}
