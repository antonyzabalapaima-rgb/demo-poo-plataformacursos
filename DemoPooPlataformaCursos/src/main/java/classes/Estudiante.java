package classes;

public class Estudiante extends Usuario {

    private int cursosInscritos;

    public Estudiante() {
    }

    public Estudiante(String nombre, String email, int cursosInscritos) {
        super(nombre, email);
        this.cursosInscritos = cursosInscritos;
    }

    public int getCursosInscritos() {
        return cursosInscritos;
    }

    public void setCursosInscritos(int cursosInscritos) {
        this.cursosInscritos = cursosInscritos;
    }

    public void estudiar(){
        System.out.println(nombre + " está estudiando un curso.");
    }
    
    @Override
    public void mostrarRol(){
        System.out.println(nombre + " es un estudiante inscrito.");
    }

}
