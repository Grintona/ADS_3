import java.util.Scanner;

public class KthSmallest {

    public static int[] bubbleSort(int[] array){
        int size = array.length;

        for (int i = 0; i < size; i++){
            boolean swapped = false;

            for (int j = 0; j < size - i - 1; j++){
                if (array[j] > array[j + 1]){
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped){
                break;
            }
        }

        return array;
    }

    public static int kthElement(int[] array, int kth){
        return array[kth -1];
    }

    public static void execute(){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        int kth = sc.nextInt();
        System.out.println(kthElement(bubbleSort(arr), kth));
    }

}
