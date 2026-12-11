/*
 * The package our class resides in is declared first
 * 
 */
package fsdd;

/*
 * To use built in Reference Types we have to import them 
 * java.util is the package that the class Random resides in
 * 
 * We import classes before the class declaration 
 * 
 */
import java.util.Random;

/*
 * Now we can use the imported Types in our class 
 */
public class RandomExample {

	public static void main(String[] args) {



		// create a new Random object and call it randomNumberGenerator
		// Create the random number generator
    Random randomNumberGenerator = new Random();
	
	int value1 = randomNumberGenerator.nextInt(2);

	int count0 = 0;
	int count1 = 0;
	int count2 = 0;
	int count3 = 0;
	int count4 = 0;
	int count5 = 0;

	int[] values = new int[100];

	for (int i = 0; i < 100; i++) {
		int value = randomNumberGenerator.nextInt(6);

		values[i] = value;

		if (value == 0) {
			count0++;
		} else if (value == 1) {
			count1++;
		} else if (value == 2) {
			count2++;
		} else if (value == 3) {
			count3++;
		} else if (value == 4) {
			count4++;
		} else if (value == 5) {
			count5++;
		}
	}

	System.out.println(count0 + " 1s, " + count1 + " 2s, " + count2 + " 3s, " + count3 + " 4s, " + count4 + " 5s, " + count5 + " 6s");

    // Repeat 10 times
    // for (int i = 0; i < 1000000; i++) {

    //     // Generate a NEW random number each time
    //     int value = randomNumberGenerator.nextInt(2);
	// 	if (value == 0) {
	// 		count0++;
	// 	} else {
	// 		count1++;
	// 	}
    //     // System.out.println(value);
    // }
	// 	System.out.println("Count of 0: " + count0);
	// 	System.out.println("Count of 1: " + count1);
		//what about a value between 1 and 100 
		// The possible values returned are 0..99
	value1 = randomNumberGenerator.nextInt(100);
		
		//but we can simply add 1
	value1++;
	System.out.println("Random value between 1 and 100: " + value1);	


	}
}
