
/*
 * Student Name: Jai Amoli
 * Course: ICS3U
 * Date: 5/21/2024
 * 
 */

import java.util.Random;
import java.util.Scanner;

public class arrayPractice {

	public static void main(String[] args) {
		Scanner input = new Scanner (System.in);
		while (game().equalsIgnoreCase("play")) {
			int[] a = array();
			display(a);
			while (options(a) != 0) {
				options(a);
			}
			
		}
		System.out.println("bye");
		
	}
	//This method aks the user to play or exit only takes those 2 valid responses
	//Has no initial requirements
	//returns the value to entered to the main
	public static String game() {
		Scanner input = new Scanner(System.in);
		System.out.println("Play or Exit");
		String word = input.nextLine();
		while (!word.equalsIgnoreCase("play") && !word.equalsIgnoreCase("exit")) {
			System.out.println("Play or Exit");
			word = input.nextLine();
		}
		return word;
	}
	//This method asks the user the number of elements they want in an array and creates an array
	//No initial requirements
	//Returns the array to the main
	public static int[] array() {
		Scanner input = new Scanner (System.in);
		System.out.println("Number of elements in array: ");
		int num = input.nextInt();
		
		while (num <= 0) {
			System.out.println("Number of elements in array: ");
			num = input.nextInt();
		}
		int [] arr = new int [num];
		int counter = 0;
		while (num > 0) {
			System.out.println("Element " + (counter  +1) + ": ");
			int a = input.nextInt();
			while (a > 9 || a <= 0) {
				System.out.println("Element " + (counter  +1) + ": ");
				a = input.nextInt();
			}
			arr[counter] = a;
			num --;
			counter ++;
		}
		
		
		
		return arr;
	} 
	//This method displays the array from array()
	//Requires the array from array()
	//displays the array to the user
	public static void display (int [] arr) {
		int length = arr.length;
		int counter = 0;
		
		while (length > 0) {
			System.out.print(arr[counter] + " ");
			length --;
			counter ++;
		}
		System.out.println();
	}
	//This method gives the user options to choose from
	//Needs arr from the main
	//Returns an integer value to the main
	public static int options (int[] arr) {
		Scanner input = new Scanner (System.in);
		System.out.println("Options: ");
		System.out.println("0. Exit");
		System.out.println("1. Get max");
		System.out.println("2. Get average");
		System.out.println("Choice: ");
		int choice = input.nextInt();
		
		if (choice == 0) {
			return 0;
		}
		if (choice == 1) {
			max(arr);
			return 1;
		}
		if (choice == 2) {
			average(arr);
			return 2;
		}
		
		return 3;

	}
	//This method displays the max value from an array
	//Requires the array
	//After method is executed code continues from main
	public static void max (int [] arr) {
		int length = arr.length;
		int max = 0;
		int counter = 0;
		while (length > 0) {
			if (arr[counter] > max) {
				max = arr[counter];
			}
			length --;
			counter ++;
		}
		System.out.println(max);
	}
	//This method displays the avaerage from an array
	//requires the array
	//After method is executed code continues from main
	public static void average (int [] arr) {
		int length = arr.length;
		double average = 0.0;
		double total = 0.0;
		int counter = 0;
		while (length > 0) {
			total = total + 1;
			average = average + arr[counter];
			length --;
			counter ++;
		}
		double avrg = average/total; 
		System.out.println(avrg);
	}
}



