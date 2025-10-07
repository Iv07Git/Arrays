import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1 и 2");
        int[] weight = new int[12];
        weight[0] = 1;
        weight[1] = 2;
        weight[2] = 3;
        for (int a = 0; a < weight.length; a++) {
            if (a > 0) {
                System.out.print(", ");
            }
            System.out.print(weight[a]);
        }
        System.out.println();
        float[] two = {1.57f, 7.654f, 9.986f};
        for (int b = 0; b < two.length; b++) {
            if (b > 0) {
                System.out.print(", ");
            }
            System.out.print(two[b]);
        }
        System.out.println();
        String[] name = {"Маша", "Саша", "Катя"};
        for (int i = 0; i < name.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(name[i]);
        }
        System.out.println();
        System.out.println("Задача 3");
        int[] weight3 = new int[12];
        weight3[0] = 1;
        weight3[1] = 2;
        weight3[2] = 3;
        for (int d = weight3.length - 1; d >= 0; d--) {
            if (d < weight3.length - 1) {
                System.out.print(", ");
            }
            System.out.print(weight3[d]);
        }
            System.out.println();
        double[] two3 = {1.57, 7.654, 9.986};
        for (int c = two3.length - 1; c >= 0; c--) {
            if (c < two3.length - 1) {
                System.out.print(", ");
            }
            System.out.print(two3[c]);
        }
        System.out.println();
        System.out.println("Задача 4");
        int [] arr = {1, 2, 3};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 1) {
                arr [i] += 1;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}