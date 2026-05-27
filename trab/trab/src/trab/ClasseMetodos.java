package trab;


import java.io.*;
import javax.swing.*;

public class ClasseMetodos {
	
	public Estatistica[] FCadastraEstatistica(Estatistica[] estatistica) throws IOException {
		
		int i;
		FileWriter escritor = new FileWriter("C:\\Users\\Public\\Desktop\\Estatisticas.txt");
		BufferedWriter gravar = new BufferedWriter(escritor);
		
		for (i = 0; i < estatistica.length; i++) {
			estatistica[i] = new Estatistica(0, "", 0);			
		}
		
		for(i = 0; i < 3;i++) {
			estatistica[i].nomeCidade = JOptionPane.showInputDialog("Digite o nome da cidade");
			gravar.write(estatistica[i].nomeCidade);
			gravar.newLine();
			
			estatistica[i].codigoCidade = Integer.parseInt(JOptionPane.showInputDialog("Digite o codigo da cidade"));
			gravar.write(Integer.toString(estatistica[i].codigoCidade));
			gravar.newLine();
			
			estatistica[i].qntdAcidentes = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de acidentes"));
			gravar.write(Integer.toString(estatistica[i].qntdAcidentes));
			gravar.newLine();
		}

		
		JOptionPane.showMessageDialog(null, "GRAVACAO FEITA COM SUCESSO!");
		gravar.close();		
		
		return estatistica;
		
	}
	
	public void PQntAcidentes(Estatistica[] estatistica) {
		
		System.out.println("Lista das cidades com mais de 100 acidentes e menos de 500:");
		
		for (int i = 0; i < estatistica.length; i++) {
			if (estatistica[i].qntdAcidentes >  100 && estatistica[i].qntdAcidentes < 500 ) {
				System.out.println(estatistica[i].nomeCidade);
			}
		}
		
		JOptionPane.showMessageDialog(null, "LISTA CONCLUIDA COM SUCESSO!");
	}
	
	
	public void PMaiorMenor(Estatistica[] estatistica) {
		
		String cidadeMaior = "";
		String cidadeMenor = "";
		int maior = -100000;
		int menor = 100000000;
		
		for (int i = 0; i < estatistica.length; i++) {
			if (estatistica[i].qntdAcidentes > maior) {
				cidadeMaior = estatistica[i].nomeCidade;
				maior = estatistica[i].qntdAcidentes;
			}
			else if (estatistica[i].qntdAcidentes < menor) {
				cidadeMenor = estatistica[i].nomeCidade;
				menor = estatistica[i].qntdAcidentes;
			}
		}
		
		JOptionPane.showMessageDialog(null, "SEGUE LISTA DAS CIDADES COM MAIOR E MENOR INDICES DE ACIDENTES: ");
		
		System.out.println("CIDADE COM MAIOR INDICE DE ACIDENTES:\n " + cidadeMaior + " - " + maior );
		System.out.println("CIDADE COM MENOR INDICE DE ACIDENTES:\n " + cidadeMenor + " - " + menor);
		
	}
	
	public void PAcima (Estatistica[] estatistica) {
		
		int i;
		double media = 0;
		
		for (i = 0; i < estatistica.length; i++) {
			
			media = estatistica[i].qntdAcidentes;
		}
		
		media = media / estatistica.length;
		
		JOptionPane.showMessageDialog(null,"SEGUE A LISTA DAS CIDADES  COM ACIDENTES ACIMA DA MEDIA: ");
		System.out.println("MEDIA: " + media);
		
		for (i = 0; i < estatistica.length; i++) {
			if (estatistica[i].qntdAcidentes > media) {
				System.out.println(estatistica[i].nomeCidade + " - " + estatistica[i].qntdAcidentes);
			}
		}
		JOptionPane.showMessageDialog(null, "LISTA CONCLUIDA COM SUCESSO!");	
		
	}
	
}
