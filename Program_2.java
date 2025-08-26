package coding_questions;

import java.util.*;

//I have given the class name as Program_2 instead of mentioned guidelines as Program-2 as it is not a 
//valid class name in java
public class Program_2 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		List<Integer> list = new ArrayList<>();
		for(int i = 1; i <=n; i++) {
			int num = 2*i-1;
			list.add(num);
		}
		
		for(int num : list) {
			System.out.print(num + " ");
		}
		scan.close();
	}

}
