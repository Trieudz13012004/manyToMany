package com.example.manyToMany.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "mon_hoc")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column( name = "ma_mh",length = 20, nullable = false, unique = true)
    private String maMh;

    @Column(name = "ten_mh", length = 100, nullable = false)
    private String tenMh;

    @Column(name = "so_tin_chi", nullable = false)
    private int soTinChi;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<Register> registers;

    public Course() {
    }

    public Course(String maMh, String tenMh, int soTinChi, List<Register> registers) {
        this.maMh = maMh;
        this.tenMh = tenMh;
        this.soTinChi = soTinChi;
        this.registers = registers;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaMh() {
        return maMh;
    }

    public void setMaMh(String maMh) {
        this.maMh = maMh;
    }

    public String getTenMh() {
        return tenMh;
    }

    public void setTenMh(String tenMh) {
        this.tenMh = tenMh;
    }

    public int getSoTinChi() {
        return soTinChi;
    }

    public void setSoTinChi(int soTinChi) {
        this.soTinChi = soTinChi;
    }

    public List<Register> getRegisters() {
        return registers;
    }

    public void setRegisters(List<Register> registers) {
        this.registers = registers;
    }
}
