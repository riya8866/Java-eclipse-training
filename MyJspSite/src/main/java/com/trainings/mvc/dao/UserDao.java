package com.trainings.mvc.dao;
import com.trainings.mvc.model.User;

import java.sql.SQLException;

public interface UserDao {
	
	String validate(User user) throws SQLException;

}
