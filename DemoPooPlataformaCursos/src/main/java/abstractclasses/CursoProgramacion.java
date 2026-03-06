package abstractclasses;

public class CursoProgramacion extends CursoAbstract {

    public CursoProgramacion(String titulo, int duracion) {
        super(titulo, duracion);
    }

    @Override
    public void iniciarCurso() {
        System.out.println("El curso de programación " + titulo + " ha iniciado.");
    }
}
