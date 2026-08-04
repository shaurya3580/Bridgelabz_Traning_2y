package Methods;

public class Calculator {
    public static int add(int a, int b){
        return  a+b;

    }
    public static int sub(int a, int b){
        return a-b;
    }
    public static int mul(int a, int b){
        return a*b; }
    public static void main(String[] args){
        int a=20;
        int b= 30;
        System.out.println("Addition-"+add(a,b));
        System.out.println("subtration-"+sub(a,b));
        System.out.println("multiple-"+mul(a,b));
    }
}


