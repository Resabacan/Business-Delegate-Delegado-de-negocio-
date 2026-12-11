package mx.com.cuh.tendak.app;

import mx.com.cuh.tendak.cliente.PanelControl;
import mx.com.cuh.tendak.delegado.BusinessDelegate;
import mx.com.cuh.tendak.servicio.ProveedorServicioLocal;

public class Principal {
    public static void main(String[] args) {
        System.out.println("=== CASO 1: SERVICIO DISPONIBLE ===");
        PanelControl clienteCorrecto = new PanelControl(
                new BusinessDelegate(new ProveedorServicioLocal(true, false)));
        clienteCorrecto.mostrarDiagnostico("TENDAK-2WD-01");

        System.out.println("\n=== CASO 2: SERVICIO NO DISPONIBLE ===");
        PanelControl clienteSinServicio = new PanelControl(
                new BusinessDelegate(new ProveedorServicioLocal(false, false)));
        clienteSinServicio.mostrarDiagnostico("TENDAK-2WD-01");

        System.out.println("\n=== CASO 3: FALLA DEL SERVICIO ===");
        PanelControl clienteConFallo = new PanelControl(
                new BusinessDelegate(new ProveedorServicioLocal(true, true)));
        clienteConFallo.mostrarDiagnostico("TENDAK-2WD-01");
    }
}
