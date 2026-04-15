public class MethodTypes {

    // 1. Without argument, without return
    void method1() {
        System.out.println("Axess Technology" );
    }


    void method2(int a, int b) {
        int sum = a + b;
        System.out.println(" Sum is: " + sum);
    }


    int method3() {
        int x = 10, y = 20;
        return x * y;
    }


    int method4(int a, int b) {
        return a / b;
    }

    public static void main(String[] args) {

        MethodTypes obj = new MethodTypes();


        obj.method1();


        obj.method2(5, 10);


        int result1 = obj.method3();
        System.out.println("Muliplication : " + result1);


        int result2 = obj.method4(14, 7);
        System.out.println("Division : " + result2);
    }
}
