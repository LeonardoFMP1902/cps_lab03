package pe.edu.tecsup.lab03.controllers;

import pe.edu.tecsup.lab03.entities.StudentEntity;
import pe.edu.tecsup.lab03.services.StudentService;

import java.util.List;
import java.util.Optional;

public class StudentController {

    private final StudentService service = new StudentService();

    public StudentEntity register(StudentEntity student) {
        return service.register(student);
    }

    public List<StudentEntity> listAll() {
        return service.listAll();
    }

    public Optional<StudentEntity> findById(Long id) {
        return service.findById(id);
    }

    public boolean delete(Long id) {
        return service.delete(id);
    }

    public int count() {
        return service.count();
    }
}
