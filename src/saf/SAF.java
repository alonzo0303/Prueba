/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package saf;

import APORTES.LISTAENLAZADAAPORTESREALES;
import INTEGRANETS.INTEGRANTES;
import INTEGRANETS.LISTAENLAZADAINTEGRANTES;
import METAS.METAFAMILIAR;
import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author usuario
 */
public class SAF {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      // Inicialización de componentes usando la capitalización de tus clases
       // Inicialización de componentes
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        
        // Instancias de las Listas Enlazadas y la Meta
        LISTAENLAZADAINTEGRANTES listaIntegrantes = new LISTAENLAZADAINTEGRANTES();
        LISTAENLAZADAAPORTESREALES listaAportes = new LISTAENLAZADAAPORTESREALES();
        
        // La clase METAFAMILIAR requiere argumentos en su constructor (Opción 1 de Solución)
        METAFAMILIAR metaActual = new METAFAMILIAR("Ahorro Base", 0.0, "N/A"); 
        
        System.out.println("--- SISTEMA DE AHORRO FAMILIAR ---");
        
        // Bucle principal del menú
        while (opcion != 10) {
            
            // Mostrar Menú
            System.out.println("\nSeleccione una opción:");
            System.out.println("1. Registrar Integrante");
            System.out.println("2. Mostrar Integrantes");
            System.out.println("3. Definir Compromiso Mensual");
            System.out.println("4. Registrar Aporte Real");
            System.out.println("5. Ver Reporte de Compromiso (Individual)");
            System.out.println("6. Calcular Saldo Total del Mes (Familiar)");
            System.out.println("7. Definir/Actualizar Meta Familiar");
            System.out.println("8. Mostrar Meta Familiar Actual");
            System.out.println("9. Actualizar Estado de Meta");
            System.out.println("10. Salir");
            
            // SWITCH para manejar las opciones
            try {
                System.out.print("Seleccione una opcion: ");
                opcion = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea

                switch (opcion) {
                    case 1:
                        registrarIntegrante(scanner, listaIntegrantes);
                        break;
                    case 2:
                        listaIntegrantes.mostrarIntegrantes(); 
                        break;
                    case 3:
                        definirCompromiso(scanner, listaIntegrantes);
                        break;
                    case 4:
                        registrarAporteReal(scanner, listaIntegrantes, listaAportes);
                        break;
                    case 5:
                        verReporteCompromiso(scanner, listaIntegrantes, listaAportes);
                        break;
                    case 6:
                        calcularSaldoMensual(scanner, listaAportes);
                        break;
                    case 7:
                        definirMeta(scanner, metaActual);
                        break;
                    case 8:
                        mostrarMeta(listaAportes, metaActual);
                        break;
                    case 9:
                        actualizarEstadoMeta(scanner, metaActual);
                        break;
                    case 10:
                        System.out.println("Saliendo del Sistema de Ahorro Familiar.");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                        break;
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Error: Ingrese un número para seleccionar la opción.");
                scanner.nextLine();
                opcion = 0;
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
                scanner.nextLine();
                opcion = 0;
            }
        } // Fin del while
    } // Fin del main

    // ======================================================================
    // IMPLEMENTACIÓN DE MÉTODOS AUXILIARES
    // ======================================================================

    // REQMS-001 (Registrar Integrante)
    private static void registrarIntegrante(Scanner scanner, LISTAENLAZADAINTEGRANTES listaIntegrantes) {
        System.out.println("\n--- REGISTRAR NUEVO INTEGRANTE ---");
        
        System.out.print("DNI (8 dígitos): ");
        String dni = scanner.nextLine();
        
        if (dni.length() != 8) {
            System.out.println("Error: El DNI debe tener 8 dígitos.");
            return;
        }
        
        if (listaIntegrantes.buscarPorDNI(dni) != null) { 
             System.out.println("Error: Ya existe un integrante con ese DNI.");
             return;
        }
        
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();
        
        if (nombre.trim().isEmpty()) { 
             System.out.println("Error: El nombre completo es obligatorio.");
             return;
        }

        System.out.print("Fecha de nacimiento (ej. DD/MM/AAAA): ");
        String fechaNacimiento = scanner.nextLine();

        System.out.print("Rol en la familia (Padre, Madre, Hijo, Otro): ");
        String rol = scanner.nextLine();

        // Creamos el objeto INTEGRANTES con 4 argumentos, asumiendo que la clase asigna 0.0 y "Activo" por defecto.
        INTEGRANTES nuevoMiembro = new INTEGRANTES(dni, nombre, fechaNacimiento, rol, 0.0, "Activo");
        
        listaIntegrantes.registrarIntegrantes(nuevoMiembro);
        
        System.out.println("¡Integrante " + nombre + " registrado como ACTIVO!");
    }
    
    // REQMS-002 (Definir Compromiso)
    private static void definirCompromiso(Scanner scanner, LISTAENLAZADAINTEGRANTES listaIntegrantes) {
        System.out.println("\n--- DEFINIR COMPROMISO MENSUAL ---");
        System.out.print("DNI del Integrante: ");
        String dni = scanner.nextLine();

        INTEGRANTES integrante = listaIntegrantes.buscarPorDNI(dni);
        
        if (integrante == null) {
            System.out.println("Error: Integrante no encontrado.");
            return;
        }

        System.out.print("Monto de aporte mensual comprometido (mayor a 0): S/");
        double monto = scanner.nextDouble();
        scanner.nextLine();

        if (monto <= 0) {
            System.out.println("Error: El monto del compromiso debe ser mayor a cero.");
            return;
        }
        
        integrante.setMontoCompromiso(monto); // Actualiza el atributo en el objeto
        System.out.println("Compromiso de S/" + monto + " registrado para " + integrante.getNombreCompleto());
    }

    // REQMS-005 (Registrar Aporte Real) + REQMS-011 (Notificación automática)
   private static void registrarAporteReal(Scanner scanner, LISTAENLAZADAINTEGRANTES listaIntegrantes, LISTAENLAZADAAPORTESREALES listaAportes) {
    System.out.println("\n--- REGISTRAR APORTE REAL ---");
    System.out.print("DNI del Integrante que aporta: ");
    String dni = scanner.nextLine();

    INTEGRANTES integrante = listaIntegrantes.buscarPorDNI(dni);
    if (integrante == null) {
        System.out.println("Error: Integrante no encontrado. Debe estar registrado primero.");
        return;
    }
    
    // Obtenemos el objeto Double directamente de la clase INTEGRANTES
    Double montoComprometidoObj = integrante.getMontoCompromiso();
    
    // Si el compromiso no está definido o es cero, avisamos
    if (montoComprometidoObj == null || montoComprometidoObj <= 0) { // Línea 187 (Aprox.)
         System.out.println("Alerta: El integrante no tiene un compromiso de aporte definido (Opción 3).");
    }

    System.out.print("Monto aportado (mayor o igual a 0): S/");
    double monto = scanner.nextDouble();
    scanner.nextLine();

    if (monto < 0) {
        System.out.println("Error: El aporte no puede ser negativo.");
        return;
    }

    System.out.print("Fecha del aporte (ej. DD/MM/AAAA - CLAVE MES/AÑO): ");
    String fecha = scanner.nextLine();
    
    System.out.print("Observaciones: ");
    String obs = scanner.nextLine();

    // Creación y almacenamiento del aporte real (REQMS-005)
    APORTES.AporteReal nuevoAporte = new APORTES.AporteReal(monto, fecha, obs, dni); 
    listaAportes.registrarAporte(nuevoAporte);
    
    System.out.println("Aporte de S/" + monto + " registrado exitosamente.");

    // LÓGICA AUTOMÁTICA: REQMS-011 (Notificar Incumplimiento)
    // Se ejecuta SÓLO si el montoComprometidoObj NO ES NULL y es mayor a cero.
    if (montoComprometidoObj != null && montoComprometidoObj > 0) {
        
        // Conversión segura del objeto Double a primitivo double (autoboxing)
        double montoComprometido = montoComprometidoObj; 
        
        // Verificación de incumplimiento (Línea 215)
        if (monto < montoComprometido) { 
            double deficit = montoComprometido - monto; // Línea 216 (Calculamos el déficit)

            System.out.println("\n*** ALERTA (REQMS-011) ***");
            System.out.println("El aporte fue menor al compromiso mensual.");
            System.out.printf("Comprometido: S/%.2f | Aportado: S/%.2f | DÉFICIT: S/%.2f\n", 
                              montoComprometido, monto, deficit); 
            System.out.println("***************************");
        }
    }
}    
    // REQMS-004 (Reporte de Cumplimiento)
    private static void verReporteCompromiso(Scanner scanner, LISTAENLAZADAINTEGRANTES listaIntegrantes, LISTAENLAZADAAPORTESREALES listaAportes) {
        System.out.println("\n--- REPORTE DE CUMPLIMIENTO (REQMS-004) ---");
        System.out.print("DNI del Integrante a consultar: ");
        String dni = scanner.nextLine();
        System.out.print("Período (Mes/Año, ej. 11/2025): ");
        String periodo = scanner.nextLine();
        
        INTEGRANTES integrante = listaIntegrantes.buscarPorDNI(dni);
        
        if (integrante == null) {
            System.out.println("Error: Integrante no encontrado.");
            return;
        }
        
        double montoComprometido = integrante.getMontoCompromiso();
        // Llama a la función que recorre la lista de aportes para sumar el real
        double montoReal = listaAportes.sumarAportesPorIntegranteYPeriodo(dni, periodo);
        
        // Cálculo clave: Real - Comprometido (Criterio de Cumplimiento)
        double diferencia = montoReal - montoComprometido;
        String estado = (diferencia >= 0) ? "CUMPLIDO / EXCEDENTE" : "DÉFICIT / INCUMPLIMIENTO";
        
        System.out.println("\n*** RESULTADO DE CUMPLIMIENTO para " + integrante.getNombreCompleto() + " (" + periodo + ") ***");
        System.out.printf("Monto Comprometido: S/%.2f\n", montoComprometido);
        System.out.printf("Monto Real Aportado: S/%.2f\n", montoReal);
        System.out.printf("Diferencia (Real - Comprometido): S/%.2f (%s)\n", diferencia, estado);
        System.out.println("**************************************************");
    }

    // REQMS-006 (Calcular Saldo Mensual)
    private static void calcularSaldoMensual(Scanner scanner, LISTAENLAZADAAPORTESREALES listaAportes) {
        System.out.println("\n--- CALCULAR SALDO MENSUAL (FAMILIAR) ---");
        System.out.print("Ingrese el período a consultar (Mes/Año, ej. 11/2025): ");
        String periodo = scanner.nextLine();
        
        // Llama a la función que suma todos los aportes de todos los integrantes
        double saldo = listaAportes.calcularSaldoTotal(periodo);
        
        System.out.println("\n**************************************************");
        System.out.printf("SALDO ACUMULADO en %s: S/%.2f\n", periodo, saldo);
        System.out.println("**************************************************");
    }

    // REQMS-003 (Definir/Actualizar Meta)
    private static void definirMeta(Scanner scanner, METAFAMILIAR metaActual) {
        System.out.println("\n--- DEFINIR/ACTUALIZAR META (REQMS-003) ---");
        System.out.print("Nuevo Nombre de la meta: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Monto Total Requerido (mayor a 0): S/");
        double monto = scanner.nextDouble();
        scanner.nextLine();

        if (monto <= 0) {
            System.out.println("Error: El monto total de la meta debe ser mayor a cero.");
            return;
        }
        
        System.out.print("Fecha Estimada de Cumplimiento (ej. 12/2026): ");
        String fecha = scanner.nextLine();

        // Actualiza el objeto MetaFamiliar
        metaActual.setNombre(nombre);
        metaActual.setMontoTotalRequerido(monto); 
        metaActual.setFechaEstimada(fecha);
        
        System.out.println("Meta actualizada exitosamente. Estado: " + metaActual.getEstado());
    }

    // REQMS-009 (Emitir Resumen)
    private static void mostrarMeta(LISTAENLAZADAAPORTESREALES listaAportes, METAFAMILIAR metaActual) {
        System.out.println("\n--- RESUMEN FAMILIAR Y AVANCE DE META (REQMS-009) ---");
        
        if (metaActual.getMontoTotalRequerido() == 0) {
            System.out.println("La meta total no ha sido definida o es cero.");
            return;
        }
        
        // Suma el total acumulado de todos los aportes desde el inicio
        double montoAcumulado = listaAportes.calcularSaldoTotal(""); 
        double montoRequerido = metaActual.getMontoTotalRequerido();
        double porcentajeAvance = (montoAcumulado / montoRequerido) * 100;
        
        System.out.println(metaActual.toString()); // Usa el toString() de la meta
        System.out.printf("Monto Acumulado Total: S/%.2f\n", montoAcumulado);
        System.out.printf("Porcentaje de Avance: %.2f%%\n", porcentajeAvance);
        System.out.println("-------------------------------------------------------");
    }

    // REQMS-010 (Actualizar Estado de Meta)
    private static void actualizarEstadoMeta(Scanner scanner, METAFAMILIAR metaActual) {
        System.out.println("\n--- ACTUALIZAR ESTADO DE META (REQMS-010) ---");
        System.out.println("Estado actual: " + metaActual.getEstado());
        
        if (!metaActual.getEstado().equals("Activa")) {
            System.out.println("La meta ya está cerrada y no se puede modificar.");
            return;
        }

        System.out.print("Cambiar estado a (Concluida / Cancelada): ");
        String nuevoEstado = scanner.nextLine();
        
        // Obtener la fecha actual para registrar el cierre (Criterio de Cumplimiento)
        String fechaActual = LocalDate.now().toString(); 
        
        // Llama al método con validación integrada en METAFAMILIAR.java
        metaActual.setEstado(nuevoEstado, fechaActual);
        
        // NOTA: El REQMS-012 (Informe Final) se ejecutaría aquí si la meta es 'Concluida'.
    }
}