package entities;

public class ExercVetoresAluguer {
	private String nome;
	private String email;
	private int nr_quarto;
	
	public ExercVetoresAluguer(String nome, String email, int nr_quarto) {
		this.nome = nome;
		this.email = email;
		this.nr_quarto = nr_quarto;
	}
	public String getNome() {
		return nome;
	}
	/*public void setNome(String nome) {
		this.nome = nome;
	}*/
	public String getEmail() {
		return email;
	}
	/*public void setEmail(String email) {
		this.email = email;
	}*/
	public int getNr_quarto() {
		return nr_quarto;
	}
	/*public void setNr_quarto(int nr_quarto) {
		this.nr_quarto = nr_quarto;
	}*/
	@Override
	public String toString() {
		return nr_quarto + ": " + this.getNome() + ", " + this.getEmail();
	}
	
	
	
}
