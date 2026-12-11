package mx.com.cuh.tendak.delegado;

import mx.com.cuh.tendak.negocio.Diagnostico;
import mx.com.cuh.tendak.servicio.ProveedorServicio;
import mx.com.cuh.tendak.servicio.ServicioDiagnostico;
import mx.com.cuh.tendak.excepcion.ServicioNoDisponibleException;
import mx.com.cuh.tendak.excepcion.ErrorServicioException;

/*
 * Oculta al cliente la localización, obtención y uso del servicio.
 * Expone una operación de negocio estable y traduce errores técnicos
 * a mensajes comprensibles para la aplicación cliente.
 */
public class BusinessDelegate {
    private final ProveedorServicio proveedor;

    public BusinessDelegate(ProveedorServicio proveedor) {
        this.proveedor = proveedor;
    }

    public String solicitarDiagnostico(String identificador) {
        try {
            ServicioDiagnostico servicio = proveedor.obtenerServicio();
            Diagnostico diagnostico =
                    servicio.consultarDiagnostico(identificador);
            return "Solicitud completada.\n" + diagnostico.toString();
        } catch (ServicioNoDisponibleException e) {
            return "No fue posible completar el diagnóstico: "
                    + e.getMessage();
        } catch (ErrorServicioException e) {
            return "No fue posible completar el diagnóstico: "
                    + e.getMessage();
        } catch (RuntimeException e) {
            return "No fue posible completar el diagnóstico: "
                    + "ocurrió un problema inesperado.";
        }
    }
}
