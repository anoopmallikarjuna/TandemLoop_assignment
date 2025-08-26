package coding_questions;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

//I have given the class name as Program_4 instead of mentioned guidelines as Program-4 as it is not a 
//valid class name in java
public class Program_4 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int[] arr= new int[sc.nextInt()];
	for(int i = 0; i < arr.length; i++) {
		arr[i] = sc.nextInt();
	}
	
	TreeMap<Integer, Integer> map = new TreeMap<>();
	for(int i = 1; i<=9; i++) {
		int count = 0;
		for(int num : arr) {
			if(num%i==0) {
				count++;
			}
		}
		map.put(i,count );
	}
	
	for(Map.Entry<Integer, Integer> resmap: map.entrySet()) {
		System.out.println(resmap.getKey() +" : " +  resmap.getValue() );
	}
}
}
