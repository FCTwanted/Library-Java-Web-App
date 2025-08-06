package test;

import java.sql.SQLException;

import dao.DaoAutor;
import entidades.Autor;

public class TestDaoAutorInserta {

	public static void main(String[] args) {
		DaoAutor daoAutor=new DaoAutor();

		Autor a=new Autor();
		a.setNombre("Felix");
		try {
			daoAutor.inserta(a);
			System.out.println(a);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println(e.toString());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
