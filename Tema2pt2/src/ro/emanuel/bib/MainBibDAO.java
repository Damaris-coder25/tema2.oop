package ro.emanuel.bib;

import java.sql.SQLException;
import java.util.*;

import ro.emanuel.bib.dao.BibDAO;
import ro.emanuel.bib.pojo.Bib;

public class MainBibDAO {
	
	public static void main(String[] args) throws SQLException {
		
		
		ArrayList<Bib> bibs=BibDAO.getAll();

		for (Bib b:bibs) {
			System.out.println(b.getId() + ":" + b.getCarte() + "-" +b.getAutor() + ":" + b.getCod());
		}
		
		//insert
			Bib x = new Bib("Arta negocierii","Chris Voss",253590);
			BibDAO.createBib(x);
				
		//delete
			boolean deleted = BibDAO.deleteBib(5);
			
			if (deleted==true) {
				System.out.println("Book has been deleted!");
			}else {
				System.out.println("Book was not found in DB!");
				}
			
		//update
			Bib x1 = new Bib(6,"Nepotul magicianului","C.S. Lewis",286738);
		 	BibDAO.update(x1);
	}
	
}
