package com.tcomplex.controller;

import com.tcomplex.service.ApartmentService;

import javax.servlet.http.*;
import java.io.IOException;

public class DeleteApartmentServlet extends HttpServlet {

    ApartmentService service = new ApartmentService();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        service.delete(id);

        resp.sendRedirect("list");
    }
}