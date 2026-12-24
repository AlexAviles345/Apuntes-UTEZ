public class Compiling{ //Nombre de la clase
	public static void main(String[] args){ //Metodo main
		if(args.length>0){
			System.out.println("Tiene datos de entrada");
			System.out.println("Hello world " + args[0]);
			for(String datos: args){ //Imprime arreglo de strings
				System.out.println("Nombre: " + datos);
			}
		}
		else{
			System.out.println("No tiene datos");
		}
	}
}