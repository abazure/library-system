package com.abazure.library.service;

import com.abazure.library.dto.BookResponse;
import com.abazure.library.dto.CreateBookRequest;
import com.abazure.library.dto.UpdateBookRequest;

import java.util.List;

public interface BookService {
    BookResponse create(CreateBookRequest createBookRequest);
    BookResponse findById(Long id);
    List<BookResponse> findAll();
    BookResponse update(Long id, UpdateBookRequest updateBookRequest);
    int delete(Long id);
}
