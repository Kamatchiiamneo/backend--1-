package com.example.backend.service;
import com.example.backend.entity.Student;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
@Service
public class StudentService {
    // Collection
    private List<Student> students = new ArrayList<>();
    // CREATE
    public Student addStudent(Student student) {
        students.add(student);
        return student;
    }
    // READ
    public List<Student> getAllStudents() {

        return students;
    }
    // UPDATE
    public Student updateStudent(int id, Student updatedStudent) {
        for (Student student : students) {
            if (student.getId() == id) {
                student.setName(updatedStudent.getName());
                student.setEmail(updatedStudent.getEmail());
                student.setCourse(updatedStudent.getCourse());
                return student;
            }
        }
        return null;
    }
    // DELETE
    public boolean deleteStudent(int id) {
        return students.removeIf(
            student -> student.getId() == id
        );
    }
}