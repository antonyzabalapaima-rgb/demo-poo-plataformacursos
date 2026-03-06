package com.Plataforma;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import abstractclasses.CursoAbstract;
import abstractclasses.CursoDiseno;
import abstractclasses.CursoProgramacion;
import classes.Estudiante;
import classes.Instructor;
import classes.Usuario;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class DemoPooPlataformaCursosApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(DemoPooPlataformaCursosApplication.class, args);
	}
	
	 @Override
	    public void run(String... args) {

	        System.out.println("---- INSTANCIACION Y ENCAPSULAMIENTO ----");
	        function1();

	        System.out.println("---- HERENCIA ----");
	        function2();

	        System.out.println("---- POLIMORFISMO ----");
	        function3();

	        System.out.println("---- CLASES ABSTRACTAS ----");
	        function4();
	    }

	    public void function1(){
	        Estudiante estudiante = new Estudiante("Carlos", "carlos@mail.com", 3);
	        System.out.println("Cursos inscritos: " + estudiante.getCursosInscritos());
	        estudiante.estudiar();
	    }

	    public void function2(){
	        Instructor instructor = new Instructor("Ana", "ana@mail.com", "Java");
	        instructor.iniciarSesion();
	        instructor.crearCurso();
	    }

	    public void function3(){

	        List<Usuario> usuarios = new ArrayList<>();

	        usuarios.add(new Estudiante("Luis","luis@mail.com",2));
	        usuarios.add(new Instructor("Maria","maria@mail.com","UX"));

	        usuarios.forEach(u -> u.mostrarRol());
	    }

	    public void function4(){

	        List<CursoAbstract> cursos = new ArrayList<>();

	        cursos.add(new CursoProgramacion("Java Backend",40));
	        cursos.add(new CursoDiseno("UI/UX Design",30));

	        cursos.forEach(c -> {
	            c.mostrarInformacion();
	            c.iniciarCurso();
	        });

	    }

}
