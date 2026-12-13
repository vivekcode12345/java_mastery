import java.util.Scanner; 
class Ternary {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        int num=kb.nextInt();
        String result = (num%2==0) ? "Even" : "Odd";
        System.out.println(result);
        kb.close();
    }
}
