package Ejercicio2.negocio;

public class SistemaSeguridad {
    private String nombreSistemas;
    private int intentosFallidos;

    public SistemaSeguridad(String nombreSistemas, int intetosFallidos) {
        this.nombreSistemas = nombreSistemas;
        this.intentosFallidos = intetosFallidos;
    }

    public String getNombreSistemas() {
        return nombreSistemas;
    }

    public void setNombreSistemas(String nombreSistemas) {
        this.nombreSistemas = nombreSistemas;
    }

    public int getIntentosFallidos() {
        return intentosFallidos;
    }

    public void setIntentosFallidos(int intentosFallidos) {
             this.intentosFallidos = intentosFallidos;
    }

    public String registrarIntentoFallido(int intentosFallidos){
        if(intentosFallidos < 3){
            return "Activo";
        }else{
            return "Bloqueado";
        }
    }

    public void reiniciarContador(){
        intentosFallidos = 0;
    }

    @Override
    public String toString() {
        return "==== ESTADO DE SISTEMAS ====\n" +
                "Nombre del Sistema: " + getNombreSistemas() +"\n" +
                "Estado: " + registrarIntentoFallido(intentosFallidos);

    }
}
