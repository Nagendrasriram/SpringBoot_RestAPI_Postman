package StudentLearn.com.example.StudentLearn.service;

import StudentLearn.com.example.StudentLearn.model.Student;
import StudentLearn.com.example.StudentLearn.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public Student saveStudent(Student student)
    {
        return studentRepository.save(student);
    }
    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get student by ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // Update student
//    public Student updateStudent(Long id, Student student) {
//        return studentRepository.findById(id).map(existing -> {
//            existing.setName(updated.getName());
//            existing.setEmail(updated.getEmail());
//            existing.setCourse(updated.getCourse());
//            return studentRepository.save(existing);
//        });
//    }
    public Optional<Student> updateStudent(Long id, Student studentDetails) {
        return studentRepository.findById(id).map(existingStudent -> {
            // update fields
            existingStudent.setName(studentDetails.getName());
            existingStudent.setEmail(studentDetails.getEmail());
            existingStudent.setCourse(studentDetails.getCourse());

            // save updated student
            Student updated = studentRepository.save(existingStudent);
            return updated; // now updated is defined
        });
    }
    // Delete student
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
