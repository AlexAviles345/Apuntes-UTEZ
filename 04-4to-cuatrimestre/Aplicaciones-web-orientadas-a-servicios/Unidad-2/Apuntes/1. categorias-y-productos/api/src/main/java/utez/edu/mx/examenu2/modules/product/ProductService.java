package utez.edu.mx.examenu2.modules.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utez.edu.mx.examenu2.utils.CustomResponseEntity;

import java.sql.SQLException;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CustomResponseEntity customResponseEntity;

    @Transactional(readOnly = true)
    public ResponseEntity<?> findAll(){
        List<Product> list = productRepository.findAll();
        String message = list.isEmpty() ? "Aun no hay registros" : "Operacion exitosa";

        return customResponseEntity.getOK(message, "OK", 200, list);
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> findById(long id){
        Product found = productRepository.findById(id);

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
    public ResponseEntity<?> save(Product product){
        try{
            product.setStatus(true);
            product.setStock(
                    product.getStock() == 0 ? 0 : product.getStock());
            productRepository.save(product);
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

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> update(Product product){
        Product found = productRepository.findById(product.getId());
        if(found == null){
            return customResponseEntity.get400();
        } else {
            product.setStatus(found.isStatus());
            product.setStock(found.getStock() == 0 ? found.getStock() : product.getStock());
            try{
                productRepository.save(product);
                return  customResponseEntity.getOK(
                        "Operacion exitosa",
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

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> changeStatus(long id){
        Product found = productRepository.findById(id);
        if(found == null){
           return customResponseEntity.get404(); 
        }
        else {
            try {
                productRepository.changeStatus(id);
                return  customResponseEntity.getOK(
                        "Operacion exitosa",
                        "OK",
                        200,
                        null);
            } catch (Exception e){
                e.printStackTrace();
                System.out.println(e.getMessage());
                return customResponseEntity.get400();
            }
        }
    }
}
