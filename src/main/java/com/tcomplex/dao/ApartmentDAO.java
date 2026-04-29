package com.tcomplex.dao;


import com.tcomplex.model.Apartment;
import com.tcomplex.utils.DBConnection;

import java.sql.*;
import java.sql.Date;
import java.util.*;

public class ApartmentDAO {

    public boolean isCodeExist(String code) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM apartment WHERE code=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, code);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public void insert(Apartment a) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO apartment VALUES (null,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, a.getCode());
            ps.setDouble(2, a.getArea());
            ps.setString(3, a.getStatus());
            ps.setInt(4, a.getFloor());
            ps.setString(5, a.getType());
            ps.setString(6, a.getDescription());
            ps.setDouble(7, a.getPrice());
            ps.setDate(8, Date.valueOf(a.getStartDate()));
            ps.setDate(9, Date.valueOf(a.getEndDate()));
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Apartment> findAll() {
        List<Apartment> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM apartment ORDER BY area ASC";
            ResultSet rs = conn.createStatement().executeQuery(sql);

            while (rs.next()) {
                Apartment a = new Apartment();
                a.setId(rs.getInt(1));
                a.setCode(rs.getString(2));
                a.setArea(rs.getDouble(3));
                a.setStatus(rs.getString(4));
                a.setFloor(rs.getInt(5));
                a.setType(rs.getString(6));
                a.setDescription(rs.getString(7));
                a.setPrice(rs.getDouble(8));
                a.setStartDate(rs.getString(9));
                a.setEndDate(rs.getString(10));
                list.add(a);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void delete(int id) {
        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM apartment WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Apartment> search(String type, String floor, String price) {
        List<Apartment> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM apartment WHERE 1=1";

            if (!type.isEmpty()) sql += " AND type='" + type + "'";
            if (!floor.isEmpty()) sql += " AND floor=" + floor;
            if (!price.isEmpty()) sql += " AND price<=" + price;

            ResultSet rs = conn.createStatement().executeQuery(sql);

            while (rs.next()) {
                Apartment a = new Apartment();
                a.setId(rs.getInt(1));
                a.setCode(rs.getString(2));
                a.setArea(rs.getDouble(3));
                a.setStatus(rs.getString(4));
                a.setFloor(rs.getInt(5));
                a.setType(rs.getString(6));
                a.setPrice(rs.getDouble(8));
                list.add(a);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}