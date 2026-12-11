package fsdd;

import java.util.Arrays;

//imports appear here before the class definition but after the package definition

public class Grades {

	public static void main(String[] args) {

		int[] studentMarks = { 68, 92, 86, 58, 43, 66, 60, 84, 58, 59, 93, 56, 18, 41, 62, 64, 38, 49, 48, 76, 68, 47,
				70, 41, 51, 54, 58, 64, 57, 37, 51, 69, 42, 47, 96, 43, 32, 60, 58, 73, 83, 70, 55, 27, 32, 31, 72, 59,
				46, 63, 85, 80, 61, 43, 88, 74, 72, 44, 25, 79, 49, 58, 75, 77, 60, 68, 70, 82, 56, 61, 35, 11, 85, 60,
				58, 40, 64, 58, 56, 85, 62, 38, 54, 31, 66, 41, 53, 72, 19, 44, 41, 84, 66, 72, 88, 48, 91, 70, 4, 24 };

		System.out.println(studentMarks.length);

		/**
		 * Add code to calculate
		 * 
		 * a) the mean (average) grade 
		 * b) the median grade (hint middle value or average of middle 2 values)
		 * c) the number of students that got less than 40% 
		 * d) the number of students that got 70% or more
		 * 
		 */

		double mean;
		int totalMarks = 0;
		int median;
		int lessThan40Count = 0;
		int seventyOrMore = 0;

		for (int mark : studentMarks) {
			totalMarks += mark;
		}

		mean = (double) totalMarks/studentMarks.length;

		System.out.println("The mean mark is: " + mean);

		Arrays.sort(studentMarks);

        if (studentMarks.length % 2 == 0) {

            // Even number of marks:
            // find the two middle values and average them

         median = (studentMarks[studentMarks.length / 2 - 1] + studentMarks[studentMarks.length / 2]) / 2;

        } else {

            // Odd number of marks:
            // take the single middle value

            median = studentMarks[studentMarks.length / 2];
        }

        System.out.println("The median mark is: " + median);

		for (int mark : studentMarks) {
			if (mark < 40) {
				lessThan40Count++;
			}

			if (mark >= 70) {
				seventyOrMore++;
			}
		}

		System.out.println("Students below 40%: " + lessThan40Count);
		System.out.println("Students over 70%: " + seventyOrMore);


	}

}