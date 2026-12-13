/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tutorial.pkg7;

/**
 *
 * @author User
 */
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.FileOutputStream;
import java.util.Random;
import java.util.Scanner;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
public class T7Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        //a.
        PrintWriter outputStream = new PrintWriter(new FileOutputStream("integer.txt",true));
        Random random = new Random();
        for(int i =0; i< 10;i++){
            int randomInt = random.nextInt(1001);
            outputStream.println(randomInt);
        }
        outputStream.close();

        //b.
        try (Scanner in = new Scanner(new FileInputStream("integer.txt"))) {
            int largest = Integer.MIN_VALUE;
            while (in.hasNextInt()) {
                int number = in.nextInt();
                if (number > largest) largest = number;
            }
        System.out.println("The largest integer is: " + largest);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        //c.
        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("integer.dat",true));
        for(int i = 0; i<10;i++){
            int randomInt = random.nextInt(1001);
            out.writeInt(randomInt);
        }
        out.close();

        //d.
        try(ObjectInputStream in = new ObjectInputStream(new FileInputStream("integer.dat"))){
            int sum = 0, count =0;
            while(true){
                try{
                    int number = in.readInt();
                    sum += number;
                    count++;
                }catch(IOException e){
                    break;
                }
            }
            System.out.println("The average of the integers is: " + (double)sum/count);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    
}
