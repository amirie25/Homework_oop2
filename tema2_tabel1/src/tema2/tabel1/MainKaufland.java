/*
 * Tabel 1 - sa se faca o baza de date pentru Kaufland, in care sa isi inregistreze clientii
 * Este nevoie de:
 * 			1. ID = nr card (cheie primara, automata)
 * 			2. Nume si/sau prenume
 * 			3. Email
 * 			4. cod judet
 */

package tema2.tabel1;

import java.sql.SQLException;
import java.util.ArrayList;

import tema2.tabel1.dao.KauflandDAO;
import tema2.tabel1.pojo.Kaufland;

public class MainKaufland {

	public static void main(String[] args) throws SQLException {

		ArrayList<Kaufland> clients = KauflandDAO.getAll();
		for (Kaufland k : clients) {
			System.out.println(k.getId() + " : " + k.getName() + " : " + k.getMail() + " :" + k.getCode());
		}

		Kaufland c = new Kaufland("Mihai", "mihai@mail.com", 58124);
		KauflandDAO.createClient(c);

		boolean deleted = KauflandDAO.deleteClient(16);

		if (deleted == true) {
			System.out.println("Client has been deleted.");
		} else {
			System.out.println("Operation has not been done. Please check database.");
		}

		Kaufland x = new Kaufland(15, "Maria", "maria1@mail.com", 999);
		KauflandDAO.update(x);

	}

}
