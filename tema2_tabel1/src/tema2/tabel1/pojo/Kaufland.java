/*
 * Tabel 1 - sa se faca o baza de date pentru Kaufland, in care sa isi inregistreze clientii
 * Este nevoie de:
 * 			1. ID = nr card (cheie primara, automata)
 * 			2. Nume si/sau prenume
 * 			3. Email
 * 			4. cod judet
 */

package tema2.tabel1.pojo;

public class Kaufland {

	private int id;
	private String name;
	private String mail;
	private int code;

	public Kaufland() {
		super();
	}

	public Kaufland(String name, String mail, int code) {
		super();
		this.name = name;
		this.mail = mail;
		this.code = code;
	}

	public Kaufland(int id, String name, String mail, int code) {
		super();
		this.id = id;
		this.name = name;
		this.mail = mail;
		this.code = code;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

}
