package unlar.edu.ar.bibliotecatp1.ui;

import unlar.edu.ar.bibliotecatp1.model.Estudiante;
import unlar.edu.ar.bibliotecatp1.model.Libro;
import unlar.edu.ar.bibliotecatp1.service.BibiliotecaService;

import unlar.edu.ar.bibliotecatp1.exception.EstudianteNoEncontradoException;
import unlar.edu.ar.bibliotecatp1.exception.LibroNoDisponibleException;
import unlar.edu.ar.bibliotecatp1.exception.LimitePrestamosExcedidoException;

public class Main {

    public static void main(String[] args) {

        BibiliotecaService service = new BibiliotecaService();

        // --- ESTUDIANTES ---
        Estudiante e1 = new Estudiante("90102", "Jorge Aleksandroff", "LIC", "ajaleksan@unlar.edu.ar");
        Estudiante e2 = new Estudiante("90103", "María González", "ING", "mgonzalez@unlar.edu.ar");
        Estudiante e3 = new Estudiante("90104", "Carlos Rodríguez", "LIC", "crodriguez@unlar.edu.ar");

        service.agregarEstudiante(e1);
        service.agregarEstudiante(e2);
        service.agregarEstudiante(e3);

        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);

        // --- LIBROS ---
        Libro l1 = new Libro("978-3-16-148410-0", "Introduccion a la Programacion", "Agustin", 2024, true);
        Libro l2 = new Libro("978-3-16-148411-7", "Estructuras de Datos", "Dario", 2019, true);
        Libro l3 = new Libro("978-3-16-148412-4", "Base de Datos", "Pablo", 2021, true);
        Libro l4 = new Libro("978-3-16-148413-1", "Redes de Computadoras", "Lautaro", 2023, true);
        Libro l5 = new Libro("978-3-16-148414-8", "Sistemas Operativos", "Faustino", 2021, true);

        service.agregarLibro(l1);
        service.agregarLibro(l2);
        service.agregarLibro(l3);
        service.agregarLibro(l4);
        service.agregarLibro(l5);

        // --- PRÉSTAMOS ---
        System.out.println("\n--- PRÉSTAMOS ---");

        try {
            service.agregarPrestamo("90102", "978-3-16-148410-0");
            service.agregarPrestamo("90102", "978-3-16-148411-7");
            service.agregarPrestamo("90102", "978-3-16-148412-4");

            
            service.agregarPrestamo("90102", "978-3-16-148413-1");

        } catch (LimitePrestamosExcedidoException e) {
            System.out.println("Error: Límite de préstamos excedido");
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }

        
        try {
            service.agregarPrestamo("99999", "978-3-16-148410-0");
        } catch (EstudianteNoEncontradoException e) {
            System.out.println("Error: Estudiante no encontrado");
        } catch (Exception e) {
            System.out.println("Error inesperado");
        }

    
        try {
            service.agregarPrestamo("90103", "978-3-16-148410-0"); // ya prestado
        } catch (LibroNoDisponibleException e) {
            System.out.println("Error: Libro no disponible");
        } catch (Exception e) {
            System.out.println("Error inesperado");
        }

        
        System.out.println("\n--- DEVOLUCIÓN ---");

        service.devolverLibro("90102", "978-3-16-148410-0");

      
        System.out.println("\n--- BUSCAR LIBROS ---");
        service.buscarPorTitulo("programacion");

       
        System.out.println("\n--- PRÉSTAMOS DEL ESTUDIANTE ---");
        service.listarPrestamos("90102");
    }
}