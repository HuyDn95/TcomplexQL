package com.tcomplex.controller;

import com.tcomplex.service.ApartmentService;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class ListApartmentServlet extends HttpServlet {

    ApartmentService service = new ApartmentService();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setAttribute("list", service.getAll());
        req.getRequestDispatcher("list.jsp").forward(req, resp);
    }
}