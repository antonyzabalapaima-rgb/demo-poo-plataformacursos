package abstractclasses;

public abstract class CursoAbstract {

    protected String titulo;
    protected int duracion;

    public CursoAbstract(String titulo, int duracion) {
        this.titulo = titulo;
        this.duracion = duracion;
    }

    public abstract void iniciarCurso();

    public void mostrarInformacion(){
        System.out.println("Curso: " + titulo + " | Duración: " + duracion + " horas");
    }

}
