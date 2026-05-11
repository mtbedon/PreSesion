package Ejercicio3.negocio;

public class RegistroIP {

    private String direccionIP;
    private String horaAcceso;
    private boolean permitida;


    public RegistroIP(String direccionIP, String horaAcceso, boolean permitida) {

        this.direccionIP = direccionIP;
        this.horaAcceso = horaAcceso;
        this.permitida = permitida;
    }



    public String getDireccionIP() {
        return direccionIP;
    }

    public void setDireccionIP(String direccionIP) {
        this.direccionIP = direccionIP;
    }

    public String getHoraAcceso() {
        return horaAcceso;
    }

    public void setHoraAcceso(String horaAcceso) {
        this.horaAcceso = horaAcceso;
    }

    public boolean isPermitida() {
        return permitida;
    }

    public void setPermitida(boolean permitida) {
        this.permitida = permitida;
    }


    public String mostrarEstado() {

        if(permitida) {
            return "Acceso PERMITIDO";
        } else {
            return "Acceso DENEGADO";
        }
    }

    @Override
    public String toString() {

        return "===== REGISTRO IP =====\n" +
                "Direccion IP: " + direccionIP + "\n" +
                "Hora Acceso: " + horaAcceso + "\n" +
                "Estado: " + mostrarEstado();
    }
}