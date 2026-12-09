package employeemanagement.system.controller;

import employeemanagement.system.entity.Student;
import employeemanagement.system.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentservice;

    public StudentController(StudentService studentservice ){
        this.studentservice = studentservice;
    }

    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){

        Student studentresp = studentservice.createStudent(student);

        return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(studentresp);

}
    @GetMapping("/getstudent")
    public ResponseEntity<Student> getStudent(@RequestParam Long id ){
       Student studentresp = studentservice.getStudent(id);
       if(studentresp == null){
           return ResponseEntity.notFound().build();
       }
       return ResponseEntity.ok(studentresp);
    }

    @DeleteMapping("/deletestudent")
    public Student getDelete(@RequestParam Long id){
        Student studentdeleted = studentservice.deleteStudent(Long id);

        return studentdeleted;
    }



}
