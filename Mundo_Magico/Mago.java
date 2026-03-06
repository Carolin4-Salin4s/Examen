public class Mago extends Personaje{
    protected String tipoMagia;
    protected int mana;

    public Mago(String nombre, int edad, String raza, String nivel, String tipoMagia, int mana){
        super(nombre,edad,raza,nivel);

        this.tipoMagia=tipoMagia;
        this.mana=mana;
    }

    public void lanzarHechizo(){
        System.out.println("El mago "+this.nombre+ " lanza un hechizo de "+this.tipoMagia);
        this.mana=this.mana-10;
    }
    public void mostrarMana(){
        System.out.println("Mana actual: "+this.mana-10);
    }
    public void recargarMana(){
        System.out.println("Mana aumentado: "+this.mana+20);
    }

}