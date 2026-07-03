package dao;

import java.util.List;

// Generic interface - any class that manages a table (Student, Company, Job, etc.)
// will implement this. This is Abstraction: callers only need to know
// insert/update/delete/getById/getAll exist - not HOW each one is written.
public interface DAO<T> {

    boolean insert(T obj);

    boolean update(T obj);

    boolean delete(int id);

    T getById(int id);

    List<T> getAll();
}
