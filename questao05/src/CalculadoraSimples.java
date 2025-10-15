import javax.swing.JOptionPane;

public class CalculadoraSimples {
    public static void main(String[] args) {
        try {
            String n1 = JOptionPane.showInputDialog("Digite o número: ");
            String n2 = JOptionPane.showInputDialog("Digite o outro número: ");

            double num1 = Double.parseDouble(n1);
            double num2 = Double.parseDouble(n2);

            String operacao = JOptionPane.showInputDialog("Digite a operação que deseja (+, -, *, /): ");
            
            double resultado = 0; 

            if (operacao.equals("+")) {
                resultado = num1 + num2;
            } else if (operacao.equals("-")) {
                resultado = num1 - num2;
            } else if (operacao.equals("*")) {
                resultado = num1 * num2;
            } else if (operacao.equals("/")) {
                if (num2 == 0) {
                    JOptionPane.showMessageDialog(null, "Erro: divisão por zero!");
                    return;
                } 
                resultado = num1 / num2;
            } else {
                    JOptionPane.showMessageDialog(null, "Operação inválida!");
                    return;
                }
                JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Erro: digite apenas números válidos!");
        }
    }
}