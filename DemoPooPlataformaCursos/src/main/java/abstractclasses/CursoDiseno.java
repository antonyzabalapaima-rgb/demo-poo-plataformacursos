package abstractclasses;

public class CursoDiseno extends CursoAbstract {

    public CursoDiseno(String titulo, int duracion) {
        super(titulo, duracion);
    }

    @Override
    public void iniciarCurso() {
        System.out.println("El curso de diseño " + titulo + " ha iniciado.");
    }
}
