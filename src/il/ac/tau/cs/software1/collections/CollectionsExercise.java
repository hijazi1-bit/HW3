package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Collections;


public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> map = new HashMap<>();
		Set<Character> keys = new HashSet<Character>() ;
		Set<String> str=new HashSet<String>();
		Set<String> allWords = new HashSet<String>();
		Map<String,Integer>countEach= new HashMap<String,Integer>();;
		int max;

		List<Map<Character, Set<String>>> copy = new ArrayList<>();

		for (Map<Character, Set<String>> m : mapsList) {
    		copy.add(new HashMap<>(m));
			}

		mapsList = copy;
		
		for(int i =0;i<mapsList.size();i++){
			keys.addAll(mapsList.get(i).keySet());
		}
		for(Character c: keys){
			max=0;
			countEach= new HashMap<String,Integer>();
			for(int i =0;i<mapsList.size();i++){
				
				if(mapsList.get(i).containsKey(c)){
					for(String word:mapsList.get(i).get(c)){
						
							if(!countEach.containsKey(word)){
								countEach.put(word,0);
							}
						}
				}
			}
			for(int i =0;i<mapsList.size();i++){
				if(mapsList.get(i).containsKey(c)){
					str=mapsList.get(i).get(c);
					for(String word:str){
						countEach.put(word, countEach.get(word)+1);
					}
				}
			}
			allWords=countEach.keySet();
			
			for(String word:allWords){
				if(countEach.get(word)>max){
					max=countEach.get(word);
				}
			}
				
				
			
			map.put(c,max);
		}

		return map;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
	List<Integer> copy = new ArrayList<>(lst);
	Comparator<Integer> comp = (a,b)->{
		return Double.compare(Math.cos((double)a%p), Math.cos(b%p));
	};
	Collections.sort(copy,comp);
	return copy;
	}
}
