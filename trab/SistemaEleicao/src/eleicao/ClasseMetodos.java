package eleicao;

import javax.swing.*;
import java.io.*;

public class ClasseMetodos {

	public void CadastrarEleitores () {

		CadastroEleitor[] cadastro = new CadastroEleitor[10];
		
		for (int i = 0; i < cadastro.length; i++) {
			
			cadastro[i].nomeEleitor = JOptionPane.showInputDialog("Insira a secao do Eleitor");
			
			for (int j = 0; j < 6; j++) {
				
				
			}
			
			cadastro[i].nomeEleitor = JOptionPane.showInputDialog("Insira o nome do Eleitor");
			cadastro[i].nomeEleitor = JOptionPane.showInputDialog("Insira o numero do Eleitor");
		}
		
		
	}
	
	
	
	
	
	
}
