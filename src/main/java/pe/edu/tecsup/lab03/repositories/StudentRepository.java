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

    public List<StudentEntity> findByName(String name) {
        return students.stream()
                .filter(student -> student.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    public StudentEntity update(StudentEntity student) {
        Optional<StudentEntity> found = findById(student.getId());
        found.ifPresent(current -> {
            current.setName(student.getName());
            current.setEmail(student.getEmail());
        });
        return found.orElse(null);
    }

    public boolean deleteById(Long id) {
        return students.removeIf(student -> student.getId().equals(id));
    }

    public List<StudentEntity> findByEmail(String email) {
        return students.stream()
                .filter(student -> student.getEmail().equalsIgnoreCase(email))
                .toList();
    }
}
