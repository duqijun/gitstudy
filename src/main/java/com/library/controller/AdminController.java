package com.library.controller;

import com.library.entity.Book;
import com.library.entity.User;
import com.library.service.BookService;
import com.library.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private BookService bookService;

    private boolean checkAdmin(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession();
        User currentUser = (User) session.getAttribute("user");

        if (currentUser == null || currentUser.getIsAdmin() != 1) {
            resp.setContentType("application/json;charset=utf-8");
            PrintWriter out = resp.getWriter();
            out.print("{\"success\":false,\"message\":\"无权限访问\"}");
            return false;
        }
        return true;
    }

    @GetMapping("/users")
    public void getAllUsers(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (!checkAdmin(req, resp)) return;

        resp.setContentType("application/json;charset=utf-8");
        PrintWriter out = resp.getWriter();

        List<User> users = userService.getAllUsers();
        out.print("{\"success\":true,\"users\":" + usersToJson(users) + "}");
    }

    @PostMapping("/updateUser")
    public void updateUser(@RequestBody Map<String, Object> payload, HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (!checkAdmin(req, resp)) return;

        resp.setContentType("application/json;charset=utf-8");
        PrintWriter out = resp.getWriter();

        try {
            int userId = Integer.parseInt(payload.get("id").toString());
            String name = payload.getOrDefault("name", "").toString();
            String email = payload.getOrDefault("email", "").toString();
            String gender = payload.getOrDefault("gender", "").toString();
            String birthDate = payload.getOrDefault("birthDate", "").toString();

            // 验证日期格式
            if (birthDate != null && !birthDate.isEmpty() && !isValidDate(birthDate)) {
                out.print("{\"success\":false,\"message\":\"日期格式不正确，请使用 yyyy-MM-dd 格式\"}");
                return;
            }

            User user = new User();
            user.setId(userId);
            user.setName(name);
            user.setEmail(email);
            user.setGender(gender);
            user.setBirthDate(birthDate);

            boolean result = userService.updateUser(user);
            if (result) {
                out.print("{\"success\":true,\"message\":\"修改成功\"}");
            } else {
                out.print("{\"success\":false,\"message\":\"修改失败\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            out.print("{\"success\":false,\"message\":\"修改失败: " + e.getMessage() + "\"}");
        }
    }

    @DeleteMapping("/deleteUser")
    public void deleteUser(@RequestParam("id") Integer id, HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (!checkAdmin(req, resp)) return;

        resp.setContentType("application/json;charset=utf-8");
        PrintWriter out = resp.getWriter();

        if (id == null) {
            out.print("{\"success\":false,\"message\":\"用户ID不能为空\"}");
            return;
        }

        boolean result = userService.deleteUser(id);
        if (result) {
            out.print("{\"success\":true,\"message\":\"删除成功\"}");
        } else {
            out.print("{\"success\":false,\"message\":\"删除失败或无法删除管理员\"}");
        }
    }

    @PostMapping("/changeStock")
    public void changeStock(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (!checkAdmin(req, resp)) return;

        resp.setContentType("application/json;charset=utf-8");
        PrintWriter out = resp.getWriter();

        String bookIdStr = req.getParameter("bookId");
        String changeStr = req.getParameter("change");

        if (bookIdStr == null || changeStr == null) {
            out.print("{\"success\":false,\"message\":\"参数错误\"}");
            return;
        }

        try {
            int bookId = Integer.parseInt(bookIdStr);
            int change = Integer.parseInt(changeStr);

            boolean result = bookService.changeStock(bookId, change);
            if (result) {
                out.print("{\"success\":true,\"message\":\"库存更新成功\"}");
            } else {
                out.print("{\"success\":false,\"message\":\"库存不足，无法减少\"}");
            }
        } catch (Exception e) {
            out.print("{\"success\":false,\"message\":\"操作失败: " + e.getMessage() + "\"}");
        }
    }

    @PostMapping("/updateBook")
    public void updateBook(@RequestBody Map<String, Object> payload, HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (!checkAdmin(req, resp)) return;

        resp.setContentType("application/json;charset=utf-8");
        PrintWriter out = resp.getWriter();

        try {
            int bookId = Integer.parseInt(payload.get("id").toString());
            String name = payload.getOrDefault("name", "").toString();
            String author = payload.getOrDefault("author", "").toString();
            String publisher = payload.getOrDefault("publisher", "").toString();
            String publishTime = payload.getOrDefault("publishTime", "").toString();
            String description = payload.getOrDefault("description", "").toString();
            String image = payload.getOrDefault("image", "").toString();

            Book book = new Book();
            book.setId(bookId);
            book.setName(name);
            book.setAuthor(author);
            book.setPublisher(publisher);
            book.setPublishTime(publishTime);
            book.setDescription(description);
            book.setImage(image);

            boolean result = bookService.updateBook(book);
            if (result) {
                out.print("{\"success\":true,\"message\":\"修改成功\"}");
            } else {
                out.print("{\"success\":false,\"message\":\"修改失败\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            out.print("{\"success\":false,\"message\":\"修改失败: " + e.getMessage() + "\"}");
        }
    }

    @DeleteMapping("/deleteBook")
    public void deleteBook(@RequestParam("id") Integer id, HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (!checkAdmin(req, resp)) return;

        resp.setContentType("application/json;charset=utf-8");
        PrintWriter out = resp.getWriter();

        if (id == null) {
            out.print("{\"success\":false,\"message\":\"图书ID不能为空\"}");
            return;
        }

        boolean result = bookService.deleteBook(id);
        if (result) {
            out.print("{\"success\":true,\"message\":\"删除成功\"}");
        } else {
            out.print("{\"success\":false,\"message\":\"删除失败\"}");
        }
    }

    @PostMapping("/addBook")
    public void addBook(@RequestBody Map<String, Object> payload, HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (!checkAdmin(req, resp)) return;

        resp.setContentType("application/json;charset=utf-8");
        PrintWriter out = resp.getWriter();

        try {
            String name = payload.getOrDefault("name", "").toString();
            String author = payload.getOrDefault("author", "").toString();
            String publisher = payload.getOrDefault("publisher", "").toString();
            String publishTime = payload.getOrDefault("publishTime", "").toString();
            String image = payload.getOrDefault("image", "").toString();
            String description = payload.getOrDefault("description", "").toString();
            int stock = payload.containsKey("stock") ? Integer.parseInt(payload.get("stock").toString()) : 1;

            Book book = new Book();
            book.setName(name);
            book.setAuthor(author);
            book.setPublisher(publisher);
            book.setPublishTime(publishTime);
            book.setImage(image);
            book.setDescription(description);
            book.setStock(stock);

            boolean result = bookService.addBook(book);
            if (result) {
                out.print("{\"success\":true,\"message\":\"添加成功\"}");
            } else {
                out.print("{\"success\":false,\"message\":\"添加失败\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            out.print("{\"success\":false,\"message\":\"添加失败: " + e.getMessage() + "\"}");
        }
    }

    // 将用户列表转换为JSON字符串
    private String usersToJson(List<User> users) {
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            json.append("{");
            json.append("\"id\":").append(user.getId()).append(",");
            json.append("\"name\":\"").append(escapeJson(user.getName())).append("\",");
            json.append("\"username\":\"").append(escapeJson(user.getUsername())).append("\",");
            json.append("\"email\":\"").append(escapeJson(user.getEmail() != null ? user.getEmail() : "")).append("\",");
            json.append("\"gender\":\"").append(escapeJson(user.getGender() != null ? user.getGender() : "")).append("\",");
            json.append("\"birthDate\":\"").append(escapeJson(user.getBirthDate() != null ? user.getBirthDate() : "")).append("\"");
            json.append("}");
            if (i < users.size() - 1) json.append(",");
        }
        json.append("]");
        return json.toString();
    }

    private String escapeJson(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r");
    }

    // 验证日期格式是否正确（yyyy-MM-dd）
    private boolean isValidDate(String dateStr) {
        if (dateStr == null || dateStr.isEmpty()) {
            return true;
        }
        String regex = "^\\d{4}-\\d{2}-\\d{2}$";
        if (!dateStr.matches(regex)) {
            return false;
        }
        try {
            String[] parts = dateStr.split("-");
            int year = Integer.parseInt(parts[0]);
            int month = Integer.parseInt(parts[1]);
            int day = Integer.parseInt(parts[2]);

            if (year < 1900 || year > 2100) return false;
            if (month < 1 || month > 12) return false;

            int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
            if (month == 2 && isLeapYear(year)) {
                return day >= 1 && day <= 29;
            } else {
                return day >= 1 && day <= daysInMonth[month - 1];
            }
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }
}
