package com.example.springbootproject.service;

import com.example.springbootproject.dto.BookDto;
import com.example.springbootproject.dto.BookSearchParametersDto;
import com.example.springbootproject.dto.CreateBookRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookService {
    BookDto save(CreateBookRequestDto bookDto);

    Page<BookDto> getAll(Pageable pageable);

    BookDto getById(long id);

    void delete(Long id);

    BookDto update(Long id, CreateBookRequestDto bookRequestDto);

    Page<BookDto> searchBooks(BookSearchParametersDto searchParameters, Pageable pageable);

}
