/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package INTEGRANETS;

/**
 *
 * @author usuario
 */
public class NODOINTEGRANTES {
  // Atributos privados (Encapsulamiento)
    private INTEGRANTES dato; // Guarda el objeto de negocio (un Integrante)
    private NODOINTEGRANTES siguiente; // Puntero al siguiente Nodo

    // Constructor
    public NODOINTEGRANTES(INTEGRANTES integrante) {
        this.dato = integrante;
        this.siguiente = null; // Inicialmente, no apunta a nadie
    }

    // Getters y Setters para que la Lista Enlazada pueda manipularlo
    public INTEGRANTES getDato() {
        return dato;
    }

    public NODOINTEGRANTES getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NODOINTEGRANTES siguiente) {
        this.siguiente = siguiente;
    }
}
