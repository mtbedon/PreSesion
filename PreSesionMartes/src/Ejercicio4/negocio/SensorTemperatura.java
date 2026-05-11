package Ejercicio4.negocio;

public class SensorTemperatura {

    private String idSensor;
    private double valorActual;
    private String unidad;


    public SensorTemperatura(String idSensor, double valorActual, String unidad) {

        this.idSensor = idSensor;
        this.valorActual = valorActual;
        this.unidad = unidad;
    }



    public double getValorActual() {
        return valorActual;
    }

    public void setValorActual(double valorActual) {
        this.valorActual = valorActual;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    // Metodo utilitario
    public void mostrarLectura() {

        System.out.println("===== SENSOR =====");
        System.out.println("ID Sensor: " + idSensor);
        System.out.println("Lectura: "
                + valorActual + " " + unidad);
    }
}