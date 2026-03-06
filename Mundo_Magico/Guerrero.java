public class Guerrero extends Personaje{
    protected String arma;
    protected int fuerza;

    public Guerrero(String nombre, int edad, String raza, String nivel, String arma, int fuerza){
        super(nombre, edad,raza,nivel);

        this.arma=arma;
        this.fuerza=fuerza;
    }

    public void atacar(){
        System.out.println("El guerrero "+this.nombre+" ataca con "+this.arma);

    }
    public void entrenarFuerza(){
        this.fuerza=this.fuerza+5;
    }
    public void mostrarFuerza(){
        System.out.println("Fuerza actual de: "+this.fuerza);
    }
}