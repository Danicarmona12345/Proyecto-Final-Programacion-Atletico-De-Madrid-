package BBDDModelo;

import java.sql.Date;

public class Jugador {
    private String dorsalJugador;   // VARCHAR(10) en BD
    private String nombre;
    private String apellido;
    private String posicion;
    private Date fechaVencimiento;  // columna: fecha_vencimiento

    // Constructor completo (para SELECT)
    public Jugador(String dorsalJugador, String nombre, String apellido,
                   String posicion, Date fechaVencimiento) {
        this.dorsalJugador = dorsalJugador;
        this.nombre = nombre;
        this.apellido = apellido;
        this.posicion = posicion;
        this.fechaVencimiento = fechaVencimiento;
    }

    // Constructor sin fecha (para listados resumidos)
    public Jugador(String dorsalJugador, String nombre, String apellido, String posicion) {
        this.dorsalJugador = dorsalJugador;
        this.nombre = nombre;
        this.apellido = apellido;
        this.posicion = posicion;
    }

    // Constructor solo dorsal y nombre (para referencias rápidas en JOINs)
    public Jugador(String dorsalJugador, String nombre) {
        this.dorsalJugador = dorsalJugador;
        this.nombre = nombre;
    }

    // Constructor sin dorsal (NO se usa aquí porque el dorsal lo introduce el usuario)
    // En este proyecto el dorsal es dato que el usuario proporciona al insertar
    public Jugador(String nombre, String apellido, String posicion, Date fechaVencimiento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.posicion = posicion;
        this.fechaVencimiento = fechaVencimiento;
    }

    // Getters
    public String getDorsalJugador() {
        return dorsalJugador;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getPosicion() {
        return posicion;
    }

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    // Setters
    public void setDorsalJugador(String dorsalJugador) {
        this.dorsalJugador = dorsalJugador;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    @Override
    public String toString() {
        return "Dorsal: " + dorsalJugador + ", Nombre: " + nombre + " " + apellido +
                ", Posicion: " + posicion + ", Contrato hasta: " + fechaVencimiento + "\n";
    }
}
