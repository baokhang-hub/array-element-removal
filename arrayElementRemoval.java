import java.util.Scanner;

public class arrayElementRemoval {

    public static void main(String[] args) {
        int[] array = { 10, 4, 12, 7, 8, 6, 9, 3, 11, 5 };

        int x;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập phần tử muốn xóa: ");
        x = scanner.nextInt();

        System.out.println("Mảng trước khi xóa:");
        printArray(array);

        int indexDel = -1;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == x) {
                indexDel = i;
                break;
            }
        }

        if (indexDel == -1) {
            System.out.println(x + " không xuất hiện trong mảng.");
        } else {
            for (int i = indexDel; i < array.length - 1; i++) {
                array[i] = array[i + 1];
            }

            System.out.println("Mảng sau khi xóa phần tử " + x + ":");
            printArray(array, array.length - 1);
        }
    }

    private static void printArray(int[] array) {
        printArray(array, array.length);
    }

    private static void printArray(int[] array, int length) {
        for (int i = 0; i < length; i++) {
            System.out.print(array[i]);
            if (i < length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}
