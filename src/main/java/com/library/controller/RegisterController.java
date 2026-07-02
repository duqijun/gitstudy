package com.library.controller;

import com.library.entity.User;
import com.library.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@Controller
public class RegisterController {

    @Autowired
    private UserService userService;

    @RequestMapping(value = "/register", method = {RequestMethod.GET, RequestMethod.POST})
    public void register(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String gender = req.getParameter("gender");
        String birthDate = req.getParameter("birthDate");

        if (username == null || password == null || username.trim().isEmpty() || password.trim().isEmpty()) {
            out.println("<script>alert('账号密码不能为空！');history.back();</script>");
            return;
        }

        try {
            User user = new User();
            user.setName(name);
            user.setUsername(username);
            user.setEmail(email);
            user.setPassword(password);
            user.setGender(gender);
            user.setBirthDate(birthDate);
            boolean flag = userService.register(user);

            if (flag) {
                out.println("<script>alert('注册成功！');window.location.href='登录.html';</script>");
            } else {
                out.println("<script>alert('用户名已存在！');history.back();</script>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<script>alert('注册异常！');history.back();</script>");
        }
    }
}
