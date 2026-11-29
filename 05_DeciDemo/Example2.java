import java.util.Scanner;

class Example2 {
    public static void main(String[] args){
        Scanner kb= new Scanner(System.in);
        int a;
        System.out.print("Enter a number: ");
        a=kb.nextInt();
        if(a%2==0){
            System.out.println("The number is even.");
        } else {
            System.out.println("The number is odd.");
        }
        System.out.println("Hello, World!");
        kb.close();
    }
}