package StudentLearn.com.example.StudentLearn.controller;

import StudentLearn.com.example.StudentLearn.model.Student;
import StudentLearn.com.example.StudentLearn.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;


    /**
     * CREATE a student
     * HTTP: POST /students
     * Body: JSON → mapped to Student via @RequestBody
     * Returns: 201 Created + saved Student
     */
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student)
    {
        Student saved = studentService.saveStudent(student);
        // Build a Location header like /students/1
        return ResponseEntity.created(URI.create("/students/" + saved.getId())).body(saved);
    }
    /**
     * READ all students
     * HTTP: GET /students
     * Returns: 200 OK + List<Student> as JSON
     */
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    /**
     * READ one student by id
     * HTTP: GET /students/{id}
     * Returns: 200 OK if found, else 404 Not Found
     */
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id)
                .map(ResponseEntity::ok)                       // found → 200 + body
                .orElseGet(() -> ResponseEntity.notFound().build()); // not found → 404
    }

    /**
     * UPDATE a student by id
     * HTTP: PUT /students/{id}
     * Body: JSON with updated fields
     * Returns: 200 OK with updated Student, or 404 if not found
     */
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student) {
        return studentService.updateStudent(id, student)
                .map(updatedStudent -> ResponseEntity.ok(updatedStudent))  // specify body
                .orElseGet(() -> ResponseEntity.notFound().build());
        // no such id → 404
    }

    /**
     * DELETE a student by id
     * HTTP: DELETE /students/{id}
     * Returns: 204 No Content on success
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id); // deleteById() is safe even if id doesn't exist
        return ResponseEntity.noContent().build(); // 204
    }

}
