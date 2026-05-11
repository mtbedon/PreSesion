package Ejercicio1.negocio;

public class Usuario {
    private String nombreUsuario;
    private String mail;
    private String password;

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password.length()>=8){
            this.password=password;
        }else{
            System.out.println("La contraseña debe ser mínimo de 8 caracteres");
        }
    }

    @Override
    public String toString() {
        return "Nombre: " + nombreUsuario + "\n" +
                "Mail: " + mail;
    }
}

