package view;

import controller.ImpressoraController;
import controller.Fila;
import javax.swing.JOptionPane;

public class PrincipalImpressora {
    public static void main(String[] args) {
        ImpressoraController c = new ImpressoraController();
        Fila<String> fila = new Fila<>();
        int op = 0;
        while (op != 3) {
            op = Integer.parseInt(JOptionPane.showInputDialog("1 - Inserir documento\n2 - Imprimir\n3 - Sair"));
            switch (op) {
                case 1:
                    String doc = JOptionPane.showInputDialog("Digite (ID_PC;Nome_Arquivo):");
                    c.insereDocumento(fila, doc);
                    break;
                case 2:
                    try {
                        c.imprime(fila);
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, e.getMessage());
                    }
                    break;
            }
        }
    }
}
