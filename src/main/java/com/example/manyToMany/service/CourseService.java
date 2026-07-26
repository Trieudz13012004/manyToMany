package com.example.manyToMany.service;

import com.example.manyToMany.DTO.create.CreateCourseDTO;
import com.example.manyToMany.DTO.response.CourseResponseDTO;
import com.example.manyToMany.DTO.response.StudentDTO;
import com.example.manyToMany.entity.Course;
import com.example.manyToMany.entity.Register;
import com.example.manyToMany.repository.CourseRepo;
import com.example.manyToMany.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepo courseRepo;
    @Autowired
    private StudentRepo studentRepo;

    public List<CourseResponseDTO> findAll() {
        List<Course> courses = courseRepo.findAll();
        List<CourseResponseDTO> list = new ArrayList<>();
        for (Course course : courses) {
            CourseResponseDTO courseResponseDTO = new CourseResponseDTO();
            courseResponseDTO.setId(course.getId());
            courseResponseDTO.setMaMonHoc(course.getMaMh());
            courseResponseDTO.setTenMonHoc(course.getTenMh());
            courseResponseDTO.setSoTinChi(course.getSoTinChi());
            List<StudentDTO> students = new ArrayList<>();
            for (Register register : course.getRegisters()){
                StudentDTO studentDTO = new StudentDTO();
                studentDTO.setId(register.getStudent().getId());
                studentDTO.setMaSv(register.getStudent().getMaSv());
                studentDTO.setHoTen(register.getStudent().getHoTen());
                studentDTO.setEmail(register.getStudent().getEmail());
                studentDTO.setNgayDangKy(register.getNgayDangKy());
                studentDTO.setDiem(register.getDiem());
                students.add(studentDTO);
            }
            courseResponseDTO.setStudents(students);
            list.add(courseResponseDTO);
        }
        return list;
    }

    // GET  /course/{id}
    public CourseResponseDTO findAllById(int id) {
        Course course = courseRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy môn học có id: " + id));
        CourseResponseDTO courseResponseDTO = new CourseResponseDTO();

        // Thông tin Course
        courseResponseDTO.setId(course.getId());
        courseResponseDTO.setMaMonHoc(course.getMaMh());
        courseResponseDTO.setTenMonHoc(course.getTenMh());
        courseResponseDTO.setSoTinChi(course.getSoTinChi());

        // Danh sách Student đăng ký môn học
        List<StudentDTO> students = new ArrayList<>();
        for (Register register : course.getRegisters()) {
            StudentDTO studentDTO = new StudentDTO();
            studentDTO.setId(register.getStudent().getId());
            studentDTO.setMaSv(register.getStudent().getMaSv());
            studentDTO.setHoTen(register.getStudent().getHoTen());
            studentDTO.setEmail(register.getStudent().getEmail());
            studentDTO.setNgayDangKy(register.getNgayDangKy());
            studentDTO.setDiem(register.getDiem());
            students.add(studentDTO);
        }
        courseResponseDTO.setStudents(students);
        return courseResponseDTO;
    }

    // POST   /course
    public CourseResponseDTO createCourse(CreateCourseDTO dto) {
        // Tạo Course mới
        Course course = new Course();
        course.setMaMh(dto.getMaMonHoc());
        course.setTenMh(dto.getTenMonHoc());
        course.setSoTinChi(dto.getSoTinChi());
        // Lưu vào database
        Course savedCourse = courseRepo.save(course);
        // Trả về CourseResponseDTO
        CourseResponseDTO responseDTO = new CourseResponseDTO();
        responseDTO.setId(savedCourse.getId());
        responseDTO.setMaMonHoc(savedCourse.getMaMh());
        responseDTO.setTenMonHoc(savedCourse.getTenMh());
        responseDTO.setSoTinChi(savedCourse.getSoTinChi());
        // Course mới chưa có sinh viên
        responseDTO.setStudents(new ArrayList<>());
        return responseDTO;
    }

    // DELETE  /course/{id}
    public CourseResponseDTO deleteById(int id) {
        // 1. Tìm course cần xóa
        Course course = courseRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy môn học có id: " + id));

        // 2. Chuyển Course sang CourseResponseDTO trước khi xóa
        CourseResponseDTO courseResponseDTO = new CourseResponseDTO();
        courseResponseDTO.setId(course.getId());
        courseResponseDTO.setMaMonHoc(course.getMaMh());
        courseResponseDTO.setTenMonHoc(course.getTenMh());
        courseResponseDTO.setSoTinChi(course.getSoTinChi());

        // 3. Lấy danh sách sinh viên của course
        List<StudentDTO> students = new ArrayList<>();
        for (Register register : course.getRegisters()) {
            StudentDTO studentDTO = new StudentDTO();
            studentDTO.setId(register.getStudent().getId());
            studentDTO.setMaSv(register.getStudent().getMaSv());
            studentDTO.setHoTen(register.getStudent().getHoTen());
            studentDTO.setEmail(register.getStudent().getEmail());
            studentDTO.setNgayDangKy(register.getNgayDangKy());
            studentDTO.setDiem(register.getDiem());
            students.add(studentDTO);
        }
        courseResponseDTO.setStudents(students);

        // 4. Xóa course
        // CascadeType.ALL sẽ xử lý các Register liên quan
        courseRepo.deleteById(id);
        // 5. Trả về course vừa bị xóa
        return courseResponseDTO;
    }

    //  PUT  /course/{id}
    public CourseResponseDTO updateCourse(int id, CreateCourseDTO dto) {
        // Tìm Course theo id
        Course course = courseRepo.findById(id).orElseThrow(() -> new RuntimeException(
                "Không tìm thấy môn học có id: " + id));

        // Cập nhật thông tin Course
        course.setMaMh(dto.getMaMonHoc());
        course.setTenMh(dto.getTenMonHoc());
        course.setSoTinChi(dto.getSoTinChi());

        // Lưu Course đã cập nhật
        Course updatedCourse = courseRepo.save(course);

        // Chuyển sang CourseResponseDTO
        CourseResponseDTO responseDTO = new CourseResponseDTO();
        responseDTO.setId(updatedCourse.getId());
        responseDTO.setMaMonHoc(updatedCourse.getMaMh());
        responseDTO.setTenMonHoc(updatedCourse.getTenMh());
        responseDTO.setSoTinChi(updatedCourse.getSoTinChi());

        // Lấy danh sách sinh viên của Course
        List<StudentDTO> students = new ArrayList<>();

        for (Register register : updatedCourse.getRegisters()) {
            StudentDTO studentDTO = new StudentDTO();

            studentDTO.setId(register.getStudent().getId());
            studentDTO.setMaSv(register.getStudent().getMaSv());
            studentDTO.setHoTen(register.getStudent().getHoTen());
            studentDTO.setEmail(register.getStudent().getEmail());
            studentDTO.setNgayDangKy(register.getNgayDangKy());
            studentDTO.setDiem(register.getDiem());
            students.add(studentDTO);
        }
        responseDTO.setStudents(students);
        return responseDTO;
    }
}
