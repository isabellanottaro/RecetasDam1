package modelo;

public class RecetaEntrante extends Receta{

    public RecetaEntrante(String nombre, int tiempoMinutos) {
        super(nombre, tiempoMinutos);
    }

    @Override
    public void preparar(){
        System.out.println("Preparando Receta de Entrante: " + getNombre());
    }
}
