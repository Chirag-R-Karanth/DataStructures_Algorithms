import java.util.Arrays;

public class insertion_sort {

    public static void main(String args[]) {
        sorting obj = new sorting();
        int a[] = { 1, 2, 5, 3, 4, 9, 6, 8, 7 };
        //obj.sort(a);
        System.out.println(Arrays.toString(obj.sort(a)));
        // Print final result
        //for (int x : a) System.out.print(x + " ");
    }
}

class sorting {

    public int[] sort(int a[]) {
        // Start from the second element (index 1)
        for (int i = 1; i < a.length; i++) {
            int j = i;
            // Compare the current element with the one before it
            while (j > 0 && a[j - 1] > a[j]) {
                // Standard Swap
                int temp = a[j];
                a[j] = a[j - 1];
                a[j - 1] = temp;

                j--; // Move backward
            }
        }
        return a;
    }
}
