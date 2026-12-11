package fsdd;

public class ReverseString {
    
    public static void main(String[] args) {

        String inputString = args[0];

        String[] inputArray = inputString.split("");

        int lastIndex = inputArray.length - 1;

        for (int i = lastIndex; i >=0; i--) {
            System.out.print(inputArray[i]);
        }

    }

}
