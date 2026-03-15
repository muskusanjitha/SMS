package service;

import java.util.List;

import model.Student;

/**
 * Service layer interface for business logic operations
 * Acts as a bridge between Controller (Servlet) and DAO layer
 */
public interface IStudentService {

    /**
     * Registers a new student
     * @param student Student to be registered
     * @return true if registration successful
     */
    boolean registerStudent(Student student);

    /**
     * Gets all registered students
     * @return List of all students
     */
    List<Student> getAllStudents();

    /**
     * Finds a student by ID
     * @param id Student ID
     * @return Student object or null
     */
    Student findStudentById(int id);

    /**
     * Updates student information
     * @param student Student with updated information
     * @return true if update successful
     */
    boolean updateStudentInfo(Student student);

    /**
     * Removes a student from the system
     * @param id Student ID to remove
     * @return true if removal successful
     */
    boolean removeStudent(int id);

    /**
     * Searches students by keyword
     * @param keyword Search term
     * @return List of matching students
     */
    List<Student> searchStudents(String keyword);

    /**
     * Validates student data before saving
     * @param student Student to validate
     * @return true if valid
     */
    boolean validateStudent(Student student);
}