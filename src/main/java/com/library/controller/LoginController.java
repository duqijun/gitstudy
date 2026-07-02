package com.library.controller;

import com.library.entity.User;
import com.library.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    @RequestMapping(value = "/login", method = {RequestMethod.GET, RequestMethod.POST})
    public void login(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (username == null || password == null || username.trim().isEmpty() || password.trim().isEmpty()) {
            out.println("<script>alert('账号和密码不能为空！');history.back();</script>");
            return;
        }

        try {
            User loginUser = userService.login(username, password);

            if (loginUser != null) {
                // 保存用户信息到Session
                HttpSession session = req.getSession();
                session.setAttribute("user", loginUser);

                // 检查是否为管理员
                if (loginUser.getIsAdmin() == 1) {
                    // 管理员跳转到后台管理页面
                    out.println("<script>alert('管理员登录成功！');window.location.href='admin.html';</script>");
                } else {
                    // 普通用户跳转到首页
                    out.println("<script>alert('登录成功！3秒后跳转到首页');");
                    out.println("setTimeout(function(){window.location.href='首页.html'},3000);</script>");
                }
            } else {
                out.println("<script>alert('账号或密码错误！');history.back();</script>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<script>alert('系统异常！');history.back();</script>");
        }
    }
}
