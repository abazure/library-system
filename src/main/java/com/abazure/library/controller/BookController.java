package com.abazure.library.controller;

import com.abazure.library.dto.BookResponse;
import com.abazure.library.dto.CreateBookRequest;
import com.abazure.library.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/books")
public class BookController {

    private final BookService bookService;

    @PostMapping
    public ResponseEntity<BookResponse> create(@RequestBody @Valid CreateBookRequest createBookRequest) {
        BookResponse bookResponse = bookService.create(createBookRequest);
        return ResponseEntity.ok(bookResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> getById(@PathVariable Long id) {
        BookResponse bookResponse = bookService.findById(id);
        return ResponseEntity.ok(bookResponse);
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> all() {
        var books = bookService.findAll();
        return ResponseEntity.ok(books);
    }


}