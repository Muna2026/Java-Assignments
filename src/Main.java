
//Assignment part_1
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a character: ");
        char ch = sc.next().charAt(0);
        System.out.println("ASCII value of Character: " + ch+"'is: " + (int) ch);

        System.out.println("Enter an integer (0-127): ");
        int num = sc.nextInt();
        System.out.println("Character for ASCII value  " + num +"is:" +(char) num);



        //Assignment part_2
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Your Monthly Salary (as String): ");
        String  salary_str = input.nextLine();
        double salary =Double.parseDouble(salary_str);

        System.out.println();
        System.out.println("Enter Your Years of Experience (as String): ");
        String  years_str = input.nextLine();
        int years =Integer.parseInt(years_str);

        System.out.println(" Your salary is: "+ salary+ "$");
        System.out.println(" Your Years of Experienceis: "+ years +"Years");

    }

}

