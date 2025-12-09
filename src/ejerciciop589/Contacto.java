package ejerciciop589;

import java.time.LocalDate;

/**
 *
 * @author Luis Daniel Yepez G
 */
public class Contacto {
    private String nombres;
    private String apellidos;
    private LocalDate fechaNacimiento;
    private String direccion;
    private String telefono;
    private String correo;

    public Contacto(String nombres, String apellidos, LocalDate fechaNacimiento, 
                    String direccion, String telefono, String correo) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
    }

    @Override
    public String toString() {
        return nombres + " " + apellidos + " | " + telefono + " | " + correo + " | " + direccion;
    }
    
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
}
