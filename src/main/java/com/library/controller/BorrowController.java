package com.library.controller;

import com.library.entity.Borrow;
import com.library.entity.User;
import com.library.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@RestController
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    @PostMapping("/borrow")
    public void borrowBook(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        PrintWriter out = resp.getWriter();

        if (user == null) {
            out.print("{\"success\":false,\"message\":\"请先登录\"}");
            return;
        }

        String bookIdStr = req.getParameter("bookId");
        if (bookIdStr == null || bookIdStr.isEmpty()) {
            out.print("{\"success\":false,\"message\":\"书籍ID不能为空\"}");
            return;
        }

        try {
            int bookId = Integer.parseInt(bookIdStr);

            if (borrowService.getUserBorrowCount(user.getId()) >= 5) {
                out.print("{\"success\":false,\"message\":\"最多只能借阅5本书\"}");
                return;
            }

            boolean success = borrowService.borrowBook(user.getId(), bookId);

            if (success) {
                out.print("{\"success\":true,\"message\":\"借阅成功\"}");
            } else {
                out.print("{\"success\":false,\"message\":\"您已经借阅过这本书了或库存不足\"}");
            }
        } catch (NumberFormatException e) {
            out.print("{\"success\":false,\"message\":\"无效的书籍ID\"}");
        }
    }

    @GetMapping("/my-borrows")
    public void getMyBorrows(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        PrintWriter out = resp.getWriter();

        if (user == null) {
            out.print("{\"success\":false,\"borrows\":[]}");
            return;
        }

        List<Borrow> borrows = borrowService.getUserBorrows(user.getId());
        int count = borrowService.getUserBorrowCount(user.getId());

        StringBuilder json = new StringBuilder();
        json.append("{\"success\":true,\"count\":").append(count).append(",\"borrows\":[");

        for (int i = 0; i < borrows.size(); i++) {
            Borrow borrow = borrows.get(i);
            if (i > 0) json.append(",");
            json.append("{");
            json.append("\"id\":").append(borrow.getId()).append(",");
            json.append("\"bookId\":").append(borrow.getBookId()).append(",");
            json.append("\"bookName\":\"").append(escapeJson(borrow.getBookName())).append("\",");
            json.append("\"bookImage\":\"").append(escapeJson(borrow.getBookImage())).append("\",");
            json.append("\"borrowTime\":\"").append(borrow.getBorrowTime()).append("\"");
            json.append("}");
        }

        json.append("]}");
        out.print(json.toString());
    }

    @PostMapping("/return")
    public void returnBook(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        PrintWriter out = resp.getWriter();

        if (user == null) {
            out.print("{\"success\":false,\"message\":\"请先登录\"}");
            return;
        }

        String bookIdStr = req.getParameter("bookId");
        if (bookIdStr == null || bookIdStr.isEmpty()) {
            out.print("{\"success\":false,\"message\":\"书籍ID不能为空\"}");
            return;
        }

        try {
            int bookId = Integer.parseInt(bookIdStr);
            boolean success = borrowService.returnBook(user.getId(), bookId);

            if (success) {
                out.print("{\"success\":true,\"message\":\"归还成功\"}");
            } else {
                out.print("{\"success\":false,\"message\":\"归还失败\"}");
            }
        } catch (NumberFormatException e) {
            out.print("{\"success\":false,\"message\":\"无效的书籍ID\"}");
        }
    }

    private String escapeJson(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t");
    }
}
