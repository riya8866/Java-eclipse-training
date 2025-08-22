package com.trainings.mvc.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.trainings.mvc.model.User;

public class UserDaoImpl implements UserDao{
	private Connection connection;
	private PreparedStatement preparedStatement;
	private ResultSet resultSet;
	
	public UserDaoImpl() throws ClassNotFoundException,SQLException{
		connection=MyConnection.getConnection();
	}
	
	@Override
	public String validate(User user) throws SQLException{
		String sql="select * from user1 where username=? and userpassword=?";
		preparedStatement=connection.prepareStatement(sql);
		preparedStatement.setString(1, user.getUserName());
		preparedStatement.setString(2, user.getUserPassword());
		resultSet=preparedStatement.executeQuery();
		if(resultSet.next()) {
			return "welcome";
		}
		else {
			return "error";
		}
	}

}
