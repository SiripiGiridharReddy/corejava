package com.dsa;

public class BubbleSort {
	public static void main(String[] args) {

		int num[]= {2,12,11,56,32,21,45};
		
		System.out.println("Before sorting==");	
		printArray(num);
		
//		implementBubbleSort(num);
		implementSelectionsort(num);
		System.out.println("After sorting==");
		printArray(num);
		
	}
	private static void implementSelectionsort(int[] num) {
		
		
	}
	private static void implementBubbleSort(int[] num) {
		int size=num.length;
		int temp=0;
		for (int i = 0; i < size; i++) {
			
			for (int j = 0; j <size-1; j++) {
				
				if(num[j]>num[j+1]) {
					temp=num[j];
					num[j]=num[j+1];
					num[j+1]=temp;
				}
			}
		}
		
	}
	public static void printArray(int[] arr) {
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
