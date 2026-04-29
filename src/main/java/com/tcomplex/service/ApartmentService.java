package com.tcomplex.service;

import com.tcomplex.dao.ApartmentDAO;
import com.tcomplex.model.Apartment;

import java.util.List;

public class ApartmentService {
    ApartmentDAO dao = new ApartmentDAO();

    public void add(Apartment a) {
        dao.insert(a);
    }

    public boolean checkCode(String code) {
        return dao.isCodeExist(code);
    }

    public List<Apartment> getAll() {
        return dao.findAll();
    }

    public void delete(int id) {
        dao.delete(id);
    }

    public List<Apartment> search(String type, String floor, String price) {
        return dao.search(type, floor, price);
    }
}