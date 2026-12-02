// Display all employees using an enhanced for loop.
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
class loop{
	public static void main(String[] args){
		try{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/vamsi","root","Vamsi123@");
		PreparedStatement ps=con.prepareStatement("select * from employee");
		ResultSet rs=ps.executeQuery();
		ArrayList<A> al=new ArrayList<>();
		while(rs.next()){
			A a=new A(rs.getInt("id"),rs.getString("name"),rs.getDouble("salary"),rs.getString("departments"));
			al.add(a);
		}
		
		for(A a:al){
			System.out.println(a.getId()+" "+a.getName()+" "+a.getSalary()+" "+a.getDepartments());
			}
		}
		catch(SQLException | ClassNotFoundException e){
			e.printStackTrace();
		}
}
}
class A{
	int id;String name;double salary;String departments;
	A(int id,String name,double salary,String departments){
		this.id=id;
		this.name=name;
		this.salary=salary;
		this.departments=departments;	
}
	public void setId(int id){
		this.id=id;
	}
	public void setName(String name){
		this.name=name;
	}public void setSalary(double salary){
		this.salary=salary;
	}public void setDepartments(String departments){
		this.departments=departments;
	}public int getId(){
		return id;
	}public String	getName(){
		return name;
	}public double getSalary(){
		return salary;
	}public String getDepartments(){
		return departments;
	}	
}