package votacao;

import javax.swing.*;
import java.io.*;


public class Main {
	
	public static void main (String[] args) throws IOException{
		
		ClasseMetodos m = new ClasseMetodos();
	    Votacao[] votacao = new Votacao[300];
	    int[] vetorMaiorMenor = new int[10];
		int[] vetorVotosCandidatos = new int[300];
	    
	    
		int opc = 0;
		int aux = 0;
		
		
		while (opc != 9) {
			
			opc = Integer.parseInt(JOptionPane.showInputDialog("SISTEMA DE VOTACAO\n1 - CARREGAR SECAO/NUMERO CANDIDATO\n2 - CLASSIFICAR POR SECAO\n3 - "
					+ "GRAVAR REGISTROS\n4 - MOSTRAR INDICADORES\n9 - FINALIZAR"));
			
			      switch(opc) {
			case 1:
				m.FCadastraVotacao(votacao);
				break;
			case 2:
				m.FClassificaSecao(votacao);
				break;
			case 3:
				m.FGravaVotacao(votacao);
				break;
			case 4:
				while (aux != 9) {
					aux = Integer.parseInt(JOptionPane.showInputDialog("MOSTRAR INDICADORES\nESTATISTICAS DE VOTACAO EM 2021\n1 - QUANTIDADE DE ELEITORES POR SECAO\n2 - "
							+ "SECAO COM MAIOR E MENOR NUMERO DE ELEITORES\n3 - QUANTIDADE DE VOTOS POR CANDIDATO\n4 - 10 PRIMEIROS"
							+ "COLOCADOS(NRO CAD. E QNTD. VOTOS)\n9 - FINALIZAR CONSULTA"));
					switch (aux) {
					case 1:
						vetorMaiorMenor = m.EleitoresPorSecao(votacao);
						break;
					case 2: 
						m.MaiorEMenorSecao(vetorMaiorMenor);
						break;
					
					case 3:
						vetorVotosCandidatos = m.VotosPorCandidato(votacao);
						break;
						
					case 4:
						m.CandidatosMaisVotados(vetorVotosCandidatos, votacao);
						break;
						
					case 9:
						JOptionPane.showMessageDialog(null, "FIM DA CONSULTA!");
						break;
					default:
						JOptionPane.showMessageDialog(null, "SELECIONE UMA OPCAO VALIDA!");
						break;
					}	
				}
				break;
			case 9:
				JOptionPane.showMessageDialog(null, "FIM DO PROGRAMA!");
				break;
			default:
				JOptionPane.showMessageDialog(null, "SELECIONE UMA OPCAO VALIDA!");
				break;

			}
			
		}
		
	}

}
