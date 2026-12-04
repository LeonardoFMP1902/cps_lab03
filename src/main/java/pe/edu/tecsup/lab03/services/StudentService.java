package pe.edu.tecsup.lab03.services;

import pe.edu.tecsup.lab03.entities.StudentEntity;
import pe.edu.tecsup.lab03.repositories.StudentRepository;

import java.util.List;
import java.util.Optional;

public class StudentService {

    private final StudentRepository repository = new StudentRepository();

    public StudentEntity register(StudentEntity student) {
        if (student.getEmail() == null || !student.getEmail().contains("@")) {
            throw new IllegalArgumentException("El correo del estudiante no es valido");
        }
        return repository.save(student);
    }

    public List<StudentEntity> listAll() {
        return repository.findAll();
    }

    public Optional<StudentEntity> findById(Long id) {
        return repository.findById(id);
    }

    public List<StudentEntity> findByName(String name) {
        return repository.findByName(name);
    }

    public StudentEntity update(StudentEntity student) {
        return repository.update(student);
    }

    public boolean delete(Long id) {
        return repository.deleteById(id);
    }

    public int count() {
        return repository.findAll().size();
    }

    public List<StudentEntity> findByEmail(String email) {
        return repository.findByEmail(email);
    }
}
