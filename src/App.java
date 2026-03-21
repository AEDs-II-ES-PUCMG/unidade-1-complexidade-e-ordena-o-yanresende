import java.util.Arrays;
import java.util.Random;

public class App {
    static final int[] tamanhosTesteGrande =  { 31_250_000, 62_500_000, 125_000_000, 250_000_000, 500_000_000 };
    static final int[] tamanhosTesteMedio =   {     12_500,     25_000,      50_000,     100_000,     200_000 };
    static final int[] tamanhosTestePequeno = {          3,          6,          12,          24,          48 };
    static Random aleatorio = new Random();
    static long operacoes;
    static double nanoToMilli = 1.0/1_000_000;
    

    /**
     * Gerador de vetores aleatórios de tamanho pré-definido. 
     * @param tamanho Tamanho do vetor a ser criado.
     * @return Vetor com dados aleatórios, com valores entre 1 e (tamanho/2), desordenado.
     */
    static int[] gerarVetor(int tamanho){
        int[] vetor = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = aleatorio.nextInt(1, tamanho/2);
        }
        return vetor;        
    }

    /**
     * Gerador de vetores de objetos do tipo Integer aleatórios de tamanho pré-definido. 
     * @param tamanho Tamanho do vetor a ser criado.
     * @return Vetor de Objetos Integer com dados aleatórios, com valores entre 1 e (tamanho/2), desordenado.
     */
    static Integer[] gerarVetorObjetos(int tamanho) {
        Integer[] vetor = new Integer[tamanho];
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = aleatorio.nextInt(1, 10 * tamanho);
        }
        return vetor;
    }

    static void imprimirResultado(String nomeAlgoritmo, IOrdenador<Integer> ordenador) {
        System.out.printf(
            "%-12s | Comparacoes: %10d | Movimentacoes: %10d | Tempo (ms): %10.3f%n",
            nomeAlgoritmo,
            ordenador.getComparacoes(),
            ordenador.getMovimentacoes(),
            ordenador.getTempoOrdenacao()
        );
    }

    static void executarTesteParaTamanho(int tamanho) {
        Integer[] vetorBase = gerarVetorObjetos(tamanho);

        BubbleSort<Integer> bubbleSort = new BubbleSort<>();
        InsertionSort<Integer> insertionSort = new InsertionSort<>();
        SelectionSort<Integer> selectionSort = new SelectionSort<>();

        Integer[] ordenadoBubble = bubbleSort.ordenar(vetorBase);
        Integer[] ordenadoInsertion = insertionSort.ordenar(vetorBase);
        Integer[] ordenadoSelection = selectionSort.ordenar(vetorBase);

        boolean resultadosIguais = Arrays.equals(ordenadoBubble, ordenadoInsertion)
            && Arrays.equals(ordenadoBubble, ordenadoSelection);

        System.out.println("\nTamanho do vetor: " + tamanho);
        System.out.println("Mesma ordenacao final? " + resultadosIguais);
        imprimirResultado("BubbleSort", bubbleSort);
        imprimirResultado("Insertion", insertionSort);
        imprimirResultado("Selection", selectionSort);
    }


    public static void main(String[] args) {
        System.out.println("Comparativo de desempenho dos algoritmos de ordenacao:\n");

        int[] tamanhosComparacao = { 3, 6, 12, 24, 48, 100, 500, 1_000, 2_000 };

        for (int tamanho : tamanhosComparacao) {
            executarTesteParaTamanho(tamanho);
        }
    }
}
