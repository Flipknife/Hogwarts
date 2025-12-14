package service;

import entity.Student;

import java.util.List;

public interface StudentService {
        Student add(Student student);
        Student get(long id);
        Student update(long id, Student student);
        void delete(long id);
        List<Student> getByAge(int age);


        Student getByAge(String age);

    }



