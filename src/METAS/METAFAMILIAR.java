/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package METAS;

/**
 *
 * @author usuario
 */
public class METAFAMILIAR {
    private String nombre;                  // REQMS-003: Nombre de la meta
    private Double montoTotalRequerido;     // REQMS-003: Monto total (> 0)
    private String fechaEstimada;           // REQMS-003: Fecha de cumplimiento
    private String estado;                  // REQMS-003, REQMS-010: Activa, Concluida, Cancelada
    private String fechaCierre;             // REQMS-010: Fecha en que se concluye o cancela

    // ----------------------------------------------------------------------
    // 1. CONSTRUCTOR
    // ----------------------------------------------------------------------
    
    public METAFAMILIAR(String nombre, Double montoTotalRequerido, String fechaEstimada) {
        this.nombre = nombre;
        this.montoTotalRequerido = montoTotalRequerido;
        this.fechaEstimada = fechaEstimada;
        this.estado = "Activa"; // La meta inicia siempre activa (REQMS-010)
        this.fechaCierre = null; // No hay fecha de cierre al inicio
    }
    // ----------------------------------------------------------------------
    // 2. GETTERS Y SETTERS (Métodos de Acceso)
    // ----------------------------------------------------------------------

    // Métodos para Nombre
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    // Métodos para Monto Total Requerido (REQMS-003)
    public Double getMontoTotalRequerido() {
        return montoTotalRequerido;
    }
    public void setMontoTotalRequerido(Double montoTotalRequerido) {
        // Validación: El monto debe ser mayor a 0 (Criterio de Cumplimiento REQMS-003)
        if (montoTotalRequerido > 0) {
            this.montoTotalRequerido = montoTotalRequerido;
        } else {
            System.out.println("Error: El monto total de la meta debe ser mayor a cero.");
        }
    }

    // Métodos para Fecha Estimada
    public String getFechaEstimada() {
        return fechaEstimada;
    }
    public void setFechaEstimada(String fechaEstimada) {
        this.fechaEstimada = fechaEstimada;
    }

    // Métodos para Estado (Clave para REQMS-010)
    public String getEstado() {
        return estado;
    }
 // SETTER CLAVE para REQMS-010: Actualizar Estado de la Meta
    public void setEstado(String nuevoEstado, String fechaActual) { 
        String estadoLower = nuevoEstado.toLowerCase();//para que sea mayuscula o minuscila estado

        // Criterio de Cumplimiento REQMS-010: Solo metas activas pueden cambiar de estado
        if (this.estado.equals("Activa")) {
            if (estadoLower.equals("concluida") || estadoLower.equals("cancelada")) {
                this.estado = nuevoEstado;
                this.fechaCierre = fechaActual; // Registrar la fecha de cierre (REQMS-010)
                System.out.println("Estado de la meta '" + this.nombre + "' actualizado a " + nuevoEstado);
            } else {
                System.out.println("Error: El estado solo puede cambiarse a Concluida o Cancelada.");
            }
        } else {
            System.out.println("Error: La meta ya está " + this.estado + " y no puede modificarse.");
        }
    }
    
    // Métodos para Fecha de Cierre
    public String getFechaCierre() {
        return fechaCierre;
    }

    // ----------------------------------------------------------------------
    // 3. Método toString
    // ----------------------------------------------------------------------
    
    @Override
    public String toString() {
        return "Meta: " + nombre + 
               " | Monto Requerido: S/" + montoTotalRequerido + 
               " | Estado: " + estado + 
               " | Fecha Estimada: " + fechaEstimada;
    }
}
