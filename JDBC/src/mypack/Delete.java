package mypack;
import java.sql.*;
import java.util.*;

public class Delete {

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
	    	
	    	
	    	String sql="delete from employee1 WHERE empID=?";
	    	PreparedStatement preparedStatement=conn.prepareStatement(sql);
	    	preparedStatement.setInt(1, empID);       //fill data into ?
	    	
	    	
	    	Integer count = preparedStatement.executeUpdate();
	    	System.out.print(count+" record deleted");
	    	conn.close();
	    	
	    			
	    	
	    } catch(ClassNotFoundException e) {
	    	System.err.println("Driver Not Found:"+e);
	    }
		 catch(SQLException e) {
			 System.err.println(e);
		 }

	}

}
