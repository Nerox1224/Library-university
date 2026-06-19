package Modelo.ClasesInterfases;

import java.util.List;

public interface I_ClassDAO<T> {
    public boolean register(T obj);
    public boolean delete(int id);
    public List<T> loadData();
}
