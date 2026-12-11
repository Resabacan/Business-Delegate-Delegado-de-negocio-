package mx.com.cuh.tendak.servicio;

import mx.com.cuh.tendak.negocio.Diagnostico;
import mx.com.cuh.tendak.excepcion.ErrorServicioException;

/* Simula un servicio remoto sin usar red ni credenciales externas. */
public class ServicioDiagnosticoRemotoSimulado implements ServicioDiagnostico {
    private final boolean provocarFallo;

    public ServicioDiagnosticoRemotoSimulado(boolean provocarFallo) {
        this.provocarFallo = provocarFallo;
    }

    @Override
    public Diagnostico consultarDiagnostico(String identificador)
            throws ErrorServicioException {
        if (provocarFallo) {
            throw new ErrorServicioException(
                    "El servicio de diagnóstico presentó un error interno.");
        }
        if (identificador == null || identificador.trim().isEmpty()) {
            throw new ErrorServicioException("El identificador está vacío.");
        }
        return new Diagnostico(identificador, "Operativo", 7.4, 32);
    }
}
