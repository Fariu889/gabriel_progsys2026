package aula_8.P_O_O.Atividades.ATV5;

public class ContaBancaria {
	String titular, numeroConta, senha;
	double saldo;

	boolean exibirDados() {

	    if (numeroConta.isBlank() || senha.isBlank()) {
	        System.out.println("Número da conta ou senha não informados.");
	        return false;
	    }

	    if (numeroConta.length() == 6 && numeroConta.equals("899136")
	            && senha.length() == 4 && senha.equals("4411")) {

	        titular = "Gabriel";
	        saldo = 10000;
	        
	        System.out.printf("Bem - vindo\n");
	        System.out.println("Titular da conta: " + titular);
	        System.out.println("Número da conta: " + numeroConta);
	        System.out.printf("Saldo da conta: R$ %.2f%n", saldo);
	        return true;

	    } else if (numeroConta.length() == 6 && numeroConta.equals("111898")
	            && senha.length() == 4 && senha.equals("1118")) {

	        titular = "Paula";
	        saldo = 6000;
	        
	        System.out.printf("Bem - vindo\n");
	        System.out.println("Titular da conta: " + titular);
	        System.out.println("Número da conta: " + numeroConta);
	        System.out.printf("Saldo da conta: R$ %.2f%n", saldo);
	        return true;
	        
	    } else {
	        System.out.println("Conta ou senha inválida.");
	        return false;
	    }
	}

	void exibirMenu() {
		
	}
	void depositar(double valor) {
		if (valor < 0) {
			System.out.println("Valor inválido");

		} else {
			System.out.printf("O saldo anterior: R$ %.2f%n" , saldo);
			saldo += valor;
			System.out.printf("O saldo atual: R$ %.2f%n" , saldo);
		}
	}

	void sacar(double valor) {
		if (valor < 0 || valor > saldo) {
			System.out.println("Valor superior ao saldo");

		} else {
			System.out.printf("O saldo anterior: R$ %.2f%n" , saldo);
			saldo -= valor;
			System.out.printf("O saldo atual: R$ %.2f%n" , saldo);
		}
	}

	void consultarSaldo() {
		System.out.printf("Seu saldo é: R$ %.2f%n" , saldo);
		return;
	
	}

}