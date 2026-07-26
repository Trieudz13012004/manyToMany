package com.example.manyToMany.DTO.response;

import java.util.List;

public class StudentResponseDTO {
    private int id;
    private String maSv;
    private String hoTen;
    private String email;
    List<CourseDTO> lstCouses;

    public StudentResponseDTO() {
    }

    public StudentResponseDTO(int id, String maSv, String hoTen, String email, List<CourseDTO> lstCouses) {
        this.id = id;
        this.maSv = maSv;
        this.hoTen = hoTen;
        this.email = email;
        this.lstCouses = lstCouses;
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

    public List<CourseDTO> getLstCouses() {
        return lstCouses;
    }

    public void setLstCouses(List<CourseDTO> lstCouses) {
        this.lstCouses = lstCouses;
    }
}
