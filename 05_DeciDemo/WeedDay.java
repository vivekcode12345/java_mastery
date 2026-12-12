import java.util.Scanner;

class WeedDay {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        int dayNum;
        System.out.print("Enter a number (1-7) to represent a day of the");
        dayNum=kb.nextInt();
        switch(dayNum){
            case 1-> System.out.println("Monday");
            case 2-> System.out.println("Tuesday");
            case 3-> System.out.println("Wednesday");
            case 4-> System.out.println("Thursday");
            case 5-> System.out.println("Friday");
            case 6-> System.out.println("Saturday");
            case 7-> System.out.println("Sunday");
            default-> System.out.println("Invalid input");
        }
        kb.close();
    }
    
}
