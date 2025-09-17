package aula7;

public class MainEndereco {
	public static void main(String[] args) {
		Estado PR = new Estado();
		PR.setNome("Paraná");
		PR.setSigla("PR");

		Cidade curitiba = new Cidade();
		curitiba.setNome("Curitiba");
		curitiba.setEstado(PR);

		Endereco endereco = new Endereco();
		endereco.setRua("Rua Serra de Bragança");
		endereco.setNumero(566);
		endereco.setBairro("Vila Gomes Cardim");
		endereco.setCep("03318000");
		endereco.setCidade(curitiba);
		System.out.println("Endereço: " + endereco.getRua() + " - " + endereco.getNumero());
		System.out.println("Bairro: " + endereco.getBairro());
		System.out.println("CEP: " + endereco.getCep());
		System.out.println("Cidade: " + endereco.getCidade().getNome());
		System.out.println("Estado: " + endereco.getCidade().getEstado().getNome() + " ("
		       + endereco.getCidade().getEstado().getSigla() + ")");

	}
}
