import java.util.Arrays;

class ArrayOperations {

    int[] arr;

    ArrayOperations(int[] arr) {
        this.arr = arr;
    }

    void reverse() {
        int n = arr.length;
        for (int i = 0; i < n / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[n - i - 1];
            arr[n - i - 1] = temp;
        }
        System.out.println("Reversed Array: " + Arrays.toString(arr));
    }

    void sort() {
        Arrays.sort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr));
    }

    void search(int key) {
        boolean found = false;
        for (int num : arr) {
            if (num == key) {
                found = true;
                break;
            }
        }
        if (found)
            System.out.println("Element " + key + " found.");
        else
            System.out.println("Element " + key + " not found.");
    }

    void average() {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        double avg = (double) sum / arr.length;
        System.out.println("Average: " + avg);
    }

    void max() {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        System.out.println("Maximum Element: " + max);
    }
}

class StringOperations {

    String str;

    StringOperations(String str) {
        this.str = str;
    }

    void reverse() {
        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        System.out.println("Reversed String: " + reversed);
    }

    void sort() {
        char[] chars = str.toCharArray();
        Arrays.sort(chars);
        System.out.println("Sorted String: " + new String(chars));
    }

    void search(char ch) {
        if (str.indexOf(ch) != -1)
            System.out.println("Character '" + ch + "' found.");
        else
            System.out.println("Character '" + ch + "' not found.");
    }
}


public class assque1 {
    public static void main(String[] args) {

        int[] numbers = {5, 2, 9, 1, 7};

        ArrayOperations obj = new ArrayOperations(numbers);

        obj.reverse();
        obj.sort();
        obj.search(9);
        obj.average();
        obj.max();

        System.out.println();

        StringOperations strObj = new StringOperations("hello");

        strObj.reverse();
        strObj.sort();
        strObj.search('e');
    }
}