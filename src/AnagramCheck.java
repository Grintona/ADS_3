import java.util.Arrays;
import java.util.Scanner;
public class AnagramCheck {
    public static void  sortArray(char[] word, int low, int high) {
        if(low < high){
            int pivotIndex = partition(word,low,high);
            sortArray(word, low, pivotIndex -1);
            sortArray(word, pivotIndex + 1, high);
        }
    }

    private static int partition(char[] word, int low, int high){
        char pivot = word[low];
        int left = low + 1;
        int right = high;
        while(true) {
            while (left <= right && word[left] <= pivot) {
                left++;
            }
            while (right >= left && word[right] >= pivot) {
                right--;
            }
            if (right < left) {
                break;
            } else {
                char temp = word[left];
                word[left] = word[right];
                word[right] = temp;
            }
        }
            char temp = word[low];
            word[low] = word[right];
            word[right] = temp ;
            return right;
    }

    public static void checkAnagram(){
        Scanner sc = new Scanner(System.in);
        String firstWord = sc.nextLine();
        char[] firstChars = firstWord.toCharArray();
        String secondWord = sc.nextLine();
        char[] secondChars = secondWord.toCharArray();
        sortArray(firstChars,0, firstChars.length -1);
        sortArray(secondChars,0, secondChars.length -1);
        if (Arrays.equals(firstChars, secondChars)) {
            System.out.println("They are anagrams");
        } else{System.out.println("They aren't anagrams");}

    }

}
