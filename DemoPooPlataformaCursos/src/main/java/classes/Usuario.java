package classes;

public class Usuario {
	protected String nombre;
    protected String email;

    public Usuario() {
    }

    public Usuario(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    public void iniciarSesion(){
        System.out.println(nombre + " ha iniciado sesión.");
    }

    public void mostrarRol(){
        System.out.println("Usuario de la plataforma.");
    }
}
