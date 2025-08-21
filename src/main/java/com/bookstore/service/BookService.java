package com.bookstore.service;

import com.bookstore.entity.Book;
import com.bookstore.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    //injection it basically allows all the variables to be access in the diffrent packages
    private final BookRepository bookRepository;

    public void save(Book b) {
        bookRepository.save(b);

    }

    public List<Book> getAllBook() {

        return bookRepository.findAll();
    }

    public Book getBookById(int id) {
        return bookRepository.findById(id).get();
    }
}
