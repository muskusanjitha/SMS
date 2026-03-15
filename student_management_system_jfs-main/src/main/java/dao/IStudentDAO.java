package dao;

import java.util.List;

import model.Student;

/**
 * Interface for Student Data Access Object
 * Defines all CRUD operations for Student entity
 */
public interface IStudentDAO {

    /**
     * Adds a new student to the database
     * @param student Student object to be added
     * @return true if student was added successfully, false otherwise
     */
    boolean addStudent(Student student);

    /**
     * Retrieves all students from the database
     * @return List of all students
     */
    List<Student> getAllStudents();

    /**
     * Retrieves a student by their ID
     * @param id Student ID
     * @return Student object if found, null otherwise
     */
    Student getStudentById(int id);

    /**
     * Updates an existing student's information
     * @param student Student object with updated information
     * @return true if student was updated successfully, false otherwise
     */
    boolean updateStudent(Student student);

    /**
     * Deletes a student from the database
     * @param id ID of the student to be deleted
     * @return true if student was deleted successfully, false otherwise
     */
    boolean deleteStudent(int id);

    /**
     * Searches for students by keyword in name, email, or course
     * @param keyword Search keyword
     * @return List of students matching the search criteria
     */
    List<Student> searchStudents(String keyword);
}