package com.example.productdiscountcalculator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "DiscountServlet", urlPatterns = "/discount")
public class DiscountServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String description = request.getParameter("description");
        double price = Double.parseDouble(request.getParameter("price"));
        double discount = Double.parseDouble(request.getParameter("discount"));

        double discountAmount = price * discount * 0.01;
        double discountPrice = price - discountAmount;

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter writer = response.getWriter();

        writer.println("<html>");
        writer.println("<head><title>Discount Result</title></head>");
        writer.println("<body>");
        writer.println("<h2>Discount Calculation Result</h2>");
        writer.println("<p><b>Product Description:</b> " + description + "</p>");
        writer.println("<p><b>List Price:</b> " + price + "</p>");
        writer.println("<p><b>Discount Percent:</b> " + discount + "%</p>");
        writer.println("<p><b>Discount Amount:</b> " + discountAmount + "</p>");
        writer.println("<p><b>Discount Price:</b> " + discountPrice + "</p>");
        writer.println("<br><a href=\"index.jsp\">← Back</a>");
        writer.println("</body>");
        writer.println("</html>");
    }
}
