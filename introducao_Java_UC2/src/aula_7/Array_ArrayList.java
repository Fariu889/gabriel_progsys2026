package aula_7;

public class Array_ArrayList {

	public static void main(String[] args) {
		String[] nomes = {"Gabriel", "Roberto", "Luís", "Thaís"};
		
		String listarnomes = "";
		
		for (int i = 0; i <nomes.length; i++) {
			listarnomes += nomes[i] + "\n";
			
		}
		System.out.println(listarnomes);

	}

}
