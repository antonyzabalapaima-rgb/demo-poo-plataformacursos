package classes;

public class Instructor extends Usuario {

    private String especialidad;

    public Instructor() {
    }

    public Instructor(String nombre, String email, String especialidad) {
        super(nombre, email);
        this.especialidad = especialidad;
    }

    public void crearCurso(){
        System.out.println(nombre + " está creando un curso de " + especialidad);
    }
    
    @Override
    public void mostrarRol(){
        System.out.println(nombre + " es un instructor de la plataforma.");
    }
}

