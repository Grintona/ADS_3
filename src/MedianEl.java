import java.util.Scanner;

public class MedianEl {
    public static int[] selectionSort(int[] array) {
        int size = array.length;
        for (int i = 0; i < size - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < size; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = array[i];
            array[i] = array[minIndex];
            array[minIndex] = temp;
        }
        return array;
    }
    public static void execute(){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        int []  arrSorted = selectionSort(arr);
        if (size % 2 == 0) {
            System.out.println((arrSorted[size / 2 - 1] + arrSorted[size / 2]) / 2.0);
        } else {
            System.out.println(arrSorted[size / 2]);
        }
    }
}
