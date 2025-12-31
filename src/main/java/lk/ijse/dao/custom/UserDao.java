package lk.ijse.dao.custom;

import lk.ijse.dao.CrudDao;
import lk.ijse.entity.UserEntity;

public interface UserDao extends CrudDao<UserEntity, String> {
	public UserEntity authenticate(String username, String password) throws Exception;

}
