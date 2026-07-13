package aula_8.P_O_O.Atividades.ATV5.This;

public class CB_Modelo {
	private String titular;
	private String numeroConta;
	private Double saldo;
	private Double deposito = 0.0;
	private Double saque;
	
	public CB_Modelo() {}
	
	public CB_Modelo(String titular, String numeroconta, double saldo) {
		setTitular(titular);
		setNumeroConta(numeroconta);
		setSaldo(saldo);
	}
	public String getTitular(){
		return titular;
	}
	
	public void setTitular(String titular) {
		if (titular != null && !titular.isBlank()) {
			this.titular = titular;
		}
	}
	public String getNumeroConta(){
		return numeroConta;
	}
	
	public void setNumeroConta(String numeroconta) {
		if (numeroconta != null && !numeroconta.isBlank()) {
			this.numeroConta = numeroconta;
		}
	}
	public double getSaldo(){
		return saldo;
	}
	
	public void setSaldo(double saldo) {
		if (saldo >= 0) {
			this.saldo = saldo;
		}
	}
	public double getDeposito(){
		return deposito;
	}
	
	public void setDeposito(double deposito) {
		if (deposito >= 0 && this.deposito != null) {
			this.deposito = deposito;
		}
	}
	public double getSaque(){
		return saque;
	}
	
	public void setSaque(double saque) {
		if (saque >= 0 && this.saque != null) {
			this.saque = saque;
		}
	}
	
	
	public void depositar(double deposito) {
		if (deposito <=0) {
			System.out.println("Depósito não pode ser negativo");
		}else {
		this.deposito = deposito;
		
		}
	}
	public double exibirSaldo() {
		return saldo + deposito;
	}
	
	public void sacar(double saque) {
		if (saque <=0) {
			System.out.println("Depósito não pode ser negativo");
		}else {
			this.saque = saque;
			
		}
	}
	public double exibirSaque() {
		return saldo - saque;
	}
	

	public void exibirDados() {
		System.out.println("Titular da conta: " + titular);
		System.out.println("Número da conta e tipo: " + numeroConta);
		System.out.printf("Saldo da conta: R$ %.2f%n" , saldo);
		System.out.println("==========");
		if (deposito > 0 && deposito != null) {
		System.out.printf("Deposito atual: R$ %.2f%n" , deposito);
		System.out.printf("Saldo atual: R$ %.2f%n" , exibirSaldo());
		System.out.println("==========");
		}
		
		if (saque > 0 && saque != null) {
			System.out.printf("Saque atual: R$ %.2f%n" , saque);
			System.out.printf("Saldo atual: R$ %.2f%n" , exibirSaque());
			System.out.println("==========");
		}
		
	}
}
