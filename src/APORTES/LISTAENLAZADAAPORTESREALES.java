/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package APORTES;

/**
 *
 * @author usuario
 */
public class LISTAENLAZADAAPORTESREALES {
 // El puntero que apunta al inicio de la lista
    private NODOAPORTEREAL cabeza; 

    // Constructor que inicializa la lista vacía
    public LISTAENLAZADAAPORTESREALES() {
        this.cabeza = null;
    }

    // ----------------------------------------------------------------------
    // MÉTODOS DE GESTIÓN BÁSICA
    // ----------------------------------------------------------------------

    // Método Clave: Añadir un nuevo aporte (REQMS-005)
    public void registrarAporte(AporteReal nuevoAporte) {
        // Se crea un nuevo nodo para el aporte
        NODOAPORTEREAL nuevoNodo = new NODOAPORTEREAL (nuevoAporte);
        
        if (cabeza == null) {
            cabeza = nuevoNodo;
            return;
        }
        
        // Recorre la lista hasta el último nodo
        NODOAPORTEREAL actual = cabeza;
        while (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
        }
        // Enlaza el nuevo nodo al final
        actual.setSiguiente(nuevoNodo);
    }
    
    // ----------------------------------------------------------------------
    // MÉTODOS DE REPORTE Y CÁLCULO
    // ----------------------------------------------------------------------

    // Método Clave: Calcular Saldo Total (REQMS-006)
    // Recorre y suma todos los aportes para un periodo
    public double calcularSaldoTotal(String mesAnio) {
        double saldo = 0.0;
        NODOAPORTEREAL actual = cabeza;
        
        while (actual != null) {
            // CORREGIDO: Se usa getfecha() y getmonto() en minúsculas
            if (actual.getDato().getfecha().contains(mesAnio)) { 
                saldo += actual.getDato().getmonto();
            }
            actual = actual.getSiguiente();
        }
        return saldo;
    }
    
    // Función de ayuda para REQMS-004 (Reporte de Cumplimiento)
    // Suma los aportes de UN solo integrante en un periodo específico.
    public double sumarAportesPorIntegranteYPeriodo(String dni, String mesAnio) {
        double totalAportado = 0.0;
        NODOAPORTEREAL actual = cabeza;

        while (actual != null) {
            
            // CORREGIDO: Se usa getIntegranteDNI() (mayúscula) y getfecha()/getmonto() (minúscula)
            if (actual.getDato().getIntegranteDNI().equals(dni) && 
                actual.getDato().getfecha().contains(mesAnio)) {
                
                totalAportado += actual.getDato().getmonto();
            }
            actual = actual.getSiguiente();
        }
        return totalAportado;
    }
    
    // Puedes añadir aquí la función public void mostrarAportes() si la necesitas
}
