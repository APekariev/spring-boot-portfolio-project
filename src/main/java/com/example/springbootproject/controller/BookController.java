package com.example.springbootproject.controller;

import com.example.springbootproject.dto.BookDto;
import com.example.springbootproject.dto.BookSearchParametersDto;
import com.example.springbootproject.dto.CreateBookRequestDto;
import com.example.springbootproject.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/books")
@Tag(name = "Book management",
        description = "Endpoints for managing books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @GetMapping
    @Operation(summary = "Get all books", description = "Retrieve a list "
            + "of all available books")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public Page<BookDto> getAll(@ParameterObject Pageable pageable) {
        return bookService.getAll(pageable);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get book by id", description = "Retrieve a particular "
            + "book by id")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public BookDto getBookById(@Parameter(description = "Book id",
            example = "1") @PathVariable Long id) {
        return bookService.getById(id);
    }

    @PostMapping
    @ApiResponse(responseCode = "201", description = "Book created")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a book", description = "Create "
            + "a book in the database")
    @PreAuthorize("hasRole('ADMIN')")
    public BookDto createBook(@RequestBody @Valid CreateBookRequestDto bookDto) {
        return bookService.save(bookDto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a book", description = "Update a book "
            + "in the database by id")
    @PreAuthorize("hasRole('ADMIN')")
    public BookDto updateBook(@Parameter(description = "Book id",
            example = "1") @PathVariable Long id,
                              @Valid @RequestBody CreateBookRequestDto bookRequestDto) {
        return bookService.update(id, bookRequestDto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a book", description = "Delete a book from "
            + "the database")
    @ApiResponse(responseCode = "404", description = "Book not found")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@Parameter(description = "Book id", example = "1")
                           @PathVariable Long id) {
        bookService.delete(id);
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public Page<BookDto> searchBooks(@ParameterObject
                                         @ModelAttribute BookSearchParametersDto searchParameters,
                                     @ParameterObject Pageable pageable) {
        return bookService.searchBooks(searchParameters, pageable);
    }
}
