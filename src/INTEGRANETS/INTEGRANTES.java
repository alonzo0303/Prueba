/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package INTEGRANETS;

/**
 *
 * @author usuario
 */
public class INTEGRANTES {
    private String dni;
    private String nombreCompleto;
    private String fechaNacimiento;
    private String Rol;
    private double montoCompromiso;
    private String Estado;
    
    public INTEGRANTES(String dni, String nombreCompleto, String fechaNacimiento, String Rol, double montoCompromiso, String Estado){ //constructor
        this.dni=dni; //constructor da vida a las variables de arriba
        this.nombreCompleto=nombreCompleto;
        this.fechaNacimiento=fechaNacimiento;
        this.Rol=Rol;
        this.montoCompromiso=montoCompromiso;
        this.Estado=Estado;
    }
    //usar getters y setters para poder consultar la variable o modificar
    public String getDni(){
    return dni; // No se recomienda un setDni() porque el DNI debe ser único y no debería cambiar.
  }
    public String getNombreCompleto(){
    return nombreCompleto;
}
    public void setNombreCompleto(String nombreCompleto) { //se usa set para pdoer cambiar el nombre, no es uso unico
        this.nombreCompleto = nombreCompleto;
    }
    public String getRol() {
        return Rol;
    }
    public void setRol(String Rol) {
        this.Rol = Rol;
    }
    public String getfechaNacimiento(){
        return fechaNacimiento;
    }
    public void setfechaNacimiento(String fechaNacimiento){
        this.fechaNacimiento=fechaNacimiento;
    }
   public Double getMontoCompromiso() {
    // Este método permite a otras clases leer el valor del compromiso.
    return montoCompromiso;
}
    public void setMontoCompromiso(Double montoCompromiso) {
        // La validación de monto > 0 se haría en la clase SAF
        // antes de llamar a este setter, pero el método de guardado va aquí.
        this.montoCompromiso = montoCompromiso;
    }
    // Métodos para el Estado (Activo/Inactivo)
    public String getEstado() {
        return Estado;
    }
    public void setEstado(String Estado) {
        this.Estado = Estado;
    }
    @Override
    public String toString() { //usando para cambiar ese metodo madre de object(public class integrantes)
        return "DNI: " + dni + " | Nombre: " + nombreCompleto + 
               " | Rol: " + Rol + " | Compromiso: S/" + montoCompromiso + 
               " | Estado: " + Estado;
    }
}

