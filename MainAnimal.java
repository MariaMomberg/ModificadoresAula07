package aula7;

public class MainAnimal {
	public static void main(String[] args) {
		 
		 Animal gato = new Animal();
		 gato.setNome("Josh");
		 gato.setCor("Cinza");
		 gato.setTamanho("Médio");
		 gato.setPeso("5kg");
		 gato.setRaca("Siamês");
         System.out.println("Nome: " + gato.getNome());
         System.out.println("Cor: " + gato.getCor());
         System.out.println("Tamanho: " + gato.getTamanho());
         System.out.println("Peso: " + gato.getPeso());
         System.out.println("Raça: " + gato.getRaca());
 }
}

