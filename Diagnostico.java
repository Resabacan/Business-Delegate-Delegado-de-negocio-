package mx.com.cuh.tendak.negocio;

public class Diagnostico {
    private final String identificador;
    private final String estado;
    private final double voltajeBateria;
    private final int distanciaObstaculo;

    public Diagnostico(String identificador, String estado,
                       double voltajeBateria, int distanciaObstaculo) {
        this.identificador = identificador;
        this.estado = estado;
        this.voltajeBateria = voltajeBateria;
        this.distanciaObstaculo = distanciaObstaculo;
    }

    public String getIdentificador() { return identificador; }
    public String getEstado() { return estado; }
    public double getVoltajeBateria() { return voltajeBateria; }
    public int getDistanciaObstaculo() { return distanciaObstaculo; }

    @Override
    public String toString() {
        return "Diagnóstico del carrito: " + identificador
                + "\nEstado: " + estado
                + "\nVoltaje de batería: " + voltajeBateria + " V"
                + "\nDistancia al obstáculo: " + distanciaObstaculo + " cm";
    }
}
