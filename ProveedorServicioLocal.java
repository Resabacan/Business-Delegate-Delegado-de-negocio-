package mx.com.cuh.tendak.servicio;

import mx.com.cuh.tendak.excepcion.ServicioNoDisponibleException;

/* Proveedor local de prueba: puede simular disponibilidad o caída del servicio. */
public class ProveedorServicioLocal implements ProveedorServicio {
    private final boolean disponible;
    private final boolean provocarFallo;

    public ProveedorServicioLocal(boolean disponible, boolean provocarFallo) {
        this.disponible = disponible;
        this.provocarFallo = provocarFallo;
    }

    @Override
    public ServicioDiagnostico obtenerServicio()
            throws ServicioNoDisponibleException {
        if (!disponible) {
            throw new ServicioNoDisponibleException(
                    "El servicio de diagnóstico no está disponible.");
        }
        return new ServicioDiagnosticoRemotoSimulado(provocarFallo);
    }
}
