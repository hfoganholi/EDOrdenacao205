package view;
import java.util.Arrays;

import com.hfoganholi.ordenacao.QuickSort;

public class Principal {
	// Método auxiliar para imprimir o vetor de forma organizada.
    public static void imprimirVetor(String nome, int[] vetor) {
        System.out.println("\n--- " + nome + " ---");
        System.out.println(Arrays.toString(vetor));
/*        System.out.print("[ ");
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i]);
            if (i < vetor.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
*/
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// --- Vetores dos exercícios ---
		int[] meuVetor1 = {74, 20, 74, 87, 81, 16, 25, 99, 44, 58};
		int[] meuVetor2 = {44, 43, 42, 41, 40, 39, 38};
		int[] meuVetor3 = {31, 32, 33, 34, 99, 98, 97, 96};
		// int inicio = 0;
		// int fim = vetor.length - 1;
		// --- Testando vetor 1 com Quick Sort ---
		int[] meuVetor1ParaQuick = meuVetor1.clone(); // Cria outra cópia para o Quick Sort
		imprimirVetor("Vetor Inicial para Quick Sort", meuVetor1ParaQuick);
		QuickSort.ordenar(meuVetor1ParaQuick);
		imprimirVetor("Vetor Ordenado com Quick Sort", meuVetor1ParaQuick);
		        
		// --- Testando vetor 2 com Quick Sort ---
		int[] meuVetor2ParaQuick = meuVetor2.clone(); // Cria outra cópia para o Quick Sort
		imprimirVetor("Vetor Inicial para Quick Sort", meuVetor2ParaQuick);
		QuickSort.ordenar(meuVetor2ParaQuick);
		imprimirVetor("Vetor Ordenado com Quick Sort", meuVetor2ParaQuick);
		        
		// --- Testando vetor 3 com Quick Sort ---
		int[] meuVetor3ParaQuick = meuVetor3.clone(); // Cria outra cópia para o Quick Sort
		imprimirVetor("Vetor Inicial para Quick Sort", meuVetor3ParaQuick);
		QuickSort.ordenar(meuVetor3ParaQuick);
		imprimirVetor("Vetor Ordenado com Quick Sort", meuVetor3ParaQuick);
	}

}
