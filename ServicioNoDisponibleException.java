package mx.com.cuh.tendak.excepcion;

public class ServicioNoDisponibleException extends Exception {
    public ServicioNoDisponibleException(String mensaje) {
        super(mensaje);
    }
}
