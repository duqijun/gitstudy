package com.library.service;

import com.library.entity.Book;
import com.library.mapper.BookMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookMapper bookMapper;

    public List<Book> getAllBooks() {
        return bookMapper.getAllBooks();
    }

    public Book getBookById(int id) {
        return bookMapper.getBookById(id);
    }

    public boolean addBook(Book book) {
        return bookMapper.addBook(book) > 0;
    }

    public boolean changeStock(int bookId, int change) {
        return bookMapper.changeStock(bookId, change) > 0;
    }

    public boolean updateBook(Book book) {
        return bookMapper.updateBook(book) > 0;
    }

    public boolean deleteBook(int id) {
        return bookMapper.deleteBook(id) > 0;
    }
}
