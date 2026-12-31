package LogicBuilding.Day2;

import java.util.Scanner;

public class PrintNumbersFrom1toN {

    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);

        int num=scanner.nextInt();

        for (int i = 1; i <=num ; i++) {
            System.out.println(i);
        }

        scanner.close();
    }
}
