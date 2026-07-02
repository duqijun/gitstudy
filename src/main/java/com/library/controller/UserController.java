package com.library.controller;

import com.library.entity.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@Controller
public class UserController {

    @GetMapping("/currentUser")
    public void getCurrentUser(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=utf-8");
        PrintWriter out = resp.getWriter();

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        if (user != null) {
            out.print("{\"success\":true,\"user\":{");
            out.print("\"id\":" + user.getId() + ",");
            out.print("\"name\":\"" + escapeJson(user.getName()) + "\",");
            out.print("\"username\":\"" + escapeJson(user.getUsername()) + "\",");
            out.print("\"isAdmin\":" + user.getIsAdmin());
            out.print("}}");
        } else {
            out.print("{\"success\":false,\"message\":\"未登录\"}");
        }
    }

    @GetMapping("/user-info")
    public void getUserInfo(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        PrintWriter out = resp.getWriter();

        if (user == null) {
            out.print("{\"success\":false}");
            return;
        }

        // 计算年龄
        int age = calculateAge(user.getBirthDate());

        // 格式化生日显示（只显示月日）
        String birthdayDisplay = formatBirthday(user.getBirthDate());

        out.print(String.format(
            "{\"success\":true,\"name\":\"%s\",\"username\":\"%s\",\"gender\":\"%s\",\"age\":%d,\"birthday\":\"%s\"}",
            escapeJson(user.getName()),
            escapeJson(user.getUsername()),
            escapeJson(user.getGender()),
            age,
            escapeJson(birthdayDisplay)
        ));
    }

    @RequestMapping(value = "/logout", method = {RequestMethod.GET, RequestMethod.POST})
    public void logout(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // 先重定向，再销毁session
        resp.setContentType("text/html;charset=utf-8");
        resp.getWriter().write("<!DOCTYPE html><html><head><meta charset='utf-8'></head><body>");
        resp.getWriter().write("<script>window.location.href='登录.html';</script>");
        resp.getWriter().write("</body></html>");
        resp.getWriter().flush();

        // 销毁session
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }
    }

    private int calculateAge(String birthDateStr) {
        if (birthDateStr == null || birthDateStr.isEmpty()) {
            return 0;
        }
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate birthDate = LocalDate.parse(birthDateStr, formatter);
            LocalDate now = LocalDate.now();
            // 先计算年份差
            int age = now.getYear() - birthDate.getYear();
            // 判断今年生日是否已过，未过则减1
            if (now.getMonthValue() < birthDate.getMonthValue() ||
                (now.getMonthValue() == birthDate.getMonthValue() && now.getDayOfMonth() < birthDate.getDayOfMonth())) {
                age--;
            }
            return age < 0 ? 0 : age;
        } catch (DateTimeParseException e) {
            return 0;
        }
    }

    private String formatBirthday(String birthDateStr) {
        if (birthDateStr == null || birthDateStr.isEmpty()) {
            return "";
        }
        try {
            DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("MM月dd日");
            LocalDate birthDate = LocalDate.parse(birthDateStr, inputFormatter);
            return birthDate.format(outputFormatter);
        } catch (DateTimeParseException e) {
            return birthDateStr;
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
