import com.coti.tools.Esdia;
import modelo.*;

public class App {

    public static void main(String[] args) {
        Videoteca videoteca = null;

        while (true) {
            mostrarMenu();
            int opcion = Esdia.readInt("Seleccione una opcion (1-5): ");

            if (opcion == 1) {
                int capacidad = Esdia.readInt("Capacidad de la videoteca (minimo 1): ");
                if (capacidad < 1) {
                    System.out.println("Capacidad no valida. Debe ser mayor o igual a 1.");
                } else {
                    videoteca = new Videoteca(capacidad);
                    System.out.println("Videoteca creada con capacidad " + capacidad + ".");
                }
            }

            else if (opcion == 2) {
                if (videoteca == null) {
                    System.out.println("Primero cree la videoteca");
                } else {
                    double velocidad = Esdia.readDouble("Velocidad de reproduccion (>0): ");
                    if (velocidad <= 0) {
                        System.out.println("Velocidad no valida, debe ser mayor a 0");
                    } else {
                        videoteca.setVelocidad(velocidad);
                        System.out.println("Velocidad configurada a " + videoteca.getVelocidad() + "x.");
                    }
                }
            }

            else if (opcion == 3) {
                if (videoteca == null) {
                    System.out.println("Primero cree la videoteca");
                    continue;
                }

                if (videoteca.getCantidad() >= videoteca.getCapacidad()) {
                    System.out.println("La videoteca esta llena no se pueden agregar mas peliculas");
                    continue;
                }

                Pelicula pelicula = crearPelicula();
                boolean ok = videoteca.agregar(pelicula);
                if (ok) {
                    System.out.println("Pelicula agregada correctamente a la videoteca");
                }
            }

            else if (opcion == 4) {
                if (videoteca == null) {
                    System.out.println("Primero cree la videoteca");
                } else {
                    mostrarTabla(videoteca);
                }
            }

            else if (opcion == 5) {
                System.out.println("Saliendo... (se borrara toda la informacion).");
                break;
            }

            else {
                System.out.println("Opcion no valida.");
            }

            System.out.println();
        }
    }

    private static void mostrarMenu() {
        System.out.println("|----------------------------------------------|");
        System.out.println("|               MI VIDEOTECA                   |");
        System.out.println("|----------------------------------------------|");
        System.out.println("| 1) Crear nueva videoteca                     |");
        System.out.println("| 2) Configurar velocidad de reproduccion      |");
        System.out.println("| 3) Anadir una pelicula                       |");
        System.out.println("| 4) Mostrar informacion actual                |");
        System.out.println("| 5) Salir                                     |");
        System.out.println("|----------------------------------------------|");
    }

    private static Pelicula crearPelicula() {
        System.out.println("\nDatos del director:");
        String nombre = Esdia.readString_ne("Nombre: ");
        String apellidos = Esdia.readString_ne("Apellidos: ");
        boolean oscar = Esdia.siOno("¿Ha ganado un Oscar? (S/N): ");
        Director director = new Director(nombre, apellidos, oscar);

        System.out.println("\nDatos de la pelicula:");
        String titulo = Esdia.readString_ne("Titulo: ");
        int anio = Esdia.readInt("Año de estreno: ");
        while (anio < 1888 || anio > 2100) {
            System.out.println("Año no valido. Debe estar entre 1888 y 2100.");
            anio = Esdia.readInt("Anio de estreno: ");
        }

        int duracion = Esdia.readInt("Duracion en minutos: ");
        while (duracion < 1) {
            System.out.println("Duracion no valida. Debe ser mayor o igual a 1.");
            duracion = Esdia.readInt("Duracion en minutos: ");
        }

        double valoracion = Esdia.readDouble("Valoracion (0.0 - 10.0): ");
        while (valoracion < 0.0 || valoracion > 10.0) {
            System.out.println("Valoracion no valida. Debe estar entre 0.0 y 10.0.");
            valoracion = Esdia.readDouble("Valoracion (0.0 - 10.0): ");
        }

        return new Pelicula(director, titulo, anio, duracion, valoracion);
    }

    private static void mostrarTabla(Videoteca v) {
        System.out.println("\n|------------------------------------------------------------------------------------------------------------------------------|");
        System.out.println("| PELICULAS EN LA VIDEOTECA                                                                                                    |");
        System.out.println("|------------------------------------------------------------------------------------------------------------------------------|");
        System.out.printf("| %-18s | %-11s | %-18s | %-12s | %-14s | %-22s | %-10s |%n",
                "Titulo", "Anio", "Director", "Oscar", "Duracion (min)", "Tiempo visionado (min)", "Valoracion");
        System.out.println("|------------------------------------------------------------------------------------------------------------------------------|");

        double totalTiempo = 0.0;
        double sumaValoraciones = 0.0;

        for (int i = 0; i < v.getCantidad(); i++) {
            Pelicula p = v.getPeliculas()[i];
            double tiempoVisionado = p.getDuracion() / v.getVelocidad();
            totalTiempo += tiempoVisionado;
            sumaValoraciones += p.getValoracion();

            System.out.printf("| %-18s | %-11d | %-18s | %-12s | %14d | %22.2f | %10.2f |%n",
                    recortar(p.getTitulo(), 18),
                    p.getAnioEstreno(),
                    recortar(p.getDirector().getNombreCompleto(), 18),
                    p.getDirector().tieneOscarGanado() ? "Si" : "No",
                    p.getDuracion(),
                    tiempoVisionado,
                    p.getValoracion());
        }

        if (v.getCantidad() == 0) {
            System.out.println("|                                            (No hay peliculas cargadas)                                                        |");
        }

        System.out.println("|------------------------------------------------------------------------------------------------------------------------------|");
        System.out.printf("| Tiempo total de visionado: %50.2f min |%24s|%n", totalTiempo, "");
        double promedio = (v.getCantidad() == 0) ? 0.0 : (sumaValoraciones / v.getCantidad());
        System.out.printf("| Valoracion promedio de la videoteca: %47.2f |%24s|%n", promedio, "");
        System.out.println("|------------------------------------------------------------------------------------------------------------------------------|");
    }

    private static String recortar(String texto, int max) {
        if (texto == null) return "";
        return texto.length() <= max ? texto : texto.substring(0, max - 1) + "...";
    }
}
