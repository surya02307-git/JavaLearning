package JavaBasicPrograms;

import java.util.HashMap;
import java.util.Scanner;

public class _1OccurancesOfEachCharInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your input: ");
		String input = scan.nextLine();

		HashMap<Character, Integer> map = new HashMap<>();
		for(char c: input.toCharArray()) {
			
			map.put(c, map.getOrDefault(c, 0)+1);
		}
		System.out.println(map);
	}

}


/*map.getOrDefault(c, 0)

map is a HashMap<Character, Integer>.

map.get(c) tries to get the current count of the character c.

If the character c is not yet in the map, then map.get(c) would normally return null and cause a problem.

To avoid that, we use getOrDefault(c, 0) which means:
👉 “If the key c exists, return its value;
otherwise, return 0.”

So this gives you the current count (or 0 if it’s the first time). 

*/