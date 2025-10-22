package ro.emanuel.lidl.dao;
import java.sql.*;
import java.util.*;

import ro.emanuel.lidl.helpers.DBHelper;
import ro.emanuel.lidl.pojo.Lidl;

public class LidlDAO {
	
public static ArrayList<Lidl> getAll() throws SQLException {
		
		//1. Open connection to DB
		Connection conn=DBHelper.getConnection();
		//2. Create SQL statement
		Statement stmt=conn.createStatement();
		//3. Execute the query
		  ArrayList<Lidl>result=new ArrayList<Lidl>();
		  String query = "select*from lidl";
		  ResultSet rs=stmt.executeQuery(query);
		//4. Process the result as ResultSet object
		  while (rs.next()) {
			  int id=rs.getInt("id");
			  String productName=rs.getString("productName");
			  String section=rs.getString("section");
			  int price=rs.getInt("price");
			  Lidl l=new Lidl(id,productName,section,price);
			  result.add(l);
			  
		  }
		//5. Close the connection 
		DBHelper.closeConnection();
		
		return result;
	}

	public static void createLidl(Lidl lidl) throws SQLException {
	
		Connection con = DBHelper.getConnection();
	
	
		String query =  "insert into lidl(productName,section,price)value(?,?,?)"; 
		PreparedStatement s = con.prepareStatement(query);
		s.setString(1,lidl.getProductName());
		s.setString(2,lidl.getSection());
		s.setInt(3,lidl.getPrice());
	
		s.executeUpdate();
	
		DBHelper.closeConnection();
	
	}
	
public static boolean deleteLidl(int id) throws SQLException {
		
		Connection con = DBHelper.getConnection();
		
		String query="delete from lidl where id ="+id;
		Statement s = con.createStatement();
		int affectedRows = s.executeUpdate(query);
		
		DBHelper.closeConnection();
		
		if(affectedRows>0) {
			return true;
		}
		return false;
		
	}

	public static void update(Lidl u) throws SQLException {
	
		Connection conn = DBHelper.getConnection();
		String query = "update lidl set productName = ?, section = ?, price = ? where id = ?";
		PreparedStatement p = conn.prepareStatement(query);
		
		p.setString(1, u.getProductName());
		p.setString(2, u.getSection());
		p.setInt(3, u.getPrice());
		p.setInt(4, u.getId());
		p.executeUpdate();
		DBHelper.closeConnection();
		
	}

}
