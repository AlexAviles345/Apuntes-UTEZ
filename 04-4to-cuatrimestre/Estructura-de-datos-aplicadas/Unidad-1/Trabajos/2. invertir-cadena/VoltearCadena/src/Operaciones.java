public class Operaciones{

    public String invertir(String str){
        if(str.isEmpty()){
            return "";
        }
        else{
            // Manda a llamar a la misma funcion con la cadena cortada y se le agrega el primer indice
            str = invertir(str.substring(1)) + str.charAt(0);
            return str;
        }
    }

    public String invertirItera(String str){
        String palabraInvertida = "";
        // Se recorre desde el final de la palabra
        for(int i = str.length()-1; i >= 0; i--){
            palabraInvertida += str.charAt(i); // Se acumula la ultima letra en otra variable
            str = str.substring(0,str.length()-1); // Se recorta la cadena 
        }

        return palabraInvertida;
    }

}