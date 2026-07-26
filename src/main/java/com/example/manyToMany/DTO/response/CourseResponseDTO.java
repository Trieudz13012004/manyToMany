package com.example.manyToMany.DTO.response;

import java.util.List;

public class CourseResponseDTO {
    private int id;
    private String maMonHoc;
    private String tenMonHoc;
    private int soTinChi;
    List<StudentDTO> students;

    public CourseResponseDTO() {
    }

    public CourseResponseDTO(int id, String maMonHoc, String tenMonHoc, int soTinChi, List<StudentDTO> students) {
        this.id = id;
        this.maMonHoc = maMonHoc;
        this.tenMonHoc = tenMonHoc;
        this.soTinChi = soTinChi;
        this.students = students;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaMonHoc() {
        return maMonHoc;
    }

    public void setMaMonHoc(String maMonHoc) {
        this.maMonHoc = maMonHoc;
    }

    public String getTenMonHoc() {
        return tenMonHoc;
    }

    public void setTenMonHoc(String tenMonHoc) {
        this.tenMonHoc = tenMonHoc;
    }

    public int getSoTinChi() {
        return soTinChi;
    }

    public void setSoTinChi(int soTinChi) {
        this.soTinChi = soTinChi;
    }

    public List<StudentDTO> getStudents() {
        return students;
    }

    public void setStudents(List<StudentDTO> students) {
        this.students = students;
    }
}
