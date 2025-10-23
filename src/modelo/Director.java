package modelo;

public class Director {
    private String nombre;
    private String apellidos;
    private boolean oscarsGanados;

    public Director(String nombre, String apellidos, boolean oscarsGanados) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.oscarsGanados = oscarsGanados;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public boolean isOscarsGanados() {
        return oscarsGanados;
    }

    public void setOscarsGanados(boolean oscarsGanados) {
        this.oscarsGanados = oscarsGanados;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellidos;
    }

    public boolean tieneOscarGanado() {
        return oscarsGanados;
    }
}
