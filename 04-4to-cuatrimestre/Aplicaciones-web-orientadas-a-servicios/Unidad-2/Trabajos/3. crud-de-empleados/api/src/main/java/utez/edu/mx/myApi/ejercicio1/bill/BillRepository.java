package utez.edu.mx.myApi.ejercicio1.bill;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import utez.edu.mx.myApi.pet.Pet;

import java.util.List;

@Repository
public interface BillRepository extends JpaRepository<Bill, Long> {
    List<Bill> findAll();
    Bill findById(long id);
    Bill save(Bill bill);
    void deleteById(long id);
    @Query(value = "SELECT * FROM bill WHERE id_employee = :id;", nativeQuery = true)
    Bill findByEmployeeId(@Param("id") long id);
}
