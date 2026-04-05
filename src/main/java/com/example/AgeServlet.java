package com.example;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AgeServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        response.setContentType("text/plain; charset=UTF-8");
        
        String ageParam = request.getParameter("age");
        
        if (ageParam == null || ageParam.isEmpty()) {
            response.getWriter().println("Error: age parameter required");
            return;
        }
        
        try {
            int age = Integer.parseInt(ageParam);
            if (age >= 18) {
                response.getWriter().println("Adult");
            } else {
                response.getWriter().println("Underage");
            }
        } catch (NumberFormatException e) {
            response.getWriter().println("Error: age must be a number");
        }
    }
}