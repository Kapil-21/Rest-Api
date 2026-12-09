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

    public String deleteStudent(Long id){
        Boolean isexist = studentrepository.existsById(id);

        if (isexist) {
            studentrepository.deleteById(id);

        }
        return "the "+ id +" is deleted";
    }

    public Student updateStudent(Student student, Long id){
        Optional<Student> isexisted = studentrepository.findById(id);
        if(isexisted.isEmpty()){
            return null;
        }
        Student savedetails = isexisted.get();
        savedetails.setId(student.getId());
        savedetails.setName(student.getName());
        savedetails.setRoll_name(student.getRoll_name());
        savedetails.setAddress(student.getAddress());
        savedetails.setEmail(student.getEmail());
        savedetails.setAge(student.getAge());

        return studentrepository.save(savedetails);
    }
}
