package org.example.Lab01YT;

import java.util.Arrays;
import java.util.ArrayList;
//tablice jednowym
public class Film11 {
    public static void main(String[] args) {


        int[] array1;
        int array2[];

        int[] array3 = new int[10];
        array3[0] = 5;
        array3[1] = 11;
        array3[2] = 12;
        array3[9] = 19;

        Arrays.sort(array3);

        System.out.println(Arrays.toString(array3));

        String[] array4 = {"5", "6", "7"};
        double[] array5 = new double[]{5, 6, 7};

        System.out.println(array4[0]);
        System.out.println(array4[1]);
        System.out.println(array4[2]);
        // System.out.println(array4[3]); // Błąd: ArrayIndexOutOfBoundsException

        int[][] array7 = {
                {1, 2, 3},
                {4, 5, 6}
        };

        System.out.println(array7[1][2]);

        ArrayList<Integer> arrayList1 = new ArrayList<>();
        arrayList1.add(1);
        arrayList1.add(2);
        arrayList1.add(3);

        arrayList1.remove(2);

        System.out.println(arrayList1.get(2));
    }
}
