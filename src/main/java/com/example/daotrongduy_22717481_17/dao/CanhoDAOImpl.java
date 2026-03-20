package com.example.daotrongduy_22717481_17.dao;

import com.example.daotrongduy_22717481_17.entities.Canho;
import com.example.daotrongduy_22717481_17.utils.DbContext;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CanhoDAOImpl implements CanhoDAO {

    private Canho mapResultSetToCanho(ResultSet rs) throws SQLException {
        return new Canho(rs.getString("MACANHO"), rs.getString("TENCANHO"),
                rs.getString("HINHANH"),
                rs.getDouble("GIATHUE"),rs.getString("MATOA"), rs.getFloat("DIENTICH")
                 );
    }

    @Override
    public List<Canho> getAll() {
        List<Canho> list = new ArrayList<>();
        try (Connection conn = DbContext.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM canho");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapResultSetToCanho(rs));
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public Canho getById(String id) {
        try (Connection conn = DbContext.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM canho WHERE MACANHO = ?")) {
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSetToCanho(rs);
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<Canho> searchByName(String name) {
        List<Canho> list = new ArrayList<>();
        try (Connection conn = DbContext.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM canho WHERE TENCANHO LIKE ?")) {
            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapResultSetToCanho(rs));
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public List<Canho> getByToaNha(String maToa) {
        List<Canho> list = new ArrayList<>();
        try (Connection conn = DbContext.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM canho WHERE MATOA = ?")) {
            ps.setString(1, maToa);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapResultSetToCanho(rs));
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public boolean update(Canho ch) {
        String sql = "UPDATE canho SET TENCANHO=?, GIATHUE=?, DIENTICH=?, HINHANH=?, MATOA=? WHERE MACANHO=?";
        try (Connection conn = DbContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ch.getTenCanHo());
            ps.setDouble(2, ch.getGiaThue());
            ps.setFloat(3, ch.getDienTich());
            ps.setString(4, ch.getHinhAnh());
            ps.setString(5, ch.getMaToa());
            ps.setString(6, ch.getMaCanHo());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }
}
