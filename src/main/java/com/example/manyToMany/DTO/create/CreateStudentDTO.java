package com.example.manyToMany.DTO.create;

public class CreateStudentDTO {
    private String maSv;
    private String hoTen;
    private String email;

    public CreateStudentDTO() {
    }

    public CreateStudentDTO(String maSv, String hoTen, String email) {
        this.maSv = maSv;
        this.hoTen = hoTen;
        this.email = email;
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
}
