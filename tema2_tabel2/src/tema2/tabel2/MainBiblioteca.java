/*
 * Tabel 2 - sa se faca o baza de date pentru o e-biblioteca
 * Este nevoie de:
 * 			1. ID = nr inregistrare carte (cheie primara, automata)
 * 			2. Nr cititori (all time)
 * 			3. Nume carte
 * 			4. Autor carte
 */

package tema2.tabel2;

import java.sql.SQLException;
import java.util.ArrayList;

import tema2.tabel2.dao.BibliotecaDAO;
import tema2.tabel2.pojo.Biblioteca;

public class MainBiblioteca {

	public static void main(String[] args) throws SQLException {
		
		ArrayList<Biblioteca> book = BibliotecaDAO.getAll();
		for (Biblioteca b : book) {
			System.out.println(b.getId() + " : " + b.getReaders() + " : " + b.getName() + " :" + b.getAuthor());
		}

		Biblioteca c = new Biblioteca(1234345, "Marea", "Andrei");
		BibliotecaDAO.createBook(c);

		boolean deleted = BibliotecaDAO.deleteBook(19);

		if (deleted == true) {
			System.out.println("Book has been deleted.");
		} else {
			System.out.println("Operation has not been done. Please check database.");
		}

		Biblioteca u = new Biblioteca(15, 4853, "La munte", "Nicolaescu");
		BibliotecaDAO.update(u);
		

	}

}
