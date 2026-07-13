package aula_8.P_O_O.Atividades.ATV5.This;

public class CB_TESTE {

	public static void main(String[] args) {
		CB_Modelo contaGabriel = new CB_Modelo("Gabriel", "1118 - Conta Poupança", 1500.00);
		CB_Modelo contaPaula = new CB_Modelo("Paula", "4411 - Conta Corrente", 1000.00);
		
		//contaGabriel.depositar(200);
		contaGabriel.sacar(1000);
		contaGabriel.exibirDados();
		
		
		
		//contaPaula.depositar(900);
		contaPaula.sacar(200);
		contaPaula.exibirDados();
		
	
	}

}
