// 27.12.26

import javax.swing.JOptionPane;

/**
 * JOption Pane
 */

public class index {
   public static void main(String[] args) {
   
      int opcao = -1;

      while (opcao != 0) {
         opcao = menu();

         switch (opcao) {
            case 1:
               int resultadoSoma = somar();
               JOptionPane.showMessageDialog(null, "Resultado da soma: " + resultadoSoma);
            break;

            case 2:
               int resultadoSub = subtrair();
               JOptionPane.showMessageDialog(null, "Resultado da subtração: " + resultadoSub);
            break;

            case 3:
               int resultadoMult = multiplicar();
               JOptionPane.showMessageDialog(null, "Resultado da multiplicação: " + resultadoMult);
            break;

            case 4:
               int resultadoDiv = dividir();
               JOptionPane.showMessageDialog(null, "Resultado da divisão: " + resultadoDiv);
            break;
         
            default:
               if (opcao != 0) {
                  JOptionPane.showMessageDialog(null, "Opção inválida!");
               }
            break;
         }
      }

      JOptionPane.showMessageDialog(null, "Calculadora encerrada!");
   }

   static int menu() {
      String menu = "";
      String entrada;

      menu += "-----------------------------\n";
      menu += "|                                    |\n";
      menu += "|     1 - Somar.             |\n";
      menu += "|     2 - Subtrair.          |\n";
      menu += "|     3 - Multiplicar.      |\n";
      menu += "|     4 - Dividir.             |\n";
      menu += "|     0 - Sair.                  |\n";
      menu += "|                                    |\n";
      menu += "-----------------------------\n"; 

      entrada = JOptionPane.showInputDialog(menu);

      if (entrada == null) {
         JOptionPane.showMessageDialog(null, "Operação cancelada");
      }

      return Integer.parseInt(entrada);
   }

   static int somar() {
      String entradaA, entradaB;
      int a, b;

      entradaA = JOptionPane.showInputDialog("Insira o valor do primeiro número:");
      if (entradaA == null) {
         JOptionPane.showMessageDialog(null, "Operação cancelada");
      }
         
      entradaB = JOptionPane.showInputDialog("Insira o valor do segundo número:");
      if (entradaB == null) {
         JOptionPane.showMessageDialog(null, "Operação cancelada");
      }

      a = Integer.parseInt(entradaA);
      b = Integer.parseInt(entradaB);

      return a + b;
   }

   static int subtrair() {
      String entradaA, entradaB;
      int a, b;

      entradaA = JOptionPane.showInputDialog("Insira o valor do primeiro número:");
      if (entradaA == null) {
         JOptionPane.showMessageDialog(null, "Operação cancelada");
      }

      entradaB = JOptionPane.showInputDialog("Insira o valor do segundo número:");
      if (entradaB == null) {
         JOptionPane.showMessageDialog(null, "Operação cancelada");
      }

      a = Integer.parseInt(entradaA);
      b = Integer.parseInt(entradaB);

      return a - b;
   }

   static int multiplicar() {
      String entradaA, entradaB;
      int a, b;

      entradaA = JOptionPane.showInputDialog("Insira o valor do primeiro número:");
      if (entradaA == null) {
         JOptionPane.showMessageDialog(null, "Operação cancelada");
      }

      entradaB = JOptionPane.showInputDialog("Insira o valor do segundo número:");
      if (entradaB == null) {
         JOptionPane.showMessageDialog(null, "Operação cancelada");
      }

      a = Integer.parseInt(entradaA);
      b = Integer.parseInt(entradaB);

      return a * b;
   }

   static int dividir() {
      String entradaA, entradaB;
      int a, b;

      entradaA = JOptionPane.showInputDialog("Insira o valor do primeiro número:");
      if (entradaA == null) {
         JOptionPane.showMessageDialog(null, "Operação cancelada");
      }

      a = Integer.parseInt(entradaA);
      
      do {
         entradaB = JOptionPane.showInputDialog("Insira o valor do segundo número:\n(O numero precisa ser diferente de 0)\n");
         if (entradaB == null) {
            JOptionPane.showMessageDialog(null, "Operação cancelada");
         }
         b = Integer.parseInt(entradaB);
      } while (b == 0);
      
      return a / b;
   }
}