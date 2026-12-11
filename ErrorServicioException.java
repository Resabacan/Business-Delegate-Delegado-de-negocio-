package mx.com.cuh.tendak.excepcion;

public class ErrorServicioException extends Exception {
    public ErrorServicioException(String mensaje) {
        super(mensaje);
    }
}
