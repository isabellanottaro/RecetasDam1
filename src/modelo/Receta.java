package modelo;

import java.util.Objects;

public abstract class Receta {
    /// Atributos
    private String nombre;
    private int tiempoMinutos;

    /// Construtor
    public Receta(String nombre, int tiempoMinutos) {
        this.nombre = nombre;
        this.tiempoMinutos = tiempoMinutos;
    }

    /// Geters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getTiempoMinutos() {
        return tiempoMinutos;
    }

    public void setTiempoMinutos(int tiempoMinutos) {
        this.tiempoMinutos = tiempoMinutos;
    }
    /// Métod0 abstracto preparar
    public abstract void preparar();

    /// Métod0 toString
    public String toString(){
        return "Receta: " + nombre + " / Tiempo: " + tiempoMinutos + " minutos.";
    }

    ///  Equals y HashCode
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Receta receta = (Receta) o;
        return Objects.equals(nombre, receta.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}

