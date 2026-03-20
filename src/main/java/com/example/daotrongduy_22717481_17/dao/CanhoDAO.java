package com.example.daotrongduy_22717481_17.dao;
import com.example.daotrongduy_22717481_17.entities.Canho;
import java.util.List;

public interface CanhoDAO {
    List<Canho> getAll();
    Canho getById(String id);
    List<Canho> searchByName(String name);
    List<Canho> getByToaNha(String maToa);
    boolean update(Canho ch);
}
