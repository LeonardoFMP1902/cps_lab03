package pe.edu.tecsup.lab03;

import pe.edu.tecsup.lab03.controllers.StudentController;
import pe.edu.tecsup.lab03.entities.StudentEntity;

public class Application {

    public static void main(String[] args) {
        StudentController controller = new StudentController();

        controller.register(new StudentEntity(1L, "Leonardo Monserrate", "leonardo.monserrate@tecsup.edu.pe"));
        controller.register(new StudentEntity(2L, "Companero de Laboratorio", "colaborador.lab03@tecsup.edu.pe"));

        System.out.println("Listado de estudiantes:");
        controller.listAll().forEach(System.out::println);

        System.out.println("Busqueda por id:");
        controller.findById(1L).ifPresent(System.out::println);

        System.out.println("Busqueda por nombre:");
        controller.findByName("Leonardo").forEach(System.out::println);

        StudentEntity updated = new StudentEntity(2L, "Companero Actualizado", "colaborador.lab03@tecsup.edu.pe");
        controller.update(updated);
        System.out.println("Estudiante actualizado:");
        controller.findById(2L).ifPresent(System.out::println);
    }

        System.out.println("Busqueda por correo:");
        controller.findByEmail("leonardo.monserrate@tecsup.edu.pe").forEach(System.out::println);
    }
}
