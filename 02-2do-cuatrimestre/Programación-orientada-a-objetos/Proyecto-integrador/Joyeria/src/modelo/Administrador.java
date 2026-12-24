/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 *
 */
public class Administrador extends Usuario {

    public Administrador(){
    }
    
    // Crear solamente un usuario sin datos personales
    public Administrador( int idCuenta, String usuarioCuenta, boolean estado,  String correoElectronico, String contraseña) {
        super(idCuenta, usuarioCuenta, estado, correoElectronico, contraseña);
        super.tipoUsuario = "Administrador";
        super.cantidadDescuento = 20;
    }
    
    // METODO ABSTRACTO
    // Calcula el total de descuento siendo administrador
    @Override
    public void calcularDescuento(){
        
        double desc = 10; // 10% de descuento por cada 10 mil pesos gastados, hasta 50 mil pesos
        double calculoDesc = dineroGastado;
        cantidadDescuento = 20; // 20% de descuento inicial por ser administrador
                
        for( int i = 0; i < 5; i ++){
            if(calculoDesc - 10000 >= 0){
                cantidadDescuento += desc;
                calculoDesc -= 10000;
            }
            else{
                break;
            }
        }
        
    }

    // METODO ABSTRACTO
    // Construye el mensajito de los descuentos que se le aplican al administrador
    @Override
    public String mensajeDescuentosDisponibles(){
        String msj = "20% de descuento por ser administrador\n";        

        if(cantidadDescuento > 20){
            msj += (int)(cantidadDescuento - 20) + "% de descuento en articulos";
        }
        
        return msj;
    }
    
    // Modifica un articulo
    public Articulo modificarArticulo( Articulo articulo, String nombre, double precio, int cantidad, String descripcion ){
        
        articulo.setNombreArticulo(nombre);
        articulo.setPrecio(precio);
        articulo.setUnidadesDisponibles(cantidad);
        articulo.setDescripcion(descripcion);
        
        return articulo;
    }
    
    // Modifica la cuenta del cliente, para que pase a estar activa o inactiva
    public Cliente modificarEstadoCliente( Cliente cliente, boolean estado ){
        
        cliente.setEstado(estado);
        
        return cliente;
    }
    
    // Busca en el arreglo de administradores, la posicion correspondiente al nombre de usuario y el correo electronico
    public static int buscarDatosCuenta( Administrador[] admin, String nombreUsuario, String correoElectronico ){
        int posicion = -1;
        
        for( int i = 0; i < admin.length; i++){
            if(admin[i].getUsuarioCuenta().equalsIgnoreCase(nombreUsuario) || admin[i].getCorreoElectronico().equalsIgnoreCase(correoElectronico)){
                posicion = i;
                break;
            }
        }
              
        return posicion;
    }
    
}
