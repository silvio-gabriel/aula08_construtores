package sem2.aula08;

public class ConstruConsulta {

	public static void main(String[] args) {
		Consulta consulta = new Consulta("20/03", "silvio", "dr jose");

		System.out.println("CONSULTA CONFIRMADA:");
		System.out.println("dia da consulta: " + consulta.getData());
		System.out.println("nome do paciente: " + consulta.getNomePac());
		System.out.println("medico responsável: " + consulta.getNomeDen());

	}

}
