package ru.kulchub;

public class Main {

    public static int a = 8;
    public static int b = 5;
    public static double c = 2.5;


    public static void main(String[] args) {
        System.out.println("================");
        System.out.println("арифметические операции ( + , -, * , /) ");
        System.out.println("над двумя примитивами типа int  a=8 и b=5");
        System.out.println("Операция a+b= " + (a + b));
        System.out.println("Операция a-b= " + (a - b));
        System.out.println("Операция a*b= " + (a * b));
        System.out.println("Операция a-b= " + (a / b));
        System.out.println("================");
        System.out.println("арифметические операции ( + , -, * , /) ");
        System.out.println("над int и double в одном выражении a=8 и c=2.5");
        System.out.println("Операция a+c= " + (a + c));
        System.out.println("Операция a-c= " + (a - c));
        System.out.println("Операция a*c= " + (a * c));
        System.out.println("Операция a-c= " + (a / c));
        System.out.println("================");
        System.out.println("применить несколько логических операций ( < , >, >=, <= )");
        System.out.println(" a=8, b=5 и c=2.5");
        System.out.println("a>b= " + (a > b));
        System.out.println("a<b= " + (a < b));
        System.out.println("a>=b= " + (a >= b));
        System.out.println("a<=b= " + (a <= b));

        // Для float
        System.out.println("================");
        System.out.println("граничные значения float");
        System.out.println("Float MIN: " + Float.MIN_VALUE);
        System.out.println("Float MAX: " + Float.MAX_VALUE);

        // Для double
        System.out.println("граничные значения double");
        System.out.println("Double MIN: " + Double.MIN_VALUE);
        System.out.println("Double MAX: " + Double.MAX_VALUE);

        System.out.println("================");
        System.out.println("получить переполнение при арифметической операции");
        float z = Float.MAX_VALUE * 2;
        System.out.println(z);
        float z2 = -Float.MAX_VALUE * 2;
        System.out.println(z2);
        double x = Double.MAX_VALUE * 2;
        System.out.println(x);
        double y = -Double.MAX_VALUE * 2;
        System.out.println(y);


    }
}