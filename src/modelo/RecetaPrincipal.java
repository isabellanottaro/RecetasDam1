package modelo;

public class RecetaPrincipal extends Receta{

    public RecetaPrincipal(String nombre, int tiempoMinutos) {
        super(nombre, tiempoMinutos);
    }
    @Override
    public void preparar(){
        System.out.println("Preparando receta de plato principal: " + getNombre());
    }
}
