package service;

import entity.Faculty;

import java.util.List;

public interface FacultyService {
    Faculty add(Faculty faculty);
    Faculty get(long id);
    Faculty update(Faculty faculty);
    void delete(long id);
    List<Faculty> get();
}
