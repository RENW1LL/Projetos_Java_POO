package trab;

import java.io.*;
import javax.swing.*;

public class ClassePrincipal {
	public static void main (String[] args) throws IOException {
		
		ClasseMetodos m = new ClasseMetodos();
		Estatistica[] estatistica = new Estatistica[3];	
		
		int opc = 0;
		
		while (opc != 9) {
			
			opc = Integer.parseInt(JOptionPane.showInputDialog("Menu  Estatistica \nEstatisticas de Acidentes em 2025 \n"
					+ "1 - Cadastro Estatistica\n2 - Consulta por quantidade de acidentes\n3- Consulta por estatatisticas de acidentes\n"
					+ "4 - Acidentes acima da media das 10 cidades\n9 - Finaliza"));
			
			switch(opc) {
				case 1:
					m.FCadastraEstatistica(estatistica);
					break;
				case 2: 
					m.PQntAcidentes(estatistica);
					break;
					
				case 3: 
					m.PMaiorMenor(estatistica);
					break;
					
				case 4: 
					m.PAcima(estatistica);
					break; 
					
				case 9:
					JOptionPane.showMessageDialog(null, "FIM DO PROGRAMA!");
					break;
				default: 
					JOptionPane.showMessageDialog(null, "INSIRA UMA OPCAO VALIDA!");
				
			}
			
			
		}
	}
}
