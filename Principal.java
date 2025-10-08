package Atividade08do10de25;

public class Principal {
	
	public static void main(String[] args) {
		
		Funcionario funcionario = new Funcionario ("Roberta", "23844", 2500 , "(15) 99758-3478", "Jardim Fogaça, nº 245 ,Bairro Vila Verde, Porto Alegre - RS", "25/03/2000" );
		System.out.println("Funcionário");
		System.out.println("Nome: " + funcionario.getNome());
		System.out.println("Matrícula" + funcionario.getMatricula());
		System.out.println("Salário: " + funcionario.getSalario());
		System.out.println("Telefone: " + funcionario.getTelefone());
		System.out.println("Endereço: " + funcionario.getEndereco());
		System.out.println("Data de nascimento: " + funcionario.getDataNascimento());
		
		System.out.println(" ");
		
		Administrador administrador = new Administrador ("Henrique", "123456", 7500, "(11) 99758-2489", "Rua das Palmeiras, nº 127, Bairro Jardim Aurora - SP", "18/09/1990", 1002 );
		System.out.println("Administrador");
		System.out.println("Nome: " + administrador.getNome());
		System.out.println("Matricula: " + administrador.getMatricula());
		System.out.println("Salário: " + administrador.getSalario());
		System.out.println("Telefone: " + administrador.getTelefone());
		System.out.println("Endereço" + administrador.getEndereco());
		System.out.println("Data de nascimento: " + administrador.getDataNascimento());
		System.out.println("Cra: " + administrador.getCra());
		
		System.out.println(" ");
		
		Engenheiro engenheiro = new Engenheiro ("Giovana", "758492", 10000, "(31) 99754-3479", "Avenida das Acácias, nº 980, Bairro Centro, Belo Horizonte - MG", "05/12/1995", 1003 );
		System.out.println("Engenheiro");
		System.out.println("Nome: " + engenheiro.getNome());
		System.out.println("Matricula: " + engenheiro.getMatricula());
		System.out.println("Salário: " + engenheiro.getSalario());
		System.out.println("Telefone: " + engenheiro.getTelefone());
		System.out.println("Endereço" + engenheiro.getEndereco());
		System.out.println("Data de nascimento: " + engenheiro.getDataNascimento());
		System.out.println("Cra: " + engenheiro.getNumCrea());
		
		System.out.println(" ");
		
		Medico medico = new Medico ("Marco", "348795", 25000, "(41) 99724-4578", "Rua Monte das Oliveiras, nº 56, Bairro Jardim das Flores, Curitiba - PR", "19/04/2000", 1004 );
		System.out.println("Médico");
		System.out.println("Nome: " + medico.getNome());
		System.out.println("Matricula: " + medico.getMatricula());
		System.out.println("Salário: " + medico.getSalario());
		System.out.println("Telefone: " + medico.getTelefone());
		System.out.println("Endereço" + medico.getEndereco());
		System.out.println("Data de nascimento: " + medico.getDataNascimento());
		System.out.println("Cra: " + medico.getCrm());
	}

}