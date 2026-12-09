package employeemanagement.system.service;

import employeemanagement.system.entity.Student;
import employeemanagement.system.repository.StudentRepogitory;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {

    private StudentRepogitory studentrepository;

    public StudentService(StudentRepogitory studentrepository){
        this.studentrepository = studentrepository;
    }


    public Student createStudent(Student student){
        Student studentsave = studentrepository.save(student);
        return studentsave;
    }

    public Student getStudent(Long id){

        Optional<Student> studentresp = studentrepository.findById(id);
        if(studentresp.isPresent()){
            return studentresp.get();
        }
        return null;
    }

    public Student deleteStudent(Long id){
        Boolean isexist = studentrepository.existsById(id);
        if (isexist) {


        }
    }
}
