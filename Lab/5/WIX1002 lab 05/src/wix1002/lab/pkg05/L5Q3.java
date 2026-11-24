package wix1002.lab.pkg05;
import java.util.Scanner;
import java.util.Random;
public class L5Q3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of employees: ");
        int n = scanner.nextInt();
        Random random = new Random();
        int[][] workingHours = new int[n][7];

        String columnformat = "%5d";
        String rowformat = "%5s";

        String [] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        System.out.printf(rowformat, "days|");
        for(String day : days){
            System.out.printf(rowformat, day);
        }

        System.out.println();
        for(int i = 0; i<n; i++){
            System.out.printf(rowformat, "Emp"+(i+1)+"|");
            for(int j = 0; j<7; j++){
                workingHours[i][j] = random.nextInt(9);
                System.out.printf(columnformat, workingHours[i][j]);
            }
            System.out.println();
        }
    }
}

