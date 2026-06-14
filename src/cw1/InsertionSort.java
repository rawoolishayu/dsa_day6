package cw1;

public class InsertionSort {

	public static void main(String[] args) {
		int array[] = {64, 25, 12, 22, 11};
		System.out.println("Array before insertion sort:");
		printArray(array);
		insertSort(array);
		System.out.println("Array after insertion sort:");
		printArray(array);
	}
	public static void printArray(int array[]) {
		for (int i = 0;i<array.length;i++) {
			System.out.print(array[i]+" ");
		}
		System.out.println();
	}
	public static void insertSort(int array[]) {
		for (int i = 1;i<array.length;i++) {
			System.out.println("Pass "+i+":");
			int key = array[i];
			int j = i-1;
			System.out.println("Comparing "+array[j]+" and "+key);
			while (j>=0) {
				if (array[j]>key) {
					System.out.println(array[j]+" > "+key);
					array[j+1] = array[j];
				}
				else {
					System.out.println(array[j]+" < "+key);
					break;
				}
				j--;
			}
			array[j+1] = key;
			System.out.println("Array after swap:");
			printArray(array);
		}
	}

}
