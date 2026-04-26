package unlar.edu.ar.bibliotecatp1.exception;

public class LibroNoDisponibleException extends Exception {
    
    public LibroNoDisponibleException() {
        super("El libro no está disponible para préstamo");
    }

}
