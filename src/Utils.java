import java.util.Random;
public class Utils {
    public static int[] generateRandomArray(int size) {
        int[] arr = new int[size];
        Random rand = new Random();

        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(100) + 1; // values 1 to 100
        }

        return arr;
    }
}
