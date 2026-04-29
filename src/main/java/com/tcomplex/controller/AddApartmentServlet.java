package com.tcomplex.controller;

import com.tcomplex.model.Apartment;
import com.tcomplex.service.ApartmentService;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class AddApartmentServlet extends HttpServlet {

    ApartmentService service = new ApartmentService();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String code = req.getParameter("code");

        if (service.checkCode(code)) {
            req.setAttribute("error", "Mã mặt bằng vừa thêm đã tồn tại");
            req.getRequestDispatcher("add.jsp").forward(req, resp);
            return;
        }

        Apartment a = new Apartment();
        a.setCode(code);
        a.setArea(Double.parseDouble(req.getParameter("area")));
        a.setStatus(req.getParameter("status"));
        a.setFloor(Integer.parseInt(req.getParameter("floor")));
        a.setType(req.getParameter("type"));
        a.setDescription(req.getParameter("description"));
        a.setPrice(Double.parseDouble(req.getParameter("price")));
        a.setStartDate(req.getParameter("startDate"));
        a.setEndDate(req.getParameter("endDate"));

        service.add(a);

        resp.sendRedirect("list");
    }
}