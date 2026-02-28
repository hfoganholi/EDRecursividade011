/*
 * Exercicio de Recursividade, calculo do MDC de dois números
 * versao 1.0
 * 28/02/2026
 * Por Henrique Foganholi de Oliveira
 */

package controller;

public class CalcularMDCController {
	
	public CalcularMDCController() {
		super();
	}

	public int calcularMDC(int x, int y) {
		// Regra 3: Condição de parada (se forem iguais, achamos o MDC!)
		if (x == y) {
			return x;
		}
		// Regra 1: Se x for maior, chamamos a recursão subtraindo y de x
		else if (x > y) {
			return calcularMDC(x - y, y);
		}
		// Regra 2 (adaptada): Se y for maior que x, chamamos a recursão subtraindo x de y
		else {
			return calcularMDC(x, y - x);
		}
	}
}
