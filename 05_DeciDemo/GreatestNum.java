import java.util.Scanner;

class GreatestNum {
    public static void main(String[] args) {
       Scanner kb= new Scanner(System.in);
       int a,b,c;
        System.out.print("Enter first number: ");
        a=kb.nextInt();
        System.out.print("Enter second number: ");
        b=kb.nextInt();
        System.out.print("Enter third number: ");
        c=kb.nextInt();

        if(a>b && a>c){
            System.out.println("The greatest number is: " + a);
        } else if(b>a && b>c){
            System.out.println("The greatest number is: " + b);
        } else {
            System.out.println("The greatest number is: " + c);
        }
        kb.close();
    }
}