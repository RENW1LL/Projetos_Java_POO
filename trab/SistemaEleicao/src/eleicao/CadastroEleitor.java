package eleicao;

public class CadastroEleitor {
	
	int secao;
	String nomeEleitor;
	int numEleitor;
	
	CadastroEleitor() {
		this(0, "", 0);	
	}
	
	CadastroEleitor(int secao, String nomeEleitor, int numEleitor) {
		this.secao = secao;
		this.nomeEleitor = nomeEleitor;
		this.numEleitor = numEleitor;
	}

}
