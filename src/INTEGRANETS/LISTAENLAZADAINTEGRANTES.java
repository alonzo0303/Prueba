/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package INTEGRANETS;

/**
 *
 * @author usuario
 */
public class LISTAENLAZADAINTEGRANTES { //manejar la coleccion completa de integrantes
  private NODOINTEGRANTES cabeza; // clase administradora

    public LISTAENLAZADAINTEGRANTES() {
        this.cabeza = null; // La lista inicia vacía
    }

    // Método Clave: Añadir un nuevo integrante (REQMS-001)
    public void registrarIntegrantes(INTEGRANTES nuevoIntegrante) {
        // 1. Creamos un nuevo nodo con el objeto que nos pasaron
        NODOINTEGRANTES nuevoNodo = new NODOINTEGRANTES (nuevoIntegrante);
        
        // 2. Si la lista está vacía, el nuevo nodo es la cabeza
        if (cabeza == null) { 
            cabeza = nuevoNodo;
            return;
        }
        
        // 3. Si no está vacía, recorremos hasta el final
        NODOINTEGRANTES actual = cabeza;
        while (actual.getSiguiente() != null) {//actual.getSiguiente() != null (¿El puntero siguiente es diferente de nulo?)
                                  //Respuesta: Esta condición es true (verdadera) mientras haya más nodos adelante. Es false (falsa) solamente cuando actual está en el último nodo.
            actual = actual.getSiguiente();//MAS FACIL, SI HAY MAS INTEGRANTES SIGUE, SI NO SE QUEDA AHI O ES NULL
        }
        
        // 4. Enlazamos el nuevo nodo al final
        actual.setSiguiente(nuevoNodo);
    }
    
    // Método Clave: Mostrar todos los integrantes (REQMS-007)
    public void mostrarIntegrantes() {
        if (cabeza == null) {
            System.out.println("No hay integrantes registrados en la familia.");
            return;
        }
        
        NODOINTEGRANTES actual = cabeza;
        System.out.println("--- LISTA DE INTEGRANTES ---");
        
        // Recorremos la lista hasta que el puntero sea null (el final)
        while (actual != null) {
            // Usamos el toString() de INTEGRANTES.java para imprimir los datos
            System.out.println(actual.getDato().toString()); 
            actual = actual.getSiguiente(); // Avanzamos al siguiente nodo
        }
    }
    
    // Función de búsqueda para usar en REQMS-002 y REQMS-004
    public INTEGRANTES buscarPorDNI(String dniBuscado) {
       NODOINTEGRANTES actual = cabeza;
        
        while (actual != null) {
            if (actual.getDato().getDni().equals(dniBuscado)) {
                return actual.getDato(); // ¡Encontrado!
            }
            actual = actual.getSiguiente();
        }
        return null; // No encontrado
    }
}