import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int array[] = { 1, 2, 3, 4, 5, 7, 4, 2, 6, 8, 200, 11, 44, 55, 3, 2, 0 };
        System.out.println("Array before deletion: " + Arrays.toString(array));

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the index of element you want to delete: ");
        int index = scanner.nextInt();
        if (index < 0 || index >= array.length) {
            System.out.print("Invalid index");
            scanner.close();
            return;
        }

        for (int i = index; i < array.length - 1; i++) {
            array[i] = array[i + 1];
        }

        System.out.print("Array after deletion: " + Arrays.toString(array));

        scanner.close();
    }
}
