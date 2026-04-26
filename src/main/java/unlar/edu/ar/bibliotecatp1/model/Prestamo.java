package unlar.edu.ar.bibliotecatp1.model;

import java.time.LocalDate;

public class Prestamo {

    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private Estudiante estudiante;
    private Libro libro;

    // Constructor
    public Prestamo(LocalDate fechaPrestamo, LocalDate fechaDevolucion, Estudiante estudiante, Libro libro) {
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
        this.estudiante = estudiante;
        this.libro = libro;
    }

    // Getters and Setters
    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }


    @Override
    public String toString() {
    return "Prestamo [Libro=" + libro.getTitulo() +
           ", Estudiante=" + estudiante.getNombre() +
           ", Fecha=" + fechaPrestamo +
           ", Devolucion=" + fechaDevolucion + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Prestamo prestamo = (Prestamo) obj;

        if (!estudiante.equals(prestamo.estudiante)) return false;
        return libro.equals(prestamo.libro);
    }

    
    @Override
    public int hashCode() {
        return libro.getISBN().hashCode() + estudiante.getLegajo().hashCode();
    }
}


