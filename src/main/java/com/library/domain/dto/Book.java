package com.library.domain.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class Book {
    private Long id;
    @NotNull
    @NotEmpty
    private String isbn;
    @NotNull
    @NotEmpty
    private String title;
    @NotBlank
    @NotEmpty
    private String author;
    private boolean borrowed;
}
