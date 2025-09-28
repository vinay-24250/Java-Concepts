package Common;

public class Sorting {

    public static void selectionSort(int a[]) {

        int n = a.length;
        for (int i = 0; i < n; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                if (a[min] > a[j]) {
                    min = j;
                }
            }

            if (min != i) {
                int temp = a[i];
                a[i] = a[min];
                a[min] = temp;
            }
        }
    }
    //  0      1 2 3 4
    //  2  ,   3,4,7,1

    public static void insertionSort(int a[]) {

        for (int i = 1; i < a.length; i++) {
            int current = a[i];
            int j = i - 1;

            while (j >= 0 && a[j] > current) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = current;
        }
    }

    public static void main(String[] args) {
        int arr[] = {7, 3, 4, 1, 2};
        insertionSort(arr);

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

}
