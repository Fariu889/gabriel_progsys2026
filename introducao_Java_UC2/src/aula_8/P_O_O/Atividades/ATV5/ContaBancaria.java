package aula_8.P_O_O.Atividades.ATV5;

public class ContaBancaria {
	String titular, numeroConta, senha;
	double saldo;

	void exibirDados() {
		if(numeroConta.length() == 6 && numeroConta.equals("899136") && senha.length() == 4 && senha.equals("4411")) {
			titular = "Gabriel";
			saldo = 10000;
			
			System.out.println("Titular da conta: " + titular);
			System.out.println("Número da conta: " + numeroConta);
			System.out.printf("Saldo da conta: R$ %.2f%n" + saldo);
		
		}else if(numeroConta.length() == 6 && numeroConta.equals("111898") && senha.length() == 4 && senha.equals("1118")){
			
			titular = "Paula";
			saldo = 6000;
				System.out.println("Titular da conta: " + titular);
				System.out.println("Número da conta: " + numeroConta);
				System.out.printf("Saldo da conta: R$ %.2f%n" + saldo);
	}else {}
		}

	void depositar(double valor) {
		if (valor < 0) {
			System.out.println("Valor indenfinido estoque");

		} else {
			System.out.printf("O saldo anterior: R$ %.2f%n" + saldo);
			saldo += valor;
			System.out.printf("O saldo atual: R$ %.2f%n" + saldo);
		}
	}

	void sacar(double valor) {
		if (valor < 0 || valor > saldo) {
			System.out.println("Valor indenfinido estoque");

		} else {
			System.out.printf("O saldo anterior: R$ %.2f%n" + saldo);
			saldo -= valor;
			System.out.printf("O saldo atual: R$ %.2f%n" + saldo);
		}
	}

	double consultarSaldo() {
		return saldo;
	}

}