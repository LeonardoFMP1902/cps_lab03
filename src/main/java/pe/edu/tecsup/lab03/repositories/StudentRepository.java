package pe.edu.tecsup.lab03.repositories;

import pe.edu.tecsup.lab03.entities.StudentEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentRepository {

    private final List<StudentEntity> students = new ArrayList<>();

    public StudentEntity save(StudentEntity student) {
        students.add(student);
        return student;
    }

    public List<StudentEntity> findAll() {
        return new ArrayList<>(students);
    }

    public Optional<StudentEntity> findById(Long id) {
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst();
    }

    public boolean deleteById(Long id) {
        return students.removeIf(student -> student.getId().equals(id));
    }
}
