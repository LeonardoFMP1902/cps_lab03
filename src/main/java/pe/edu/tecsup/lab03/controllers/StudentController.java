package pe.edu.tecsup.lab03.controllers;

import pe.edu.tecsup.lab03.entities.StudentEntity;
import pe.edu.tecsup.lab03.services.StudentService;

import java.util.List;

public class StudentController {

    private final StudentService service = new StudentService();

    public StudentEntity register(StudentEntity student) {
        return service.register(student);
    }

    public List<StudentEntity> listAll() {
        return service.listAll();
    }
}
