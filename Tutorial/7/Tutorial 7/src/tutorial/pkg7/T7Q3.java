package tutorial.pkg7;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.File;
import java.util.Scanner;

public class T7Q3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = input.nextLine();

        try(PrintWriter out = new PrintWriter("data.txt")){
            for(int i = 0; i < sentence.length(); i++){
                char ch = sentence.charAt(i);
            
                String binary = String.format("%8s", Integer.toBinaryString(ch)).replace(' ', '0');
                out.print(binary + " ");
            }
            System.out.println("Binary representation of the sentence has been written to data.txt");
        }catch(FileNotFoundException e){
            System.out.println("Error: " + e.getMessage());
        }

        String decodedSentence = "";
        try(Scanner in = new Scanner(new File("data.txt"))){
            while(in.hasNext()){
                String binary = in.next();
                int ascii = Integer.parseInt(binary, 2);
                decodedSentence += (char) ascii;
            }
            System.out.println("Decoded sentence from binary: " + decodedSentence);
        }catch(FileNotFoundException e){
            System.out.println("Error reading file: " + e.getMessage());
        }

        input.close();
    }
}
