package fsdd;

public class BiggestInt {

    public static void main (String[] args) {

        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        int c = Integer.parseInt(args[2]);

        System.out.println("The biggest integer is: " + findBiggestInt(a, b, c));

        
    }

    public static int findBiggestInt(int a, int b, int c) {

            int biggestInt = 0;


            if (a > b && a > c) {
                biggestInt = a;
            } else if (b > a & b > c) {
                biggestInt = b;
            } else {
                biggestInt = c;
            }
            return biggestInt;
        }
    
}
