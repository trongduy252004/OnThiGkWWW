package com.example.daotrongduy_22717481_17.entities;

public class Canho {
    private String maCanHo, tenCanHo, hinhAnh, maToa;
    private double giaThue;
    private float dienTich;

    public Canho(String maCanHo, String tenCanHo, String hinhAnh, double giaThue, String maToa, float dienTich) {
        this.maCanHo = maCanHo;
        this.tenCanHo = tenCanHo;
        this.hinhAnh = hinhAnh;
        this.giaThue = giaThue;
        this.maToa = maToa;
        this.dienTich = dienTich;
    }

    public String getMaCanHo() {
        return maCanHo;
    }

    public void setMaCanHo(String maCanHo) {
        this.maCanHo = maCanHo;
    }

    public String getTenCanHo() {
        return tenCanHo;
    }

    public void setTenCanHo(String tenCanHo) {
        this.tenCanHo = tenCanHo;
    }

    public String getMaToa() {
        return maToa;
    }

    public void setMaToa(String maToa) {
        this.maToa = maToa;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

    public double getGiaThue() {
        return giaThue;
    }

    public void setGiaThue(double giaThue) {
        this.giaThue = giaThue;
    }

    public float getDienTich() {
        return dienTich;
    }

    public void setDienTich(float dienTich) {
        this.dienTich = dienTich;
    }


}
