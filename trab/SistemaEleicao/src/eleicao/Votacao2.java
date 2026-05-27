package eleicao;

public class Votacao2 {

	int secao;
	int codCandidato;
	int numEleitor;
	
	Votacao2() {
		this(0, 0, 0);	
	}
	
	Votacao2(int secao, int codCandidato, int numEleitor) {
		this.codCandidato = codCandidato;
		this.secao = secao;
		this.numEleitor = numEleitor;
	}
}
