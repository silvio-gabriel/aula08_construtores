package sem2.aula08;

public class Consulta {
	private String data;
	private String nomePac;
	private String nomeDen;
	
	public Consulta() {
		data = "nao informado";
		nomePac= "nao informado";
		nomeDen= "nao informado";	
	}
	
	public Consulta(String data, String nomePac, String nomeDen) {
		this.data = data;
		this.nomePac = nomePac;
		this.nomeDen = nomeDen;
	}
	
	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}
	
	
	public String getNomePac() {
		return nomePac;
	}
	public void setNomePac(String nomePac) {
		this.nomePac = nomePac;
	}
	
	public String getNomeDen() {
		return nomeDen;
	}
	public void setNomeDen(String nomeDen) {
		this.nomeDen = nomeDen;
	}
	
}
