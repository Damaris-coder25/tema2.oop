package ro.emanuel.lidl;

import java.sql.SQLException;
import java.util.*;

import ro.emanuel.lidl.dao.LidlDAO;
import ro.emanuel.lidl.pojo.Lidl;

public class MainLidlDAO {
	
	public static void main(String[] args) throws SQLException {
		
	
		ArrayList<Lidl> lidls=LidlDAO.getAll();

		for (Lidl l:lidls) {
			System.out.println(l.getId() + ":" + l.getProductName() + "-" +l.getSection() + ":" + l.getPrice());
		}
		
		//insert
		Lidl x = new Lidl("cascaval","lactate",25);
		LidlDAO.createLidl(x);
		
		//delete
		boolean deleted = LidlDAO.deleteLidl(29);
		
		if (deleted==true) {
			System.out.println("Product has been deleted!");
		}else {
			System.out.println("Product was not found in DB!");
			}
		
		//update
		Lidl x1 = new Lidl(28,"sushi","peste",28);
	 	LidlDAO.update(x1);
		
	}	
}

