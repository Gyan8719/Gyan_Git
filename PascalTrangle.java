import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PascalTrangle {

	public static void main(String[] args) {
		var sc = new Scanner(System.in);
		System.out.println("Enter the num: ");
		var num = sc.nextInt();
		//pascalTr(num);
		
		System.out.println(pascalTr2(num));
	}

	private static void pascalTr(int num) {
		var startPoint = num;
		var endPoint = num;
		var list = new ArrayList<Integer>();

		for (var i = 1; i <= num; i++) {
			var currentList = new ArrayList<Integer>();
			var index = 0;
			var value = 0;
			for (var j = 1; j <= num * 2 - 1; j++) {
				if ((startPoint <= j && endPoint >= j)
						&& ((startPoint % 2 == 0 && j % 2 == 0) || (startPoint % 2 != 0 && j % 2 != 0))) {
					if (j == startPoint || j == endPoint) {
						value = 1;
					} else {
						value = list.get(index - 1) + list.get(index);
					}
					System.out.print(value);
					currentList.add(value);
					index++;
				}
				System.out.print("\t");
			}
			startPoint--;
			endPoint++;
			System.out.println();
			list = currentList;
		}
	}

	private static List<List<Integer>> pascalTr1(int num) {		
		var finalList = new ArrayList<List<Integer>>();
		for (var i = 0; i < num; i++) {
			var currentList = new ArrayList<Integer>();
			var value = 0;
			for (var j = 0; j <= i; j++) {
				if (j == 0 || j == i) {
					value = 1;
				} else {
					value = finalList.get(i-1).get(j - 1) + finalList.get(i-1).get(j);
				}				
				currentList.add(value);		
				System.out.print(value);
			}
			finalList.add(currentList);	
			System.out.println();
		}
		return finalList;
	}
	private static List<Integer> pascalTr2(int num) {		
		var finalList = new ArrayList<Integer>();
		for (var i = 0; i <= num; i++) {
			var currentList = new ArrayList<Integer>();
			var value = 0;
			for (var j = 0; j <= i; j++) {
				if (j == 0 || j == i) {
					value = 1;
				} else {
					value = finalList.get(j - 1) + finalList.get(j);
				}				
				currentList.add(value);		
				
			}
			finalList = currentList;	
			
		}
		return finalList;
	}
}