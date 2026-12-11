package mx.com.cuh.tendak.cliente;

import mx.com.cuh.tendak.delegado.BusinessDelegate;

/* El cliente conoce únicamente al delegado, no al servicio concreto. */
public class PanelControl {
    private final BusinessDelegate delegado;

    public PanelControl(BusinessDelegate delegado) {
        this.delegado = delegado;
    }

    public void mostrarDiagnostico(String identificador) {
        System.out.println(delegado.solicitarDiagnostico(identificador));
    }
}
