package eleicao;

public class Votacao1 {
	int secao;
	int codCandidato;
	int numEleitor;
	
	Votacao1() {
		this(0, 0, 0);	
	}
	
	Votacao1(int secao, int codCandidato, int numEleitor) {
		
		this.codCandidato = codCandidato;
		this.secao = secao;
		this.numEleitor = numEleitor;
	}
	
}
