package com.example;

import com.model.User;

import javax.servlet.http.*;
import java.io.IOException;

public class PaymentServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        User user = new User("Payment");

        resp.setContentType("text/html");
        resp.getWriter().write("<h1>Hello " + user.getName() + "</h1>");
    }
}
