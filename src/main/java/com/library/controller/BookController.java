package com.library.controller;

import com.library.entity.Book;
import com.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@RestController
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/allBooks")
    public void getAllBooks(HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=utf-8");

        List<Book> books = bookService.getAllBooks();

        StringBuilder json = new StringBuilder();
        json.append("{\"success\":true,\"count\":").append(books.size()).append(",\"books\":[");

        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            json.append("{")
                .append("\"id\":").append(book.getId()).append(",")
                .append("\"name\":\"").append(escapeJson(book.getName())).append("\",")
                .append("\"author\":\"").append(escapeJson(book.getAuthor())).append("\",")
                .append("\"publisher\":\"").append(escapeJson(book.getPublisher())).append("\",")
                .append("\"publishTime\":\"").append(escapeJson(book.getPublishTime())).append("\",")
                .append("\"description\":\"").append(escapeJson(book.getDescription())).append("\",")
                .append("\"image\":\"").append(escapeJson(book.getImage())).append("\",")
                .append("\"stock\":").append(book.getStock())
                .append("}");

            if (i < books.size() - 1) {
                json.append(",");
            }
        }

        json.append("]}");

        PrintWriter out = resp.getWriter();
        out.print(json.toString());
    }

    private String escapeJson(String str) {
        if (str == null) {
            return "";
        }
        return str.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r");
    }
}
