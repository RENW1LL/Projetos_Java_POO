package votacao;

import java.io.*;

import javax.swing.JOptionPane;

public class ClasseMetodos {
	
	static Votacao voto = new Votacao();
	
	public Votacao[] FCadastraVotacao(Votacao[] votacao) {
		for (int i = 0; i < votacao.length; i++) {
			
			voto.numeroCandidato = (int) (Math.random()*300) + 1;
			voto.numeroSecao = (int) (Math.random()*10) + 1;
			votacao[i] = new Votacao(voto.numeroSecao, voto.numeroCandidato);
		}
		JOptionPane.showMessageDialog(null, "CADASTRO REALIZADO COM SUCESSO!");
		
		return votacao;
	}
	
	public Votacao[] FClassificaSecao(Votacao[] votacao) {
		
		Votacao opx;
		
		for (int i = 0; i < votacao.length; i++) {
			for (int j = 0; j < votacao.length; j++) {
				if(votacao[j].numeroSecao > votacao[i].numeroSecao) {
					opx = votacao[i];
					votacao[i] = votacao[j];
					votacao[j] = opx;
				}
			}
		}
		JOptionPane.showMessageDialog(null, "CLASSIFICACAO REALIZADA COM SUCESSO!");
		return votacao;
	}
	
	
	public void FGravaVotacao(Votacao[] votacao) throws IOException{
		
		FileWriter escritor = new FileWriter("\\C:\\Users\\Public\\Desktop\\Votacao.txt");
		BufferedWriter grava= new BufferedWriter(escritor);
		
		for(int i = 0; i < votacao.length; i++) {
			
			grava.write(Integer.toString(votacao[i].numeroSecao));
			grava.write(";");
			grava.write(Integer.toString(votacao[i].numeroCandidato));
			grava.newLine();
		}
		grava.close();
		JOptionPane.showMessageDialog(null, "GRAVACAO FEITA COM SUCESSO!");	
	}
	
	public int[] EleitoresPorSecao(Votacao[] votacao) {
		
		int aux = 0;
		int[] vet = new int[10];
		
		
		for (int i = 1; i <= 10; i++) {
			int contador = 0;
			for (int j = 0; j < 300; j++) {
				if(votacao[j].numeroSecao == i) {
					contador++;
				}
			}
			vet[aux] = contador;
			aux += 1;
			System.out.println("NUMERO DE ELEITORES DA SECAO " + i + ": " + contador);
		}
			JOptionPane.showMessageDialog(null, "LISTA CONCLUIDA COM SUCESSO!");
			return vet;
	}
	
	public void MaiorEMenorSecao(int[] vet) {
		
		int secMaior = 0; 
		int secMenor = 0;
		int maior = -1;
		int menor = 9999;
			
		for (int i = 0; i < vet.length; i++) {
			if (maior < vet[i]) {
				maior = vet[i];
				secMaior = i + 1;
			}
			if(menor > vet[i]) {
				menor = vet[i];
				secMenor = i + 1;
			}
		}
		
		System.out.println("SECAO COM MAIOR NUMERO DE ELITORES: " + secMaior + " - " + maior);
		System.out.println("SECAO COM MENOR NUMERO DE ELEITORES: " + secMenor + " - " + menor);
		JOptionPane.showMessageDialog(null, "FIM!");	
	}
	
	public int[] VotosPorCandidato(Votacao[] votacao) {
		
		int[] vet = new int[300];
		int i;
		
		for(i = 0; i < votacao.length; i ++) {
			
			int contador = 0;
			
			for (int j = 0; j < votacao.length; j++) {
				if(votacao[j].numeroCandidato == i) {
					contador++;
				}
			}
			vet[i] = contador;
		}
		
		System.out.println("VOTOS POR CANDIDATO: ");
		for (i = 0; i < vet.length; i++) {
			System.out.println(votacao[i].numeroCandidato + " - " + vet[i] + " votos");	
		}	
		
		return vet;
	}
	
	public void CandidatosMaisVotados(int[] vet, Votacao[] votacao) {
		
		int i;

		int aux = 0;
		for (i = 0; i < vet.length; i++ ) {
			for (int j = 0; j < vet.length - 1; j++) {
				if (vet[j] > vet[j + 1]) {
					aux = vet[j];
					vet[j] = vet[j+1];
					vet[j+1] = aux;
				}
			}
		}
		System.out.println("LISTA DOS 10 CANDIDATOS MAIS VOTADOS: ");
		for (i = 289; i <= 299; i++) {
			System.out.println(votacao[i].numeroCandidato + " - " + vet[i]);
		}
		
	}
	

}
