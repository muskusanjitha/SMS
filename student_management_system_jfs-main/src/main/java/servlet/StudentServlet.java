package servlet;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Student;
import service.IStudentService;
import service.StudentServiceImpl;

/**
 * Servlet Controller for Student Management
 * Handles HTTP requests and delegates to Service layer
 */
@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private IStudentService studentService;

    @Override
    public void init() {
        // Programming to interface - dependency injection
        studentService = new StudentServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "new":
                showNewForm(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                deleteStudent(request, response);
                break;
            case "search":
                searchStudents(request, response);
                break;
            default:
                listStudents(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("insert".equals(action)) {
            insertStudent(request, response);
        } else if ("update".equals(action)) {
            updateStudent(request, response);
        }
    }

    /**
     * Lists all students
     */
    private void listStudents(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Student> students = studentService.getAllStudents();
        request.setAttribute("students", students);
        request.getRequestDispatcher("student-list.jsp").forward(request, response);
    }

    /**
     * Shows form for adding new student
     */
    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("student-form.jsp").forward(request, response);
    }

    /**
     * Shows form for editing existing student
     */
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Student student = studentService.findStudentById(id);
        request.setAttribute("student", student);
        request.getRequestDispatcher("student-form.jsp").forward(request, response);
    }

    /**
     * Inserts new student into database
     */
    private void insertStudent(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String phone = request.getParameter("phone");
            String course = request.getParameter("course");
            Date enrollmentDate = Date.valueOf(request.getParameter("enrollmentDate"));

            Student student = new Student(name, email, phone, course, enrollmentDate);
            boolean success = studentService.registerStudent(student);

            if (success) {
                request.getSession().setAttribute("message", "Student added successfully!");
            } else {
                request.getSession().setAttribute("error", "Failed to add student! Please check the input.");
            }
        } catch (Exception e) {
            request.getSession().setAttribute("error", "Error: " + e.getMessage());
        }

        response.sendRedirect("StudentServlet");
    }

    /**
     * Updates existing student information
     */
    private void updateStudent(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String phone = request.getParameter("phone");
            String course = request.getParameter("course");
            Date enrollmentDate = Date.valueOf(request.getParameter("enrollmentDate"));

            Student student = new Student(id, name, email, phone, course, enrollmentDate);
            boolean success = studentService.updateStudentInfo(student);

            if (success) {
                request.getSession().setAttribute("message", "Student updated successfully!");
            } else {
                request.getSession().setAttribute("error", "Failed to update student!");
            }
        } catch (Exception e) {
            request.getSession().setAttribute("error", "Error: " + e.getMessage());
        }

        response.sendRedirect("StudentServlet");
    }

    /**
     * Deletes student from database
     */
    private void deleteStudent(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            boolean success = studentService.removeStudent(id);

            if (success) {
                request.getSession().setAttribute("message", "Student deleted successfully!");
            } else {
                request.getSession().setAttribute("error", "Failed to delete student!");
            }
        } catch (Exception e) {
            request.getSession().setAttribute("error", "Error: " + e.getMessage());
        }

        response.sendRedirect("StudentServlet");
    }

    /**
     * Searches students by keyword
     */
    private void searchStudents(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        List<Student> students = studentService.searchStudents(keyword);
        request.setAttribute("students", students);
        request.setAttribute("keyword", keyword);
        request.getRequestDispatcher("student-list.jsp").forward(request, response);
    }
}