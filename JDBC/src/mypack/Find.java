package mypack;
import java.sql.*;
import java.util.*;

public class Find {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String driverName="com.mysql.cj.jdbc.Driver";
		String url="jdbc:mysql://@localhost:3306/training";
	    String userName="root";
	    String userPassword="riya123";
	    
	    try {
	    	Class.forName(driverName);
	    	System.out.println("Load and Configure...");
	    	Connection conn=DriverManager.getConnection(url,userName,userPassword);
	    	System.out.println("Connection Successfully");
	    	
	    	
	    	String sql="select * from employee1";
	    	PreparedStatement preparedStatement=conn.prepareStatement(sql);
	    
	    	
	    	ResultSet rs = preparedStatement.executeQuery();
	    	while(rs.next()==true) {
	    	System.out.print("empID is:"+rs.getInt(1));
	    	System.out.print("Name is:"+rs.getString(2));
	    	System.out.print("ManagerID is:"+rs.getInt(3));
	    	}
	    	
	    	conn.close();
	    	
	    			
	    } catch(ClassNotFoundException e) {
	    	System.err.println("Driver Not Found:"+e);
	    }
		 catch(SQLException e) {
			 System.err.println(e);
		 }

	}

}
