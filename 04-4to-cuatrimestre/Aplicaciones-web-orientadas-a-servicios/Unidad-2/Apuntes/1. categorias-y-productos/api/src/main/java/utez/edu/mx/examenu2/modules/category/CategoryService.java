package utez.edu.mx.examenu2.modules.category;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utez.edu.mx.examenu2.utils.CustomResponseEntity;

import java.sql.SQLException;
import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private CustomResponseEntity customResponseEntity;

    @Transactional(readOnly = true)
    public ResponseEntity<?> findAll(){
        List<Category> list = categoryRepository.findAll();
        String message = list.isEmpty() ? "Aun no hay registros" : "Operacion exitosa";

        return customResponseEntity.getOK(message, "OK", 200, list);
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> findById(long id){
        Category found = categoryRepository.findById(id);

        if(found == null){
            return customResponseEntity.get400();
        } else {
            return customResponseEntity.getOK(
                    "Operacion exitosa",
                    "OK",
                    200,
                    found);
        }
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> save(Category category){
        try{
            categoryRepository.save(category);
            return  customResponseEntity.getOK(
                    "Operacion exitosamessage",
                    "OK",
                    200,
                    null);
        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            return customResponseEntity.get400();
        }
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> update(Category category){
        Category found = categoryRepository.findById(category.getId());
        if(found == null){
            return customResponseEntity.get400();
        } else {
            try{
                categoryRepository.save(category);
                return  customResponseEntity.getOK(
                        "Operacion exitosamessage",
                        "CREATED",
                        201,
                        null);
            } catch (Exception e){
                e.printStackTrace();
                System.out.println(e.getMessage());
                return customResponseEntity.get400();
            }
        }
    }
}
