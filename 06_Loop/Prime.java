import java.util.Scanner;

class Prime {
    public static void main(String[] args) {
        int n,i;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        n = sc.nextInt();
        for(i=2;i<=n/2;i++)
        {
            if(n%i==0)
            {
                System.out.println(n+" is not a prime number");
                break;
            }
        }
        if(i==n)
        {
            System.out.println(n+" is a prime number");
        }
        sc.close();
    }

}