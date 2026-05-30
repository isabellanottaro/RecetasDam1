package modelo;

public abstract class RecetaPostre extends Receta{

    /// Construtor heredado
    public RecetaPostre(String nombre, int tiempoMinutos) {
        super(nombre, tiempoMinutos);
    }

    @Override
    public void preparar(){
        System.out.println("Preparando receta del postre: " + getNombre());
    }
}
