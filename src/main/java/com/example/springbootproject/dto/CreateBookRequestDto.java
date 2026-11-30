package com.example.springbootproject.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateBookRequestDto {

    @Schema(description = "Book title", example = "Treasure island")
    @NotBlank
    @Size(min = 2, max = 255, message = "The title shall be from 2 to 255 characters long")
    private String title;
    @Schema(description = "Book author", example = "Jul Vern")
    @NotBlank
    @Size(min = 2, max = 255, message = "The author name shall be from 2 to 255 characters long")
    private String author;
    @Schema(description = "Book isbn", example = "383-674-674")
    @NotBlank
    @Size(min = 4, max = 255, message = "isbn length shall always be from 4 to 255 characters")
    @Pattern(regexp = "^[0-9]+(-[0-9]+)*$", message = "isbn shall always contain "
            + "digits or hyphens only with digits at the beginning and the end")
    private String isbn;
    @Schema(description = "Book price", example = "45.87")
    @NotNull
    @Min(0)
    private BigDecimal price;
    @Schema(description = "Book additional info", example = "Book written in 1867")
    @Size(max = 255)
    private String description;
    @Size(max = 255)
    private String coverImage;
}

