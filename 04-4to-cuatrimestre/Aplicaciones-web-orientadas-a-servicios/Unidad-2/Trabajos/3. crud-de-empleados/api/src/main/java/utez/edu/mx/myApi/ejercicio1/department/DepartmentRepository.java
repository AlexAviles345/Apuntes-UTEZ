package utez.edu.mx.myApi.ejercicio1.department;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import utez.edu.mx.myApi.ejercicio1.bill.Bill;

import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {
    List<Department> findAll();
    Department findById(int id);
    Department save(Department department);
    void deleteById(int id);
}
