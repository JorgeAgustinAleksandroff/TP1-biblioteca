package unlar.edu.ar.bibliotecatp1.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import unlar.edu.ar.bibliotecatp1.exception.EstudianteNoEncontradoException;
import unlar.edu.ar.bibliotecatp1.exception.LibroNoDisponibleException;
import unlar.edu.ar.bibliotecatp1.exception.LimitePrestamosExcedidoException;
import unlar.edu.ar.bibliotecatp1.model.Estudiante;
import unlar.edu.ar.bibliotecatp1.model.Libro;
import unlar.edu.ar.bibliotecatp1.model.Prestamo;

public class BibiliotecaService {

    private HashMap<String, Estudiante> estudiantes;
    private ArrayList<Libro> libros;
    private HashSet<Prestamo> prestamos;

    public BibiliotecaService() {
        this.estudiantes = new HashMap<>();
        this.libros = new ArrayList<>();
        this.prestamos = new HashSet<>();
    }

    public void agregarEstudiante(Estudiante e) {
        estudiantes.put(e.getLegajo(), e);
    }


    public void agregarLibro(Libro l){

        libros.add(l);

    }

    public Estudiante buscarEstudiante(String legajo) throws EstudianteNoEncontradoException {

        Estudiante e = estudiantes.get(legajo);        

        if(e == null){

            throw new EstudianteNoEncontradoException();

        }

        return e;

    }


    public Libro buscarLibro(String isbn) throws LibroNoDisponibleException{

        for (Libro l : libros){
            if(l.getISBN().equals(isbn)){

                return l;

            }

        }

        throw new LibroNoDisponibleException();

    }

    public Libro verificarDisponible(Libro l) throws LibroNoDisponibleException{

        if (!l.isDisponible()){

            throw new LibroNoDisponibleException();

        }

        return l;

    }

    public double calcularMulta(int dias, double valor) {

    if (dias <= 0) return 0;

    if (dias > 30) dias = 30;

    return (valor * 0.01) + calcularMulta(dias - 1, valor);
}

    public void devolverLibro(String legajo, String isbn) {

    for (Prestamo p : prestamos) {
        if (p.getEstudiante().getLegajo().equals(legajo) &&
            p.getLibro().getISBN().equals(isbn)) {

            p.setFechaDevolucion(java.time.LocalDate.now());

            p.getLibro().setDisponible(true);

            long dias = java.time.temporal.ChronoUnit.DAYS.between(
                p.getFechaPrestamo(),
                p.getFechaDevolucion()
            );

            double multa = calcularMulta((int)dias, 1000);

            System.out.println("Multa: " + multa);

            return;
        }
    }
}

    public void buscarPorTitulo(String texto) {

    for (Libro l : libros) {
        if (l.getTitulo().toLowerCase().contains(texto.toLowerCase())) {
            System.out.println(l);
        }
    }
}

    public void listarPrestamos(String legajo) {

    for (Prestamo p : prestamos) {
        if (p.getEstudiante().getLegajo().equals(legajo)) {
            System.out.println(p);
        }
    }
}

    public void agregarPrestamo(String legajo, String isbn) throws EstudianteNoEncontradoException, LibroNoDisponibleException, LimitePrestamosExcedidoException{
         
    Estudiante e = buscarEstudiante(legajo);
    Libro l = buscarLibro(isbn);
    verificarDisponible(l);

    int contador = 0;

    for (Prestamo p : prestamos) {
        if (p.getEstudiante().getLegajo().equals(legajo)) {
            contador++;
        }
    }

    if (contador >= 3) {
        throw new LimitePrestamosExcedidoException();
    }

    
    Prestamo nuevo = new Prestamo(java.time.LocalDate.now(), null, e, l);

    prestamos.add(nuevo);

    
    l.setDisponible(false);
    }

    }
