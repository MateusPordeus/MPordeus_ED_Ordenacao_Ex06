package controller;

import biblioteca.bubblesort.mpordeus.Operacoes;
import biblioteca.mergesort.mpordeus.OperacoesMerge;
import biblioteca.quicksort.mpordeus.OperacoesQuick;

public class ControllerEx6 {

	public ControllerEx6() {
		super();
	}
	
	public void FTempoBubble(int vet[]) {
		Operacoes OpBubble = new Operacoes();
				
		double tempoInicial = System.nanoTime();
		OpBubble.FBubbleSort(vet);
		double tempoFinal = System.nanoTime();
		double tempoTotal = (tempoFinal-tempoInicial);
		tempoTotal = tempoTotal / Math.pow(10, 9);
		
		System.out.println("Tempo por Bubble Sort: "+tempoTotal+"s");

	}
	
	public void FTempoMerge(int vet[]) {
		OperacoesMerge OpMerge = new OperacoesMerge();
		
		double tempoInicial = System.nanoTime();
		OpMerge.FMergeSort(vet, 0, vet.length - 1);
		double tempoFinal = System.nanoTime();
		double tempoTotal = ((tempoFinal-tempoInicial) / Math.pow(10, 9));
		
		System.out.println("Tempo por Merge Sort: "+tempoTotal+"s");
		
	}
	
	public void FTempoQuick(int vet[]) {
		OperacoesQuick OpQuick = new OperacoesQuick();
		
		double tempoInicial = System.nanoTime();
		OpQuick.FQuickSort(vet, 0, vet.length - 1);
		double tempoFinal = System.nanoTime();
		double tempoTotal = ((tempoFinal-tempoInicial) / Math.pow(10, 9));
		
		
		System.out.println("Tempo por Quick Sort: "+tempoTotal+"s");
		
	}
	

}
