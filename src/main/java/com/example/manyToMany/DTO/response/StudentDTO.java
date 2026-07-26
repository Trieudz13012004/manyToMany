package com.example.manyToMany.DTO.response;

import java.time.LocalDate;

public class StudentDTO {
    private int id;
    private String maSv;
    private String hoTen;
    private String email;
    private LocalDate ngayDangKy;
    private double diem;

    public StudentDTO() {
    }

    public StudentDTO(int id, String maSv, String hoTen, String email, LocalDate ngayDangKy, double diem) {
        this.id = id;
        this.maSv = maSv;
        this.hoTen = hoTen;
        this.email = email;
        this.ngayDangKy = ngayDangKy;
        this.diem = diem;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaSv() {
        return maSv;
    }

    public void setMaSv(String maSv) {
        this.maSv = maSv;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getNgayDangKy() {
        return ngayDangKy;
    }

    public void setNgayDangKy(LocalDate ngayDangKy) {
        this.ngayDangKy = ngayDangKy;
    }

    public double getDiem() {
        return diem;
    }

    public void setDiem(double diem) {
        this.diem = diem;
    }
}
