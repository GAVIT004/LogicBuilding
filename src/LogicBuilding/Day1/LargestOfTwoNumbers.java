package LogicBuilding.Day1;

import java.util.Scanner;

public class LargestOfTwoNumbers {

    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);

        int num1= scanner.nextInt();
        int num2= scanner.nextInt();

        if (num1>num2){
            System.out.println(num1);
        } else if (num1<num2) {
            System.out.println(num2);
        }else {
            System.out.println("Both numbers are equal");
        }

        scanner.close();
    }
}
