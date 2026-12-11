package mx.com.cuh.tendak.servicio;

import mx.com.cuh.tendak.excepcion.ServicioNoDisponibleException;

public interface ProveedorServicio {
    ServicioDiagnostico obtenerServicio()
            throws ServicioNoDisponibleException;
}
