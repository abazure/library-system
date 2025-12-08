package com.abazure.library.service;

import com.abazure.library.dto.BookResponse;
import com.abazure.library.dto.CreateBookRequest;
import com.abazure.library.dto.UpdateBookRequest;
import com.abazure.library.entity.Book;
import com.abazure.library.exception.ErrorCode;
import com.abazure.library.exception.NotFoundException;
import com.abazure.library.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    @Override
    public BookResponse create(CreateBookRequest createBookRequest) {
        Book book = Book.builder()
                .title(createBookRequest.title())
                .author(createBookRequest.author())
                .status(Book.BookStatus.AVAILABLE)
                .build();
        Book savedBook = bookRepository.save(book);
        return BookResponse.from(savedBook);
    }

    @Override
    public BookResponse findById(Long id) {
        return bookRepository.findById(id)
                .map(BookResponse::from)
                .orElseThrow(() -> new NotFoundException(
                        ErrorCode.BOOK_NOT_FOUND.name(),
                        "Book with id " + id + " not found"
                ));
    }

    @Override
    public List<BookResponse> findAll() {
        return bookRepository.findAll()
                .stream()
                .map(BookResponse::from)
                .toList();
    }

    @Override
    public BookResponse update(Long id, UpdateBookRequest updateBookRequest) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(
                        ErrorCode.BOOK_NOT_FOUND.name(),
                        "Book with id " + id + " not found"
                ));
        if (updateBookRequest.title() != null) {
            book.setTitle(updateBookRequest.title());
        }
        if (updateBookRequest.author() != null) {
            book.setAuthor(updateBookRequest.author());
        }
        Book updatedBook = bookRepository.save(book);
        return BookResponse.from(updatedBook);
    }

    @Override
    public int delete(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(
                        ErrorCode.BOOK_NOT_FOUND.name(),
                        "Book with id " + id + " not found"
                ));
        bookRepository.delete(book);
        return 1;
    }
}
