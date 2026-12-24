/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 *
 */
public class Cliente extends Usuario {

    // Crear cliente con todos sus datos personales
    public Cliente(int idCuenta, String nombre, String apellidoPaterno, String apellidoMaterno, String fechaNacimiento, String direccion, String usuarioCuenta, boolean estado, String correoElectronico, String contraseña) {
        super(idCuenta, nombre, apellidoPaterno, apellidoMaterno, fechaNacimiento, direccion, usuarioCuenta, estado, correoElectronico, contraseña);
        super.tipoUsuario = "Cliente";
    }
    
    
    // Crear solamente un usuario sin datos personales
    public Cliente( int idCuenta, String usuarioCuenta, boolean estado,  String correoElectronico, String contraseña ) {
        super(idCuenta, usuarioCuenta, estado, correoElectronico, contraseña);
        super.tipoUsuario = "Cliente";
    }
    
    // METODO ABSTRACTO
    // Calcula el total de descuento siendo cliente
    @Override
    public void calcularDescuento(){
        
        double desc = 10; // 10% de descuento por cada 10 mil pesos gastados, hasta 40 mil pesos
        double calculoDesc = dineroGastado;
        
        for( int i = 0; i < 4; i ++){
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
    // Construye el mensajito de los descuentos que se le aplican al cliente
    @Override
    public String mensajeDescuentosDisponibles( ){       
        String msj = cantidadDescuento + "% de descuento en articulos";
        return msj;
    }
    
    // Busca en el arreglo de clientes, la posicion correspondiente al nombre de usuario y el correo electronico
    public static int buscarDatosCuenta( Cliente[] clientes, String nombreUsuario, String correoElectronico ){
        int posicion = -1;
        
        for( int i = 0; i < clientes.length; i++){
            if(clientes[i].getUsuarioCuenta().equalsIgnoreCase(nombreUsuario) || clientes[i].getCorreoElectronico().equalsIgnoreCase(correoElectronico)){
                posicion = i;
                break;
            }
        }
              
        return posicion;
    }
    
    // Se encarga de agregarle un nuevo cliente al arreglo de clientes que le llegue
    public static Cliente[] agregarNuevoCliente( Cliente[] clientes, Cliente cliente ){
        Cliente[] arreglo2;
        Cliente[] arregloFinal;
        
        if(clientes == null){
            clientes = new Cliente[1];
            clientes[0] = cliente;
            arregloFinal = clientes;
        }
        else{
            arreglo2 = new Cliente[clientes.length+1];
            for(int i = 0; i < clientes.length; i++){
                arreglo2[i] = clientes[i];
            }
            arreglo2[arreglo2.length-1] = cliente;
            arregloFinal = arreglo2;
        }
        return arregloFinal;
    }
    
}
