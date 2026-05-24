package org.example.Lab01YT;

public class Film6 {
    public static void main(String[] args) {
        Integer aVar = 123;
        System.out.println("A = " + aVar);
        Integer bVar = 123;
        System.out.println("B = " + bVar);
        Integer cVar = 123;
        System.out.println("C = " + cVar);
        Integer dVar = 123;
        System.out.println("D = " + dVar);

        System.out.println("a == c " + (aVar==cVar));
        System.out.println("a equals c " + (aVar.equals(cVar)));


        String s1="Kot";
        System.out.println("s1: " + s1);
        String s2 = "Kot";
        System.out.println("s2: " + s2);
        String s3 = new String("Kot");
        System.out.println("s3: " + s3);
        System.out.println("s1 == s3: " + (s1==s3));
        System.out.println("s1 equals s3: " + (s1.equals(s3)));
    }
}
