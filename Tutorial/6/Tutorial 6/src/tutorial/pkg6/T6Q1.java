/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tutorial.pkg6;

/**
 *
 * @author User
 */
import java.util.Random;
public class T6Q1 {

    

    // 1a
    static int MaximumNumber(int a, int b, int c) {
        if (a > b && a > c) {
            return a;
        } else if (b > a && b > c) {
            return b;
        } else {
            return c;
        }
    }

    //1b

    static boolean CheckSquare(int a){
        for(int i = 1 ; i <= a/2; i++){
            if(i==a/i){
                return true;
            }else{
                continue;
            }
        }
        return false;
    }

    //1c
    static int fact(int n){
        if(n==0){
            return 1;
        }else{
            return n*fact(n-1);
        }
    }

    static int combination(int n, int k){
        return fact(n)/(fact(k)*fact(n-k));
    }

    //1d


    //1e
    static void parameter(String param){
        int digit=0;
        int letters=0;
        for(int i = 0; i<param.length(); i++){
            if(Character.isDigit(param.charAt(i))){
                digit++;
            }
            if(Character.isLetter(param.charAt(i))){
                letters++;
            }
        }
        System.out.println(digit + " digits " + letters + " letters ");
    }

    //1f
    static void Random(){
        Random r = new Random();
        System.out.println(r.nextInt(101)+ ", ");
    }

    //1g
    static void Circle(double r){
        System.out.printf("Area:%.2f%n", Math.PI*r*r);
        System.out.printf("Circumference:%.2f%n"+ 2*Math.PI*r);
    }

    //1h
    static void RandomTwice(){
        Random r = new Random();
        System.out.println(r.nextInt(11)+ ", ");
    }


    public static void main(String[] args) {
        System.out.println(MaximumNumber(1,2,3));
        System.out.println(CheckSquare(16));
        System.out.println(combination(5,5));
        parameter("fuck123");

        Random();
        RandomTwice();

        

    }
    
}
