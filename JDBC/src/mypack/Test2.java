package mypack;
import java.sql.*;
import java.util.*;

public class Test2 {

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
	    	
	    	System.out.print("Enter the ID:");
	    	Integer empID=sc.nextInt();
	    	System.out.print("Enter the name:");
	    	String name=sc.next();
	    	System.out.print("Enter the ManagerID:");
	    	Integer ManagerID=sc.nextInt();
	    	
	    	String sql="update employee1 set empID=?,name=? WHERE ManagerID=?";
	    	PreparedStatement preparedStatement=conn.prepareStatement(sql);
	    	preparedStatement.setInt(1, empID);       //fill data into ?
	    	preparedStatement.setString(2, name);     //fill data into ?
	    	preparedStatement.setInt(3, ManagerID);   //fill data into ?
	    	
	    	Integer count = preparedStatement.executeUpdate();
	    	System.out.print(count+" record added");
	    	conn.close();
	    	
	    			
	    	
	    } catch(ClassNotFoundException e) {
	    	System.err.println("Driver Not Found:"+e);
	    }
		 catch(SQLException e) {
			 System.err.println(e);
		 }

	}

}
