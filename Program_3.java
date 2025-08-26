package coding_questions;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//I have given the class name as Program_3 instead of mentioned guidelines as Program-3 as it is not a 
//valid class name in java
public class Program_3 {
	public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	int n = scan.nextInt();
	List<Integer> list = new ArrayList<>();
	if(n%2!=0) {
		for(int i =1; i <=n;i++) {
			int oddnum = 2*i-1;
			list.add(oddnum);
		}
	} else {
		for(int i =1; i <=n-1;i++) {
			int evennum = 2*i-1;
			list.add(evennum);
		}
	}
	
	for(int num : list) {
		System.out.print(num + " ");
	}
	scan.close();
	}
}
