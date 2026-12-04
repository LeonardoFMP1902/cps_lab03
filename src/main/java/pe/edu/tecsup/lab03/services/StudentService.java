package pe.edu.tecsup.lab03.services;

import pe.edu.tecsup.lab03.entities.StudentEntity;
import pe.edu.tecsup.lab03.repositories.StudentRepository;

import java.util.List;

public class StudentService {

    private final StudentRepository repository = new StudentRepository();

    public StudentEntity register(StudentEntity student) {
        return repository.save(student);
    }

    public List<StudentEntity> listAll() {
        return repository.findAll();
    }
}
