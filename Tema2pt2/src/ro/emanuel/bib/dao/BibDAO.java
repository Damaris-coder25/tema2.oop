package ro.emanuel.bib.dao;

import java.sql.*;
import java.util.*;

import ro.emanuel.bib.helpers.DBHelper;
import ro.emanuel.bib.pojo.Bib;

public class BibDAO {
	
	public static ArrayList<Bib> getAll() throws SQLException {
		
		//1. Open connection to DB
		Connection conn=DBHelper.getConnection();
		//2. Create SQL statement
		Statement stmt=conn.createStatement();
		//3. Execute the query
		  ArrayList<Bib>result=new ArrayList<Bib>();
		  String query = "select*from biblioteca";
		  ResultSet rs=stmt.executeQuery(query);
		//4. Process the result as ResultSet object
		  while (rs.next()) {
			  int id=rs.getInt("id");
			  String carte=rs.getString("carte");
			  String autor=rs.getString("autor");
			  int cod=rs.getInt("cod");
			  Bib b=new Bib(id,carte,autor,cod);
			  result.add(b);
			  
		  }
		//5. Close the connection 
		DBHelper.closeConnection();
		
		return result;
	}
	
	public static void createBib(Bib bib) throws SQLException {
		
		Connection con = DBHelper.getConnection();
	
	
		String query =  "insert into biblioteca(carte,autor,cod)value(?,?,?)"; 
		PreparedStatement s = con.prepareStatement(query);
		s.setString(1,bib.getCarte());
		s.setString(2,bib.getAutor());
		s.setInt(3,bib.getCod());
	
		s.executeUpdate();
	
		DBHelper.closeConnection();
	
	}
	
	public static boolean deleteBib(int id) throws SQLException {
		
		Connection con = DBHelper.getConnection();
		
		String query="delete from biblioteca where id ="+id;
		Statement s = con.createStatement();
		int affectedRows = s.executeUpdate(query);
		
		DBHelper.closeConnection();
		
		if(affectedRows>0) {
			return true;
		}
		return false;
		
	}
	public static void update(Bib u) throws SQLException {
	
		Connection conn = DBHelper.getConnection();
		String query = "update biblioteca set carte = ?, autor = ?, cod = ? where id = ?";
		PreparedStatement p = conn.prepareStatement(query);
	
		p.setString(1, u.getCarte());
		p.setString(2, u.getAutor());
		p.setInt(3, u.getCod());
		p.setInt(4, u.getId());
		p.executeUpdate();
		DBHelper.closeConnection();
	
}


}
