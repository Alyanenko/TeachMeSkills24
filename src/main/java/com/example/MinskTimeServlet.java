package com.example;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneId;

@WebServlet("/minsk")
public class MinskTimeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/plain");
        String time = LocalDateTime.now(ZoneId.of("Europe/Minsk")).toString().substring(0, 19);
        resp.getWriter().println("Время в Минске: " + time);
    }
}

