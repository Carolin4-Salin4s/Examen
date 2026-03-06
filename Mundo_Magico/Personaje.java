public class Personaje{

    private String nombre;
    private int edad;
    private String raza;
    private String nivel;
    static int totalPersonajes=0;

    public void Personaje(String nombre, int edad, String raza, String nivel){
        this.nombre=nombre;
        this.edad=edad;
        this.raza=raza;
        this.nivel=nivel;
        this.totalPersonajes=totalPersonajes;

    }
    public void mostrarInfo(){
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Edad: "+this.edad);
        System.out.println("Raza: "+this.raza);
        System.out.println("Nivel: "+this.nivel);
    }

    public void saludar(){
        System.out.println("El personaje "+this.nombre+" saluda al reino");

    }

    public void subirNivel(){
        totalPersonajes=totalPersonajes+1;
        
    }

    public void entrenar(){
        totalPersonajes=totalPersonajes+2;
    }


}