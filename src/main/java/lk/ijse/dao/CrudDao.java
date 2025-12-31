package lk.ijse.dao;

import java.util.ArrayList;

public interface CrudDao <T, ID> extends SuperDao {
    public boolean save(T entity) throws Exception;
    public boolean update(T entity) throws Exception;
    public boolean delete(ID id) throws Exception;
    public T search(ID id) throws Exception;
    public ArrayList<T> getAll() throws Exception;
}
