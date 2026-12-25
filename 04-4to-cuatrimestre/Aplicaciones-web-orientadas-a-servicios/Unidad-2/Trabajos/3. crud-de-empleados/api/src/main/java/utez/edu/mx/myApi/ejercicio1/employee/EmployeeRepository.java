package utez.edu.mx.myApi.ejercicio1.employee;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import utez.edu.mx.myApi.ejercicio1.bill.Bill;

import java.util.List;

// T = objeto de negocio, ID como se va a identificar, la clase Long
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findAll();
    Employee findById(long id);
    Employee save(Employee e); //Guardar y actualizar
    @Modifying
    @Query(value = "DELETE FROM employee WHERE id = :id", nativeQuery = true) //: para especificar que es un paramatro, y el nombre del parametro
    void deleteById(@Param("id") long id);
}
