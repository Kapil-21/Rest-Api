package employeemanagement.system.repository;

import employeemanagement.system.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepogitory extends JpaRepository<Student, Long> {
}
