package mypack;
import java.sql.*;
import java.util.*;

public class TestApp4 {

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
	    	
	    	
	    	String sql="select * from employee1 where empID=?";
	    	PreparedStatement preparedStatement=conn.prepareStatement(sql);
	    	preparedStatement.setInt(1, empID);       //fill data into ?
	    	
	    	
	    	ResultSet rs = preparedStatement.executeQuery();
	    	if(rs.next()==true) {
	    	System.out.print("empID is:"+rs.getInt(1));
	    	System.out.print("Name is:"+rs.getString(2));
	    	System.out.print("ManagerID is:"+rs.getInt(3));
	    	}
	    	else {
	    		System.out.print(empID +"Object Not Found..");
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
