/*
 * Exercicio de Recursividade, calculo do MDC de dois números
 * versao 1.0
 * 28/02/2026
 * Por Henrique Foganholi de Oliveira
 */


package view;
import controller.CalcularMDCController;
import javax.swing.JOptionPane;

public class Principal {
	public static void main(String[] args) {
		// Instanciamos o novo controller baseado em subtrações
		CalcularMDCController ctrl = new CalcularMDCController();
		
		int valor1, valor2;
		
		// O do-while garante que o valor introduzido é maior que zero
		do {
			valor1 = Integer.parseInt(JOptionPane.showInputDialog("Introduza o primeiro valor para o MDC (maior que zero): "));
		} while (valor1 <= 0);
		
		do {
			valor2 = Integer.parseInt(JOptionPane.showInputDialog("Introduza o segundo valor para o MDC (maior que zero): "));
		} while (valor2 <= 0);

		// Chamamos o método recursivo
		int mdc = ctrl.calcularMDC(valor1, valor2);
		
		// Exibimos o resultado no ecrã
		JOptionPane.showMessageDialog(null, "O MDC de " + valor1 + " e " + valor2 + " (calculado por subtrações) é: " + mdc);
	}
}

