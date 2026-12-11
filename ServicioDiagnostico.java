package mx.com.cuh.tendak.servicio;

import mx.com.cuh.tendak.negocio.Diagnostico;
import mx.com.cuh.tendak.excepcion.ErrorServicioException;

public interface ServicioDiagnostico {
    Diagnostico consultarDiagnostico(String identificador)
            throws ErrorServicioException;
}
