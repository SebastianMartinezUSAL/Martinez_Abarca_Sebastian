package modelo;

public class Videoteca {
    private Pelicula[] peliculas;
    private int cantidad;
    private double velocidad;

    public Videoteca(int capacidad) {
        peliculas = new Pelicula[capacidad];
        cantidad = 0;
        velocidad = 1.0;
    }
    public boolean agregar(Pelicula p) {
        if (cantidad >= peliculas.length) return false;
        peliculas[cantidad] = p;
        cantidad++;
        return true;
    }

    public Pelicula[] getPeliculas() {
        return peliculas;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getCapacidad() {
        return peliculas.length;
    }

    public double getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(double velocidad) {
        if (velocidad > 0) {
            this.velocidad = velocidad;
        }
    }
}

