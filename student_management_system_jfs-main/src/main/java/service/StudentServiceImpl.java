package service;

import java.util.List;

import dao.IStudentDAO;
import dao.StudentDAOImpl;
import model.Student;

/**
 * Implementation of IStudentService
 * Contains business logic and validation
 */
public class StudentServiceImpl implements IStudentService {

    private IStudentDAO studentDAO;

    public StudentServiceImpl() {
        this.studentDAO = new StudentDAOImpl();
    }

    // Constructor injection for better testability
    public StudentServiceImpl(IStudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    @Override
    public boolean registerStudent(Student student) {
        // Add business logic/validation here
        if (!validateStudent(student)) {
            return false;
        }
        return studentDAO.addStudent(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }

    @Override
    public Student findStudentById(int id) {
        if (id <= 0) {
            return null;
        }
        return studentDAO.getStudentById(id);
    }

    @Override
    public boolean updateStudentInfo(Student student) {
        if (!validateStudent(student)) {
            return false;
        }
        return studentDAO.updateStudent(student);
    }

    @Override
    public boolean removeStudent(int id) {
        if (id <= 0) {
            return false;
        }
        return studentDAO.deleteStudent(id);
    }

    @Override
    public List<Student> searchStudents(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllStudents();
        }
        return studentDAO.searchStudents(keyword);
    }

    @Override
    public boolean validateStudent(Student student) {
        // Validate name
        if ((student == null) || student.getName() == null || student.getName().trim().isEmpty()) {
            return false;
        }

        // Validate email
        if (student.getEmail() == null || !student.getEmail().contains("@")) {
            return false;
        }

        // Validate course
        if (student.getCourse() == null || student.getCourse().trim().isEmpty()) {
            return false;
        }

        // Validate enrollment date
        if (student.getEnrollmentDate() == null) {
            return false;
        }

        return true;
    }
}