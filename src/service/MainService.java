package service;

import java.util.Arrays;
import java.util.Random;

// one line comment

/*
 * multiple line comments
 * adjahsdkjas
 * daskdhaslkdhaslhh
 */
//just a comment


//another comment
/**
 * @author Karina Skirmante
 * @version 0.01
 */
public class MainService {
	//final - constant variable
	private static final double GRAVITY =  -9.81;
	public static void main(String[] args) {
		
		System.out.println("----------------Task 0----------------");
		//Exercise 0
		String[] names = { "Elena", "Thomas", "Hamilton", 
				"Suzie", "Phil", "Matt",
				"Alex", "Emma", "John", 
					"James", "Jane", "Emily", "Daniel", "Neda", "Aaron",
				"Kate", "Karina" };
		int[] times = { 341, 273, 278, 329, 445, 402, 
				388, 275, 243, 334, 412, 393,
				299, 343, 317, 265 };
		
		int howManyElements = names.length;
		
		
		if(names.length > times.length)
		{
			howManyElements = times.length;
		}
			for(int i = 0; i < howManyElements; i++)
			{
				System.out.println(names[i] + " " + times[i]);
			}
		
			System.out.println("----------------Task 1----------------");
			
			try
			{
				double resultFromFunc1 = positionCalc(3, 0, 100);
				System.out.println(resultFromFunc1);
			}
			catch (Exception e) {
				System.out.println(e.getMessage());
			}
			
			System.out.println("----------------Task 2----------------");
			
			try
			{
				int resultFromFunc2 = factorialForLoop(4);
				System.out.println(resultFromFunc2);
			
			}
			catch(Exception e) {
				System.out.println(e.getMessage());
			}
			System.out.println("----------------Task 3----------------");

			try
			{
				double[] resultFromFunc3 = generateArray(4, 0.99, 9.99);
				System.out.println(Arrays.toString(resultFromFunc3));
				double resultFromFunc4 = calculateAvgValue(resultFromFunc3);
				System.out.println("Avg: " + resultFromFunc4);
				double resultFromFunc5 = getMin(resultFromFunc3);
				System.out.println("Min value: " + resultFromFunc5);
				
				System.out.println("----------------Task 4----------------");
				double[][] resultFromFunc6 = generateMatrix(2);
				System.out.println(Arrays.deepToString(resultFromFunc6));
				
				
				
			}
			catch(Exception e) {
				System.out.println(e.getMessage());
			}
			
			
	}
	
	
	
	
	public static double positionCalc(double initialVelocity,
			double initialPosition, double fallingTime) throws Exception {
		//need to check input parameter range
		if(initialVelocity > 0 && initialPosition >= 0
				&& fallingTime > 0) {
			//                              fallingTime*fallingTime
			double result = 0.5 * GRAVITY * Math.pow(fallingTime, 2) +
					initialVelocity * fallingTime + initialPosition;
			return result;
		}
		else
		{
			//simple style to inform user about wrong parameters
			/*System.out.println("Input params are not correct");
			return 0;
			*/
			
			//better style - to use Exception
			
			Exception myExc = new Exception("Input params are not correct");
			throw myExc;
		}
		
		
		
		
		
	}
	//5! = 1 * 2 * 3 * 4 * 5
	//0! = 1
	public static int factorialForLoop(int N) throws Exception {
		if(N >= 0) {
			
			int result = 1;

			for(int i = 2; i <= N; i++) {
				result = result * i; // short way -> result *= i;
			}
			return result;
			
		}
		else
		{
			Exception myExc = new Exception
					("It is not possible to calculate factorial if N is smaller than 0");
			throw myExc;		
		}
	}
	
	
	public static double[] generateArray
			(int N, double lower, double upper) throws Exception{
		
		if(N > 0  && lower <= upper) {
			Random myRandom = new Random();
			double[] result = new double[N];
			
			for(int i = 0; i < result.length; i++) {
				result[i] = myRandom.nextDouble(lower, upper);
			}
			return result;
		}
		else
		{
			Exception myExc = new Exception
					("It is not possible to generate array if N is smaller than 0 or lower is smaller than upper");
			throw myExc;		
		}
		
	}
	
	public static double calculateAvgValue(double[] array) throws Exception{
		if(array.length != 0) {
			// 2 6 9 1
			// (2 + 6 + 9 + 1)/4
			double sum = 0;
			for(int i = 0; i < array.length; i++) {
				sum = sum + array[i];//short code -> sum +=array[i]
			}
			double result = sum/array.length;
			return result;
			
		}
		else
		{
			Exception myExc = new Exception
					("It is not possible to calculate average value if array is empty");
			throw myExc;
		}
	}
	
	public static double getMin(double[] array) throws Exception{
		if(array.length != 0) {
			
			double minValue = array[0];
			
			for(int i = 1; i < array.length; i++) {
				if(array[i] < minValue) {
					minValue = array[i];
				}
			}
			return minValue;
			
		}
		else
		{
			Exception myExc = new Exception
					("It is not possible to find min value if array is empty");
			throw myExc;
		}
	}
	
	
	public static double[][] generateMatrix(int N) throws Exception{
		if(N > 0) {
			Random myRandom = new Random();
			double[][] result = new double[N][N];
			
			for(int i = 0; i < result.length; i++) {
				for(int j = 0; j < result[i].length;j++) {
					result[i][j] = myRandom.nextDouble();
				}
				
			}
			return result;
		}
		else
		{
			Exception myExc = new Exception
					("It is not possible to generate array if N is smaller than 0 or lower is smaller than upper");
			throw myExc;		
		}
	}
	
	
}
