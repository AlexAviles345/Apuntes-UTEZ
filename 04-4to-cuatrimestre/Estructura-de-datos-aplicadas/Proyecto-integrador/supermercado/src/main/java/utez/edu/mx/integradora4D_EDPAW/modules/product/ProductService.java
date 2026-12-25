package utez.edu.mx.integradora4D_EDPAW.modules.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utez.edu.mx.integradora4D_EDPAW.modules.product.DTO.ProductSupermarketDTO;
import utez.edu.mx.integradora4D_EDPAW.modules.product_cart.ProductCart;
import utez.edu.mx.integradora4D_EDPAW.utils.CustomResponseEntity;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CustomResponseEntity customResponseEntity;


    public List<ProductSupermarketDTO> transformProductCartToDTOforSupermarket(List<ProductCart> productCarts) {
        List<ProductSupermarketDTO> productsSupermarketDTO = new ArrayList<>();

        // Se va creando una lista que tiene todos los detalles de los productos
        for (ProductCart productCart : productCarts) {
            productsSupermarketDTO.add(new ProductSupermarketDTO(
                    productCart.getProduct().getId(), productCart.getProduct().getName(),
                    productCart.getProduct().getPrice(), productCart.getAmount()));
        }

        return productsSupermarketDTO;

    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> findAll(){
        List<Product> list = productRepository.findAll();
        String message = list.isEmpty() ? "Aun no hay registros" : "Operacion exitosa";

        return customResponseEntity.getOkResponse(message, list);
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> findById(long id){
        Product found = productRepository.findById(id);

        if(found == null){
            return customResponseEntity.get404Response("Recurso no encontrado");
        } else {
            return customResponseEntity.getOkResponse("Operacion exitosa", found);
        }
    }

    // - POST /producto/agregarProducto: Agrega un nuevo producto.
    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> save(Product product){
        try{
            productRepository.save(product);
            return  customResponseEntity.getOkResponse("Operacion exitosa", null);

        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            return customResponseEntity.get400Response("Error al realizar la operacion");
        }
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> deleteById(long id) {

        if (productRepository.findById(id) != null) {
            try {
                productRepository.deleteById(id);
                return customResponseEntity.getOkResponse("Registro eliminado correctamente", null);

            } catch (Exception e) {
                e.printStackTrace();
                System.out.println(e.getMessage());
                return customResponseEntity.get400Response("Error al eliminar el registro");
            }
        } else {
            return customResponseEntity.get404Response("Registro no encontrado");
        }
    }
}
