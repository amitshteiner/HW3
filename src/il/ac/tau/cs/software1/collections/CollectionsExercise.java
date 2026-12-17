package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// TODO: implement
		Map<Character, Map<String, Integer>> helper = new HashMap<>(); 
		Map<Character, Integer> f = new HashMap<>();
		Set<Character> sh = new HashSet<>();
		for(Map<Character, Set<String>> map : mapsList){
			for(Character c : map.keySet()){
				sh.add(c);
				for(String s : map.get(c)){
					if(helper.containsKey(c)){
						if(helper.get(c).containsKey(s)){
							helper.get(c).replace(s, helper.get(c).get(s) + 1);
						}else{
							helper.get(c).put(s, 1);
						}

					}else{
						helper.put(c,new HashMap<>(Map.of(s,1)));
					}
				}
			}
			
		}
		for(Character c : sh){
			int max = 0;
			if(helper.containsKey(c)){
			for(String s : helper.get(c).keySet()){
				if(helper.get(c).get(s) > max){
					max = helper.get(c).get(s);
				}
			}
		}
			f.put(c, (Integer) max);
		}
		return f;

	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		List<Integer> lst2 = new ArrayList<>(lst);
		Collections.sort(lst2 , (a,b) -> Double.compare(Math.cos(a%p),Math.cos(b%p)));
		return lst2;


		
	}
}
