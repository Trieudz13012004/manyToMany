package com.example.manyToMany.service;

import com.example.manyToMany.DTO.create.CreateRegisterDTO;
import com.example.manyToMany.DTO.response.RegisterResponseDTO;
import com.example.manyToMany.entity.Course;
import com.example.manyToMany.entity.Register;
import com.example.manyToMany.entity.Student;
import com.example.manyToMany.repository.CourseRepo;
import com.example.manyToMany.repository.RegisterRepo;
import com.example.manyToMany.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RegisterService {
    @Autowired
    private RegisterRepo registerRepo;
    @Autowired
    private StudentRepo studentRepo;
    @Autowired
    private CourseRepo courseRepo;

    public RegisterService(RegisterRepo registerRepo, StudentRepo studentRepo, CourseRepo courseRepo) {
        this.registerRepo = registerRepo;
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
    }

    // GET /register
    // Lấy tất cả đăng ký
    public List<RegisterResponseDTO> findAllRegisters() {
        List<Register> registers = registerRepo.findAll();
        List<RegisterResponseDTO> registerResponseDTOS = new ArrayList<>();
        for (Register register : registers) {
            RegisterResponseDTO dto = new RegisterResponseDTO();

            // Thông tin đăng ký
            dto.setId(register.getId());
            dto.setNgayDangKy(register.getNgayDangKy());
            dto.setDiem(register.getDiem());

            // Thông tin Student
            if (register.getStudent() != null) {
                dto.setStudentId(register.getStudent().getId());
                dto.setMaSv(register.getStudent().getMaSv());
                dto.setHoTen(register.getStudent().getHoTen());
            }

            // Thông tin Course
            if (register.getCourse() != null) {
                dto.setCourseId(register.getCourse().getId());
                dto.setMaMonHoc(register.getCourse().getMaMh());
                dto.setTenMonHoc(register.getCourse().getTenMh());
            }
            registerResponseDTOS.add(dto);
        }
        return registerResponseDTOS;
    }


    // GET /register/{id}
    // Lấy đăng ký theo ID
    public RegisterResponseDTO getRegisterById(int id) {
        Register register = registerRepo.findById(id).orElseThrow(() -> new RuntimeException(
                "Không tìm thấy đăng ký có id: " + id
                ));
        RegisterResponseDTO dto = new RegisterResponseDTO();

        // Thông tin đăng ký
        dto.setId(register.getId());
        dto.setNgayDangKy(register.getNgayDangKy());
        dto.setDiem(register.getDiem());

        // Thông tin Student
        if (register.getStudent() != null) {
            dto.setStudentId(register.getStudent().getId());
            dto.setMaSv(register.getStudent().getMaSv());
            dto.setHoTen(register.getStudent().getHoTen());
        }

        // Thông tin Course
        if (register.getCourse() != null) {
            dto.setCourseId(register.getCourse().getId());
            dto.setMaMonHoc(register.getCourse().getMaMh());
            dto.setTenMonHoc(register.getCourse().getTenMh());
        }
        return dto;
    }

    // POST /register
    //  {
    //        "courseId": 3,
    //        "studentId": 2,
    //        "diem": 8.9,
    //        "ngayDangKy": "2026-07-27"
    //}
    // Tạo đăng ký mới
    public RegisterResponseDTO createRegister(CreateRegisterDTO dto) {
        // Tìm Student
        Student student = studentRepo.findById(dto.getStudentId())
                .orElseThrow(() -> new RuntimeException(
                        "Không tìm thấy sinh viên có id: " + dto.getStudentId()
                ));

        // Tìm Course
        Course course = courseRepo.findById(dto.getCourseId())
                .orElseThrow(() -> new RuntimeException(
                        "Không tìm thấy môn học có id: " + dto.getCourseId()
                ));

        // Tạo Register
        Register register = new Register();

        register.setNgayDangKy(dto.getNgayDangKy());
        register.setDiem(dto.getDiem());

        // Gán Student và Course
        register.setStudent(student);
        register.setCourse(course);

        // Lưu DB
        Register savedRegister = registerRepo.save(register);

        // Chuyển sang DTO
        RegisterResponseDTO responseDTO = new RegisterResponseDTO();

        responseDTO.setId(savedRegister.getId());
        responseDTO.setNgayDangKy(savedRegister.getNgayDangKy());
        responseDTO.setDiem(savedRegister.getDiem());

        responseDTO.setStudentId(student.getId());
        responseDTO.setMaSv(student.getMaSv());
        responseDTO.setHoTen(student.getHoTen());

        responseDTO.setCourseId(course.getId());
        responseDTO.setMaMonHoc(course.getMaMh());
        responseDTO.setTenMonHoc(course.getTenMh());

        return responseDTO;
    }

    // DELETE  /register/{id}
    public RegisterResponseDTO deleteById(int id) {
        // Tìm Register trước khi xóa
        Register register = registerRepo.findById(id).orElseThrow(() -> new RuntimeException(
                        "Không tìm thấy đăng ký có id: " + id
                ));
        // Chuyển sang DTO trước khi xóa
        RegisterResponseDTO responseDTO = new RegisterResponseDTO();
        // Thông tin Register
        responseDTO.setId(register.getId());
        responseDTO.setNgayDangKy(register.getNgayDangKy());
        responseDTO.setDiem(register.getDiem());
        // Thông tin Student
        if (register.getStudent() != null) {
            responseDTO.setStudentId(register.getStudent().getId());
            responseDTO.setMaSv(register.getStudent().getMaSv());
            responseDTO.setHoTen(register.getStudent().getHoTen());
        }
        // Thông tin Course
        if (register.getCourse() != null) {
            responseDTO.setCourseId(register.getCourse().getId());
            responseDTO.setMaMonHoc(register.getCourse().getMaMh());
            responseDTO.setTenMonHoc(register.getCourse().getTenMh());
        }
        // Xóa Register
        registerRepo.deleteById(id);
        // Trả về Register vừa xóa
        return responseDTO;
    }

    // PUT /register/{id}
    // Cập nhật đăng ký
    public RegisterResponseDTO updateRegister(int id, CreateRegisterDTO dto) {

        // Tìm Register cần cập nhật
        Register register = registerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Không tìm thấy đăng ký có id: " + id
                ));

        // Tìm Student mới
        Student student = studentRepo.findById(dto.getStudentId())
                .orElseThrow(() -> new RuntimeException(
                        "Không tìm thấy sinh viên có id: " + dto.getStudentId()
                ));

        // Tìm Course mới
        Course course = courseRepo.findById(dto.getCourseId())
                .orElseThrow(() -> new RuntimeException(
                        "Không tìm thấy môn học có id: " + dto.getCourseId()
                ));

        // Cập nhật thông tin
        register.setNgayDangKy(dto.getNgayDangKy());
        register.setDiem(dto.getDiem());
        register.setStudent(student);
        register.setCourse(course);

        // Lưu lại
        Register updatedRegister = registerRepo.save(register);

        // Chuyển sang DTO
        RegisterResponseDTO responseDTO = new RegisterResponseDTO();

        responseDTO.setId(updatedRegister.getId());
        responseDTO.setNgayDangKy(updatedRegister.getNgayDangKy());
        responseDTO.setDiem(updatedRegister.getDiem());

        responseDTO.setStudentId(student.getId());
        responseDTO.setMaSv(student.getMaSv());
        responseDTO.setHoTen(student.getHoTen());

        responseDTO.setCourseId(course.getId());
        responseDTO.setMaMonHoc(course.getMaMh());
        responseDTO.setTenMonHoc(course.getTenMh());

        return responseDTO;
    }
}
