import java.util.Scanner;
public class OptimalCapacity {
        public static int findCapacity(int[] arr, int days) {
            int size = arr.length;

            int left = 0;
            int right = 0;

            for (int i = 0; i < size; i++) {
                if (arr[i] > left) {
                    left = arr[i];
                }
                right += arr[i];
            }
            while (left < right) {
                int mid = (left + right) / 2;
                if (canShip(arr, days, mid)) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            return left;
        }
        public static boolean canShip(int[] arr, int days, int capacity) {
            int current = 0;
            int needDays = 1;
            for (int i = 0; i < arr.length; i++) {
                if (current + arr[i] > capacity) {
                    needDays++;
                    current = 0;
                }
                current += arr[i];
            }
            return needDays <= days;
        }

        public static void execute() {
            Scanner sc = new Scanner(System.in);
            int size = sc.nextInt();
            int[] arr = new int[size];
            for (int i = 0; i < size; i++) {
                arr[i] = sc.nextInt();
            }
            int days = sc.nextInt();
            System.out.println(findCapacity(arr, days));
        }
    }