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
    public String getDelete(@RequestParam Long id){
        String studentdeleted = studentservice.deleteStudent(id);

        return studentdeleted;
    }
    @PutMapping("/studentupdate")
    public Student updateStudent(@RequestParam Long id,
                                @RequestBody Student studentbody){
        Student updatedstudent = studentservice.updateStudent(studentbody, id);
        return  updatedstudent;
    }

    @PatchMapping("/softdelete")
    public Student softDelete(@RequestParam Long id){
        Student softdeleted = studentservice.softDeleteStudent(id);
        return softdeleted;
    }

}
