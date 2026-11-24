/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package wix1002.lab.pkg06;

/**
 *
 * @author User
 */
public class L6Q1 {

    static int Triangular(int n){
        if(n==1){
            return 1;
        }else{
            return n+Triangular(n-1);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println(Triangular(20));
    }
    
}
