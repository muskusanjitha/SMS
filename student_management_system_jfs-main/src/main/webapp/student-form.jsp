<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${student != null ? 'Edit Student' : 'Add New Student'}</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            padding: 20px;
            display: flex;
            align-items: center;
            justify-content: center;
        }
        
        .form-container {
            background: white;
            border-radius: 15px;
            box-shadow: 0 20px 60px rgba(0,0,0,0.3);
            max-width: 600px;
            width: 100%;
            overflow: hidden;
        }
        
        .form-header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 30px;
            text-align: center;
        }
        
        .form-header h1 {
            font-size: 2em;
            margin-bottom: 10px;
        }
        
        .form-body {
            padding: 40px;
        }
        
        .form-group {
            margin-bottom: 25px;
        }
        
        .form-group label {
            display: block;
            margin-bottom: 8px;
            font-weight: 600;
            color: #333;
            font-size: 14px;
        }
        
        .form-group input,
        .form-group select {
            width: 100%;
            padding: 12px 15px;
            border: 2px solid #ddd;
            border-radius: 8px;
            font-size: 14px;
            transition: all 0.3s;
        }
        
        .form-group input:focus,
        .form-group select:focus {
            outline: none;
            border-color: #667eea;
            box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
        }
        
        .form-actions {
            display: flex;
            gap: 15px;
            margin-top: 30px;
        }
        
        .btn {
            flex: 1;
            padding: 14px;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            font-size: 16px;
            font-weight: 600;
            text-decoration: none;
            text-align: center;
            transition: all 0.3s;
        }
        
        .btn-primary {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
        }
        
        .btn-primary:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
        }
        
        .btn-secondary {
            background: #6c757d;
            color: white;
        }
        
        .btn-secondary:hover {
            background: #5a6268;
            transform: translateY(-2px);
        }
        
        .required {
            color: #dc3545;
        }
        
        @media (max-width: 768px) {
            .form-container {
                margin: 10px;
            }
            
            .form-body {
                padding: 30px 20px;
            }
            
            .form-actions {
                flex-direction: column;
            }
        }
    </style>
</head>
<body>
    <div class="form-container">
        <div class="form-header">
            <h1>
                <c:choose>
                    <c:when test="${student != null}">
                        ✏️ Edit Student
                    </c:when>
                    <c:otherwise>
                        ➕ Add New Student
                    </c:otherwise>
                </c:choose>
            </h1>
            <p>Fill in the details below</p>
        </div>
        
        <div class="form-body">
            <form action="StudentServlet" method="post">
                <input type="hidden" name="action" 
                       value="${student != null ? 'update' : 'insert'}">
                
                <c:if test="${student != null}">
                    <input type="hidden" name="id" value="${student.id}">
                </c:if>
                
                <div class="form-group">
                    <label for="name">Full Name <span class="required">*</span></label>
                    <input type="text" id="name" name="name" 
                           value="${student != null ? student.name : ''}" 
                           required placeholder="Enter student name">
                </div>
                
                <div class="form-group">
                    <label for="email">Email Address <span class="required">*</span></label>
                    <input type="email" id="email" name="email" 
                           value="${student != null ? student.email : ''}" 
                           required placeholder="student@example.com">
                </div>
                
                <div class="form-group">
                    <label for="phone">Phone Number</label>
                    <input type="tel" id="phone" name="phone" 
                           value="${student != null ? student.phone : ''}" 
                           placeholder="Enter phone number">
                </div>
                
                <div class="form-group">
                    <label for="course">Course <span class="required">*</span></label>
                    <select id="course" name="course" required>
                        <option value="">Select a course</option>
                        <option value="Computer Science" 
                                ${student != null && student.course == 'Computer Science' ? 'selected' : ''}>
                            Computer Science
                        </option>
                        <option value="Information Technology" 
                                ${student != null && student.course == 'Information Technology' ? 'selected' : ''}>
                            Information Technology
                        </option>
                        <option value="Electronics" 
                                ${student != null && student.course == 'Electronics' ? 'selected' : ''}>
                            Electronics
                        </option>
                        <option value="Mechanical Engineering" 
                                ${student != null && student.course == 'Mechanical Engineering' ? 'selected' : ''}>
                            Mechanical Engineering
                        </option>
                        <option value="Civil Engineering" 
                                ${student != null && student.course == 'Civil Engineering' ? 'selected' : ''}>
                            Civil Engineering
                        </option>
                        <option value="Business Administration" 
                                ${student != null && student.course == 'Business Administration' ? 'selected' : ''}>
                            Business Administration
                        </option>
                    </select>
                </div>
                
                <div class="form-group">
                    <label for="enrollmentDate">Enrollment Date <span class="required">*</span></label>
                    <input type="date" id="enrollmentDate" name="enrollmentDate" 
                           value="${student != null ? student.enrollmentDate : ''}" 
                           required>
                </div>
                
                <div class="form-actions">
                    <button type="submit" class="btn btn-primary">
                        ${student != null ? 'Update Student' : 'Add Student'}
                    </button>
                    <a href="StudentServlet" class="btn btn-secondary">Cancel</a>
                </div>
            </form>
        </div>
    </div>
</body>
</html>