package com.example.webmasterdotnetvn.tablayoutviewpagerbaitap; // (Sửa lại package của bạn)

public class ItemModel {
    int hinhAnh;
    String ten;
    String moTa;

    public ItemModel(int hinhAnh, String ten, String moTa) {
        this.hinhAnh = hinhAnh;
        this.ten = ten;
        this.moTa = moTa;
    }

    public int getHinhAnh() { return hinhAnh; }
    public String getTen() { return ten; }
    public String getMoTa() { return moTa; }
}