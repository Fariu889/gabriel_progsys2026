package aula_9.Desafios.Desafio4_Funcionario;

public class Funcionario_modelo {

	private String nome;
	private String cargo;
	private Double salario;
	private Double percentual;

	public Funcionario_modelo() {
	}

	public Funcionario_modelo(String nome, String cargo, double salario) {
		setNome(nome);
		setCargo(cargo);
		setSalario(salario);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if (nome != null && !nome.isBlank()) {
			this.nome = nome;
		}
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		if (cargo != null && !cargo.isBlank()) {
			this.cargo = cargo;
		}
	}

	public double getSalalario() {
		return salario;
	}

	public void setSalario(double salario) {
		if (salario >= 0) {
			this.salario = salario;
		}
	}

	public double getPercentual() {
		return percentual;
	}

	public void setPercentual(double bonus) {
		if (bonus >= 0 && this.percentual != null) {
			this.percentual = bonus;
		}
	}

	public void aplicarBonus(double bonus) {
		if (bonus <= 0) {
			System.out.println("Depósito não pode ser negativo");
		} else {
			this.percentual = bonus;

		}
	}

	public double exibirAumento() {
		return salario + (percentual * salario) / 100;
	}

	public void exibirDados() {
		System.out.println("Nome do funcionário: " + nome);
		System.out.println("Cargo do funcionário: " + cargo);
		System.out.printf("Salário do funcionário: R$ %.2f%n", salario);
		System.out.println("==========");
		if (percentual > 0 && percentual != null) {
			System.out.printf("Deposito atual: R$ %.2f%n", percentual);
			System.out.printf("Saldo atual: R$ %.2f%n", exibirAumento());
			System.out.println("==========");
		}

	}
}
