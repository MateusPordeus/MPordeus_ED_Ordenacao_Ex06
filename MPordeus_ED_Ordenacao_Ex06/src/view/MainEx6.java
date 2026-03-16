package view;

import controller.ControllerEx6;

public class MainEx6 {

	public static void main(String[] args) {
		ControllerEx6 c6 = new ControllerEx6();
		
		
		int vet1[] = new int [3000];
		int vet2[] = new int [3000];
		int vet3[] = new int [3000];
		
		for(int i = 0; i < vet1.length; i++) {
			vet1[i] = ((vet1.length - 1) - i);
			vet2[i] = ((vet2.length - 1) - i);
			vet3[i] = ((vet3.length - 1) - i);
		}
		
		/*
		System.out.print("Vetor: ");
		for(int i : vet3) {
			System.out.print(i+" ");
		}*/
		
		c6.FTempoBubble(vet1);
		c6.FTempoMerge(vet2);
		c6.FTempoQuick(vet3);
		

		
	}

}
