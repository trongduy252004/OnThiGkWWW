package com.example.daotrongduy_22717481_17.dao;


import com.example.daotrongduy_22717481_17.entities.Toanha;
import com.example.daotrongduy_22717481_17.utils.DbContext;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ToanhaDAOImpl implements ToanhaDAO {
    @Override
    public List<Toanha> getAll() {
        List<Toanha> list = new ArrayList<>();
        try (Connection conn = DbContext.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM toanha");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Toanha(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4)));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}
