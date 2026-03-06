import java.util.Scanner;
public class Main{
    public static void main(String[] args){

        System.out.println("------------MENU-------------");
        System.out.println("1._Crear Mago");
        System.out.println("2._Crear Guerrero");
        System.out.println("3._Mostar total de personajes");
        PedirDatos pd = new PedirDatos();
        int opcion = pd.pedirEntero("ingresa un numero");

        switch(opcion){
            case 1: Personaje personaje1 = new Personaje();
            String personaje1=pd.pedirCadna("Nombr3");

            personaje1.mostrarInfo();
            

            
                break;
            case 2:
                break;
            case 3:
                break;
        }
        


    }
}