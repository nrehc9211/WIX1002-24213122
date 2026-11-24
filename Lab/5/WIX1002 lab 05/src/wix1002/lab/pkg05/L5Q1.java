/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package wix1002.lab.pkg05;

/**
 *
 * @author User
 */
import java.util.Scanner;
import java.util.Random;
public class L5Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random r = new Random();
        System.out.println("Enter n student:");
        int n = input.nextInt();
        int[] scores = new int[n];
        int sum=0, high = Integer.MIN_VALUE, low = Integer.MAX_VALUE;
        for(int i=0;i<n; i++){
            scores[i]= r.nextInt(101);
            System.out.println("The " +(i+1)+" score is " + scores[i]);
            sum+=scores[i];
            if(scores[i]>high){
                high = scores[i];
            }
            if(scores[i]<high){
                low = scores[i];
            }
        }
        System.out.println("The highest score is "+ high);
        System.out.println("The lowest score is "+ low);
        System.out.println("The sum of score is "+ sum);
        System.out.println("The average of score is "+ (sum/(double)n));
    }
    
}
