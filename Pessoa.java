package sem2.aula08;

public class Pessoa {
	private String nome;
	private int idade;

//conteudo padrao é criado mesmo que nao explicitado
	
	public Pessoa() {
		nome = "nao informado";
		idade = 0;
	}
	public Pessoa(String nome, int idade) {
		this.nome = nome;
		this.idade = idade;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

}
