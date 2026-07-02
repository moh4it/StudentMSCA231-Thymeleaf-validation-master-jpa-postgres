package shuuriye.studentmsca231.Service;

import org.springframework.stereotype.Service;
import shuuriye.studentmsca231.Model.Address;
import shuuriye.studentmsca231.Model.Student;
import shuuriye.studentmsca231.Repositories.StudentRepository;
import shuuriye.studentmsca231.dto.StudentResponse;
import shuuriye.studentmsca231.dto.StudentRequest;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private AtomicLong idGenerator = new AtomicLong(000);

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    //operations
    public StudentResponse getStudentById(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return StudentResponse.from(student);
    }

    // Get all students
    public Collection<StudentResponse> getAllStudents() {

        Collection<Student> students = studentRepository.findAll();

        return StudentResponse.from(students);
    }

    public StudentResponse  createStudent(StudentRequest student) {
      //dto -> entity


        Address newAddress = new Address();
        newAddress.setStreet(student.getAddress().getStreet());
        newAddress.setCity(student.getAddress().getCity());

         Long newId = idGenerator.incrementAndGet();
        Student newStudent = new Student();
        newStudent.setId(newId);
        newStudent.setAddress(newAddress);
        newStudent.setName(student.getName());
        newStudent.setEmail(student.getEmail());
        newStudent.setPasscode(newId + "just");
        newStudent.setCourses(student.getCourses());

        Student createdStudent = studentRepository.save(newStudent);

        return StudentResponse.from(createdStudent);
    }

    public void deleteStudent(Long id) {

        studentRepository.deleteById(id);
    }

    public StudentResponse updateStudent( StudentRequest request){
        Student std = studentRepository.findById(request.getId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Address newAddress = new Address();
        newAddress.setStreet(request.getAddress().getStreet());
        newAddress.setCity(request.getAddress().getCity());




        std.setAddress(newAddress);
        std.setName(request.getName());
        std.setEmail(request.getEmail());

        std.setCourses(request.getCourses());

        Student updatedStudent = studentRepository.save(std);

        return StudentResponse.from(updatedStudent);
    }
}
