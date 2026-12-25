package utez.edu.mx.integradora4D_EDPAW.modules.product_cart;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utez.edu.mx.integradora4D_EDPAW.modules.client.Client;
import utez.edu.mx.integradora4D_EDPAW.modules.client.ClientRepository;
import utez.edu.mx.integradora4D_EDPAW.modules.client.ClientService;
import utez.edu.mx.integradora4D_EDPAW.modules.product.DTO.ProductSupermarketDTO;
import utez.edu.mx.integradora4D_EDPAW.modules.product.ProductService;
import utez.edu.mx.integradora4D_EDPAW.modules.product_cart.DTO.ProductsCartWithClientDTO;
import utez.edu.mx.integradora4D_EDPAW.utils.CustomResponseEntity;
import utez.edu.mx.integradora4D_EDPAW.utils.Stack;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductCartService {
    @Autowired
    private ProductCartRepository productCartRepository;

    @Autowired
    private CustomResponseEntity customResponseEntity;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private ProductService productService;

    @Autowired
    private ClientService clientService;



    // Este mapa guarda el historial de eliminaciones de un carrito
    // La clave es el id del cliente y el valor es la lista de acciones
    Map<Long, Stack<ProductCart>> historyActionsCart = new HashMap<>();



    // Se transforma el cliente y la lista de productos del carrito a DTO
    public ProductsCartWithClientDTO transformProductsCartsToDTO(Client client, List<ProductCart> productsCart){

        return new ProductsCartWithClientDTO(
                clientService.transformClientToClientDTO(client),
                productService.transformProductCartToDTOforSupermarket(productsCart)
        );
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> findAll(){
        List<ProductCart> list = productCartRepository.findAll();
        String message = list.isEmpty() ? "Aun no hay registros" : "Operacion exitosa";

        return customResponseEntity.getOkResponse(message, list);
    }

    @Transactional(readOnly = true)
    public ResponseEntity<?> findById(long id){
        ProductCart found = productCartRepository.findById(id);

        if(found == null){
            return customResponseEntity.get404Response("Recurso no encontrado");
        } else {
            return customResponseEntity.getOkResponse("Operacion exitosa", found);
        }
    }

    // - POST /carrito/agregar: Agrega un producto al carrito de un cliente.
    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> save(ProductCart productCart){
        try{
            productCartRepository.save(productCart);
            return  customResponseEntity.getOkResponse("Operacion exitosa", null);

        } catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
            return customResponseEntity.get400Response("Error al realizar la operacion");
        }
    }

    // - GET /carrito/{clienteId}: Lista los productos en el carrito de un cliente.
    @Transactional(readOnly = true)
    public ResponseEntity<?> listProductsInCart(long idClient){
        List<ProductCart> productsCart = productCartRepository.findProductsInCartWithDetails(idClient);
        Client client = clientRepository.findById(idClient);

        // Se verifica que el cliente exista en la base de datos
        if(client == null){
            return customResponseEntity.get400Response("El cliente especificado no existe");
        }

        // Si la lista no está vacia, se transforma a DTO el carrito
        if(!productsCart.isEmpty()){
            // Se transforma el el cliente y su carrito a un formato mas legible
            ProductsCartWithClientDTO productsCartWithClientDTO = transformProductsCartsToDTO(client, productsCart);
            return customResponseEntity.getOkResponse("Operacion exitosa", productsCartWithClientDTO);
        }
        else{
            return customResponseEntity.getOkResponse("El cliente no tiene articulos actualmente", null);
        }
    }

    // POST /carrito/eliminar: Elimina un producto del carrito.
    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> deleteProductOfCart(ProductCart productCart) {
        ProductCart removed = productCartRepository.findProductCartClient(
                productCart.getClient().getId(), productCart.getProduct().getId());

        if (removed != null) {

            // Se guarda la eliminacion en el historial
            if(historyActionsCart.get(removed.getClient().getId()) == null){
                // Si no existe previamente un historial, lo crea para el usuario
                historyActionsCart.put(removed.getClient().getId(),
                        new Stack<ProductCart>(1));
                historyActionsCart.get(removed.getClient().getId()).push(removed);
            }
            else{

                // Si ya existia un historial, se hace mas grande su capacidad y se agrega el objeto
                Stack<ProductCart> eliminadosRepuesto = historyActionsCart.get(removed.getClient().getId()); // Se obtiene la pila de eliminaciones actual
                Stack<ProductCart> eliminadosNew = new Stack<>(eliminadosRepuesto.capacidad + 1); // Se crea una nueva pila mas chiquita
                Stack<ProductCart> pila2 = new Stack<>(eliminadosRepuesto.capacidad); // Pila con las eliminaciones al reves

                // Vacian los elementos en pila2 y quedan de manera inversa
                while ( !eliminadosRepuesto.isEmpty() ){
                    pila2.push(eliminadosRepuesto.pop());
                }

                // Se vacian los elementos en la nueva pila mas grande
                while ( !pila2.isEmpty() ){
                    eliminadosNew.push(pila2.pop());
                }

                // Se le agrega el nuevo registro eliminado a la nueva stack
                eliminadosNew.push(removed);

                historyActionsCart.put(removed.getClient().getId(),
                        eliminadosNew); // Se pone el nuevo stack con una accion mas
            }

            System.out.println("Capacidad de la pila de eliminar = " + historyActionsCart.get(removed.getClient().getId()).capacidad);

            // Despues de guardar el objeto en el historial, se hace su eliminacion
            try {
                productCartRepository.deleteById(removed.getId());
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

    // - POST /carrito/deshacer: Deshace la última eliminación de un producto.
    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> backDeleteProductOfCart(ProductCart productCart) {

        // Se verifica que el cliente exista en la base de datos
        if(productCart.getClient() == null || clientRepository.findById(productCart.getClient().getId())==null){
            return customResponseEntity.get400Response("El cliente especificado no existe");
        }

        // Si hay un historial previo, realiza la actualizacion de nuevo
        if (historyActionsCart.get(productCart.getClient().getId()) != null) {
            // Despues de guardar el objeto en el historial, se hace su eliminacion

            // Se saca el registro que va a ser restaurado
            ProductCart ultimaEliminacion = historyActionsCart.get(productCart.getClient().getId()).pop();

            // Si cuando se le quite 1, la capacidad es igual a 0
            if(historyActionsCart.get(productCart.getClient().getId()).capacidad - 1 == 0){

                // Se le pone una stack nula, indicando que no hay acciones para regresar
                historyActionsCart.remove(productCart.getClient().getId());

                System.out.println("Capacidad de la pila de eliminar = 0 / null" );
            }
            else{

                // Si ya existia un historial, se hace mas grande su capacidad y se agrega el objeto
                Stack<ProductCart> eliminadosRepuesto = historyActionsCart.get(productCart.getClient().getId()); // Se obtiene la pila de eliminaciones actual
                Stack<ProductCart> eliminadosNew = new Stack<>(eliminadosRepuesto.capacidad - 1); // Se crea una nueva pila mas chiquita
                Stack<ProductCart> pila2 = new Stack<>(eliminadosRepuesto.capacidad); // Pila con las eliminaciones al reves

                // Vacian los elementos en pila2 y quedan de manera inversa
                while ( !eliminadosRepuesto.isEmpty() ){
                    pila2.push(eliminadosRepuesto.pop());
                }

                // Se vacian los elementos en la nueva pila mas pequeña
                while ( !eliminadosNew.isFull() ){
                    eliminadosNew.push(pila2.pop());
                }

                historyActionsCart.put(productCart.getClient().getId(),
                        eliminadosNew); // Se pone el nuevo stack con una accion menos

                System.out.println("Capacidad de la pila de eliminar = " + historyActionsCart.get(productCart.getClient().getId()).capacidad);
            }

            try {
                ultimaEliminacion.setId(0); // Se le pone un id 0 para que se haga un nuevo registro

                productCartRepository.save(ultimaEliminacion);
                return customResponseEntity.getOkResponse("Producto reestablecido correctamente", null);

            } catch (Exception e) {
                e.printStackTrace();
                System.out.println(e.getMessage());
                return customResponseEntity.get400Response("Error al rehabilitar el producto");
            }
        } else {
            return customResponseEntity.get400Response("No existe historial de eliminaciones previas");
        }
    }

}
