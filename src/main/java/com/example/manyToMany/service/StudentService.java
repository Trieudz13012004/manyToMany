package com.example.manyToMany.service;

import com.example.manyToMany.DTO.create.CreateStudentDTO;
import com.example.manyToMany.DTO.response.CourseDTO;
import com.example.manyToMany.DTO.response.StudentResponseDTO;
import com.example.manyToMany.entity.Register;
import com.example.manyToMany.entity.Student;
import com.example.manyToMany.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepo studentRepo;

    public List<StudentResponseDTO> findAllStudents(){
        List<Student> students = studentRepo.findAll();
        List<StudentResponseDTO> studentResponseDTOS = new ArrayList<>();
        for (Student student : students){
            StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
            studentResponseDTO.setId(student.getId());
            studentResponseDTO.setMaSv(student.getMaSv());
            studentResponseDTO.setEmail(student.getEmail());
            studentResponseDTO.setHoTen(student.getHoTen());
            List<CourseDTO> courseResponseDTOs = new ArrayList<>();
            for (Register register : student.getRegisters()){
                CourseDTO courseResponseDTO = new CourseDTO();
                courseResponseDTO.setDiem(register.getDiem());
                courseResponseDTO.setNgayDangKy(register.getNgayDangKy());
                courseResponseDTO.setId(register.getCourse().getId());
                courseResponseDTO.setTenMonHoc(register.getCourse().getTenMh());
                courseResponseDTO.setMaMonHoc(register.getCourse().getMaMh());
                courseResponseDTO.setSoTinChi(register.getCourse().getSoTinChi());
                courseResponseDTOs.add(courseResponseDTO);
            }
            studentResponseDTO.setLstCouses(courseResponseDTOs);
            studentResponseDTOS.add(studentResponseDTO);
        }
        return studentResponseDTOS;
    }

    // GET /student/{id}
    public StudentResponseDTO getStudentById(int id) {
        Student student = studentRepo.findById(id).orElseThrow(() ->
                new RuntimeException("Không tìm thấy sinh viên có id: " + id));
        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
        // Thông tin Student
        studentResponseDTO.setId(student.getId());
        studentResponseDTO.setMaSv(student.getMaSv());
        studentResponseDTO.setHoTen(student.getHoTen());
        studentResponseDTO.setEmail(student.getEmail());
        // Danh sách Course mà Student đăng ký
        List<CourseDTO> courses = new ArrayList<>();
        for (Register register : student.getRegisters()) {
            CourseDTO courseDTO = new CourseDTO();
            courseDTO.setId(register.getCourse().getId());
            courseDTO.setMaMonHoc(register.getCourse().getMaMh());
            courseDTO.setTenMonHoc(register.getCourse().getTenMh());
            courseDTO.setSoTinChi(register.getCourse().getSoTinChi());
            // Thông tin đăng ký môn học
            courseDTO.setNgayDangKy(register.getNgayDangKy());
            courseDTO.setDiem(register.getDiem());
            courses.add(courseDTO);
        }
        studentResponseDTO.setLstCouses(courses);
        return studentResponseDTO;
    }

    // POST  /student
    public StudentResponseDTO createStudent(CreateStudentDTO dto) {
        // Tạo Student mới
        Student student = new Student();
        student.setMaSv(dto.getMaSv());
        student.setHoTen(dto.getHoTen());
        student.setEmail(dto.getEmail());
        // Lưu vào database
        Student savedStudent = studentRepo.save(student);
        // Chuyển sang DTO trả về
        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
        studentResponseDTO.setId(savedStudent.getId());
        studentResponseDTO.setMaSv(savedStudent.getMaSv());
        studentResponseDTO.setHoTen(savedStudent.getHoTen());
        studentResponseDTO.setEmail(savedStudent.getEmail());
        return studentResponseDTO;
    }

    // DELETE  /student/{id}
    public StudentResponseDTO deleteById(int id) {
        // Tìm Student trước khi xóa
        Student student = studentRepo.findById(id).orElseThrow(() -> new RuntimeException(
                        "Không tìm thấy sinh viên có id: " + id));
        // Chuyển sang DTO trước khi xóa
        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
        studentResponseDTO.setId(student.getId());
        studentResponseDTO.setMaSv(student.getMaSv());
        studentResponseDTO.setHoTen(student.getHoTen());
        studentResponseDTO.setEmail(student.getEmail());
        // Xóa Student
        studentRepo.deleteById(id);
        // Trả về Student vừa xóa
        return studentResponseDTO;
    }

    // PUT   /student/{id}
    public StudentResponseDTO updateStudent(int id, CreateStudentDTO dto) {
        // Tìm Student cần cập nhật
        Student student = studentRepo.findById(id).orElseThrow(() -> new RuntimeException(
                        "Không tìm thấy sinh viên có id: " + id));
        // Cập nhật thông tin
        student.setMaSv(dto.getMaSv());
        student.setHoTen(dto.getHoTen());
        student.setEmail(dto.getEmail());
        // Lưu lại
        Student updatedStudent = studentRepo.save(student);
        // Chuyển sang DTO
        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
        studentResponseDTO.setId(updatedStudent.getId());
        studentResponseDTO.setMaSv(updatedStudent.getMaSv());
        studentResponseDTO.setHoTen(updatedStudent.getHoTen());
        studentResponseDTO.setEmail(updatedStudent.getEmail());
        return studentResponseDTO;
    }
}
