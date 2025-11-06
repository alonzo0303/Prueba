/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package APORTES;

/**
 *
 * @author usuario
 */
public class NODOAPORTEREAL {
   // Atributos privados
    private AporteReal dato; // Guarda el objeto de negocio (una transacción)
    private NODOAPORTEREAL siguiente; // Puntero al siguiente Nodo

    // Constructor
    public NODOAPORTEREAL(AporteReal aporte) {
        this.dato = aporte;
        this.siguiente = null; 
    }

    // Getters y Setters
    public AporteReal getDato() {
        return dato;
    }

    public NODOAPORTEREAL getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NODOAPORTEREAL siguiente) {
        this.siguiente = siguiente;
    }
}
