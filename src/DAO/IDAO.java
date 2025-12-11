package DAO;
import java.util.List;
public interface IDAO<T>{
	    void add(T obj);
	    void update(T obj);
	    void delete(int id);
	    T getById(int id);
	    List<T> getAll();
}
