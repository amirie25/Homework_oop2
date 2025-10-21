/*
 * Tabel 2 - sa se faca o baza de date pentru o e-biblioteca
 * Este nevoie de:
 * 			1. ID = nr inregistrare carte (cheie primara, automata)
 * 			2. Nr cititori (all time)
 * 			3. Nume carte
 * 			4. Autor carte
 */

package tema2.tabel2.pojo;

public class Biblioteca {

	private int id;
	private int numread;
	private String name;
	private String author;

	public Biblioteca() {
		super();
	}

	public Biblioteca(int numread, String name, String author) {
		super();
		this.numread = numread;
		this.name = name;
		this.author = author;
	}

	public Biblioteca(int id, int numread, String name, String author) {
		super();
		this.id = id;
		this.numread = numread;
		this.name = name;
		this.author = author;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getReaders() {
		return numread;
	}

	public void setReaders(int readers) {
		this.numread = readers;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

}
