package wix1002.lab.pkg06;

public class L6Q4 {
    static int gcd(int a, int b){
        int x=0, y=0;
        if(a>b){
            x=a;
            y=b;
        }else{
            x=b;
            y=a;
        }

        while(y!=0){
            int r = x%y;
            x=y;
            y=r;
        }

        return x;
    }

    public static void main(String[] args) {
        System.out.println("GDC  of (24,8) is " + gcd(24,8));
        System.out.println("GDC  of (200, 625) is " + gcd(625,200));
    }
}
