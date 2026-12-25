package utez.edu.mx.integradora4D_EDPAW.modules.supermarket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utez.edu.mx.integradora4D_EDPAW.modules.box.BoxService;
import utez.edu.mx.integradora4D_EDPAW.modules.client.Client;
import utez.edu.mx.integradora4D_EDPAW.modules.client.ClientRepository;
import utez.edu.mx.integradora4D_EDPAW.modules.client.ClientService;
import utez.edu.mx.integradora4D_EDPAW.modules.client.DTO.ClientDTO;
import utez.edu.mx.integradora4D_EDPAW.modules.product.ProductService;
import utez.edu.mx.integradora4D_EDPAW.modules.product_cart.ProductCart;
import utez.edu.mx.integradora4D_EDPAW.modules.product_cart.ProductCartRepository;
import utez.edu.mx.integradora4D_EDPAW.modules.supermarket.DTO.SupermarketDTO;
import utez.edu.mx.integradora4D_EDPAW.utils.CustomResponseEntity;

import java.sql.SQLException;
import java.util.List;

@Service
public class SupermarketService {

    @Autowired
    private CustomResponseEntity customResponseEntity;

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductCartRepository productCartRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private BoxService boxService;

    @Autowired
    private ClientService clientService;



    public SupermarketDTO transformListProductsClientToSupermarketDTO(Client client) {
        double fullCurrency = 0;

        // Se obtiene la lista de productos que el cliente va a comprar
        List<ProductCart> productCarts = productCartRepository.findProductsInCartWithDetails(client.getId());

        // Se calcula el precio total a pagar
        for (ProductCart productCart : productCarts) {
            fullCurrency += productCart.getProduct().getPrice() * productCart.getAmount();
        }

        // Se transforma el cliente a DTO
        ClientDTO clientDTO = clientService.transformClientToClientDTO(client);

        return new SupermarketDTO(fullCurrency, clientDTO, productService.transformProductCartToDTOforSupermarket(productCarts));
    }


    // - POST /supermercado/comprar/{clienteId}: Procesa la compra de un cliente.
    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<?> buy(long idClient){
        Client client = clientRepository.findById(idClient);
        Client clientAttended = boxService.getClientAttended();

        // Se verifica que el cliente exista en la base de datos
        if(client == null){
            return customResponseEntity.get400Response("El cliente especificado no existe");
        }

        // Se verifica que el cliente atendido declarado en el servicio de Box no sea null,
        // que significa que no se esta atendiendo a nadie
        if(clientAttended != null){

            // Se verifica que el cliente asignado en la clase de Box para atender, coincida con el id
            // especificado en la url de supermarket
            if(clientAttended.getId() == idClient){
                // Se crea la respuesta del usuario
                SupermarketDTO supermarketDTO = transformListProductsClientToSupermarketDTO(client);

                productCartRepository.emptyCart(clientAttended.getId()); // Se vacian los productos del carrito del cliente

                boxService.setClientAttended(null); // Se quita el cliente que se esta atendiendo

                return customResponseEntity.getOkResponse("El cliente ha comprado exitosamente", supermarketDTO);
            }
            else {
                return customResponseEntity.get400Response("El cliente " + clientAttended.getName() + " es el que esta siendo atendido, " + client.getName() + " no puede comprar");
            }
        }
        else {
            return customResponseEntity.get400Response("Ningún cliente está siendo atendido");
        }

    }
}
