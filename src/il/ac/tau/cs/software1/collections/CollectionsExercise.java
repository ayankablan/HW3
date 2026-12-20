package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { 
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		for (Map<Character, Set<String>> currentMap : mapsList) {
			
			for (Map.Entry<Character, Set<String>> entry : currentMap.entrySet()) {
				Character c = entry.getKey();           // המפתח
				Set<String> strings = entry.getValue(); // הערך
				if (!counts.containsKey(c)){
					counts.put(c, new HashMap<>());
				}
				Map<String, Integer> inner = counts.get(c);
				for (String s : strings){
					inner.put(s, inner.getOrDefault(s, 0) + 1);
				}
			}
		}
		Map<Character, Integer> result = new HashMap<>(); 
		for (Map.Entry<Character, Map<String, Integer>> entry2 : counts.entrySet()){
			Character d = entry2.getKey();
			Map<String, Integer> map = entry2.getValue(); 
			int max = 0;
			for (Integer count : map.values()){
				if (count>max){
					max = count;
				}
			}
			result.put(d,max);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) {
		List<Integer> result = new ArrayList<>(lst); 
		Collections.sort(result, new CosComparator(p));
		return result;
	}
	private static class CosComparator implements Comparator<Integer>{
		private int p; 
		public CosComparator(int p){
			this.p = p;
		}
		@Override
		public int compare(Integer a, Integer b){
			double cosA = Math.cos(a%this.p);
			double cosB = Math.cos(b%this.p);
			if (cosA<cosB){
				return -1;
			} else if (cosA>cosB){
				return 1;
			} else{
				return 0;
			}
		}
	}
}
