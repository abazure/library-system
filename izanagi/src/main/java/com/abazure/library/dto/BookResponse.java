package com.abazure.library.dto;

import com.abazure.library.entity.Book;

public record BookResponse (
        Long id,
        String title,
        String author,
        Book.BookStatus status) {
    public static BookResponse from(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getStatus()
        );
    }
}
