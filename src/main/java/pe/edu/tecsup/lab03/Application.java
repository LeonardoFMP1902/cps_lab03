package pe.edu.tecsup.lab03;

import pe.edu.tecsup.lab03.controllers.StudentController;
import pe.edu.tecsup.lab03.entities.StudentEntity;

public class Application {

    public static void main(String[] args) {
        StudentController controller = new StudentController();

        controller.register(new StudentEntity(1L, "Leonardo Monserrate", "leonardo.monserrate@tecsup.edu.pe"));
        controller.register(new StudentEntity(2L, "Companero de Laboratorio", "colaborador.lab03@tecsup.edu.pe"));

        controller.listAll().forEach(System.out::println);
    }
}
