package wix1002.lab.pkg06;
import java.util.Arrays;
public class L6Q3 {
    static int[] reverse(int[] a){
        for(int i=0; i<=a.length/2;i++){
            int temp = a[i];
            a[i] = a[a.length-i-1];
            a[a.length-1-i] = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        int[] a ={1,2,3,4,5,6,7,8,9,10};
        int[] b =reverse(a);
        System.out.println(Arrays.toString(b));
    }
}

