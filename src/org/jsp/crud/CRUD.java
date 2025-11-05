package org.jsp.crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class CRUD {
public static void main(String[]args) {
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee?user=root&password=root");
		Scanner s=new Scanner(System.in);
		 while(true) {
			 System.out.println("1.Add Employee");
			 System.out.println("2.Remove Employee");
			 System.out.println("3.Find Employee");
			 System.out.println("4.Update Employee");
			 System.out.println("5.Stop");
			 int choice=s.nextInt();
			 switch(choice) {
			 case 1:{
				 System.out.println("Enter Employee Id");
				 int id=s.nextInt();
				 System.out.println("Enter Employee Name");
				 String name=s.next();
				 System.out.println("Enter Employee email");
				 String email=s.next();
				 System.out.println("Enter Employee password");
				 String password=s.next();
				 PreparedStatement ps=connection.prepareStatement("INSERT INTO employee_info VALUES(?,?,?,?)");
				 ps.setInt(1, id);
				 ps.setString(2, name);
				 ps.setString(3, email);
				 ps.setString(4, password);
				 int result=ps.executeUpdate();
				 if(result!=0) {
					 System.out.println("Employee Added Sucessfully");
					 }
				 else {
					 System.out.println("Employee NOt Added");
				 }
				 break;
				 
				 }
			 case 2:{
				 System.out.println("enter  employee id to remove");
				 int id=s.nextInt();
				 PreparedStatement ps= connection.prepareStatement("DELETE FROM employee_info where id=?");
				 ps.setInt(1, id);
				   int result=ps.executeUpdate();
				 if(result!=0) {
					 System.out.println("Employee id deleted sucessfully");
					 }
				 else {
					 System.out.println("Employee NOt found");
				 }
				 break;
				  }
			 case 3:{
				 System.out.println("Enter id  the employess");
				 int id1=s.nextInt();
				 PreparedStatement ps=connection.prepareStatement("SELECT *FROM employee_info where id=?");
				 ps.setInt(1, id1);
				 ResultSet set=ps.executeQuery();
				 if(set.next()) {
				  int id=set.getInt("id");
				 String name=set.getString("name");
				 String email=set.getString("email");
				 String password=set.getString("password");
				 
				 System.out.println("id:"+id+",Name:"+name+",Email:"+email+",password:"+password+"");
				 }
				 else {
					 System.out.println("Employee Not Found");
				 }
				 break;
			 }
//			 case 4:{
//				 System.out.println("enter employee id");
//				 int id = s.nextInt();
//				 
//				 
//				    System.out.print("Enter new name: ");
//				    String name = s.next();
//
//				    System.out.print("Enter new email: ");
//				    String email = s.next();
//
//				    System.out.print("Enter new password: ");
//				    String password = s.next();
//				    PreparedStatement ps = connection.prepareStatement(
//				            "UPDATE employee_info SET name = ?, email = ?, password = ? WHERE id = ?");
//				    ps.setString(1, name);
//				    ps.setString(2, email);
//				    ps.setString(3, password);
//				    ps.setInt(4, id);
//
//				    int result = ps.executeUpdate();
//				    if (result!= 0) {
//				        System.out.println("Employee updated successfully");
//				    } else {
//				    	System.out.println("Employee not found");
//				    }
//			
			 case 4: {
				    System.out.print("Enter Employee ID: ");
				    int id = s.nextInt();

				    System.out.println("What do you want to update?");
				    System.out.println("1. Name\n2. Email\n3. Password");
				    int option = s.nextInt();

				    int result = 0;

				    switch (option) {
				        case 1:
				            System.out.print("Enter new name: ");
				            String name = s.next();
				            PreparedStatement ps = connection.prepareStatement("UPDATE employee_info SET name = ? WHERE id = ?");
				            ps.setString(1, name);
				            ps.setInt(2, id);
				            result = ps.executeUpdate();
				            System.out.println(" [UpdatedName:"+name+"]");
				            break;

				        case 2:
				            System.out.print("Enter new email: ");
				            String email = s.next();
				            PreparedStatement ps1 = connection.prepareStatement("UPDATE employee_info SET email = ? WHERE id = ?");
				            ps1.setString(1, email);
				            ps1.setInt(2, id);
				            result = ps1.executeUpdate();
				            System.out.println("[Updated Email:"+email+"]");
				            break;

				        case 3:
				            System.out.print("Enter new password: ");
				            String password = s.next();
				            PreparedStatement ps2 = connection.prepareStatement("UPDATE employee_info SET password = ? WHERE id = ?");
				            ps2.setString(1, password);
				            ps2.setInt(2, id);
				            result = ps2.executeUpdate();
				            System.out.println("[Updated Password:"+password+"]");
				            break;

				        default:
				            System.out.println("option is invalid");
				            break;
				    }

				    if (result > 0) {
				        System.out.println("Employee_info updated successfully");
				    } else {
				        System.out.println("Employee ID not found");
				    }

				    break; 
				}

				case 5:
					
				    System.out.println("Great job.........Thanks");
				   
				    break;
			 }
			 }
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
