package org.example.Lab01YT;
//for i foreach
public class Film13 {
    public static void main(String[] args) {
        int[] numbers = {10,20,30,40,50,60,70,80,90};
        int numbersL=numbers.length;

        for(int i = 0;i<=numbersL;i++){
            System.out.println(numbers[i]);
        }

        for(int i1=0, i2=10; i1<numbersL;i1++,i2--){
            System.out.println("indeks 1 "+i1);
            System.out.println("indeks 2 "+i2);
        }

        for(int number : numbers){
            System.out.println(number);
        }
    }
}
