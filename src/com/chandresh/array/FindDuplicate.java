package com.chandresh.array;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class FindDuplicate {

	private static void findDuplicatesUsingHashMap(int[] arr)
    {
        HashMap<Integer, Integer> map = new HashMap<>();
          
        for (int i=0;i<arr.length;i++) 
        {   
            if(map.containsKey(arr[i]))
            {
                map.put(arr[i], map.get(arr[i])+1);
            }
            else
            {
                map.put(arr[i],1);
            }
        }
          
        Set<Map.Entry<Integer, Integer>> entrySet = map.entrySet();
          
        for (Map.Entry<Integer, Integer> entry : entrySet) 
        {               
            if(entry.getValue() > 1)
            {
                System.out.println("Duplicate Element : "+entry.getKey()+" - found "+entry.getValue()+" times.");
            }
        }
    }
      
   
    public static void main(String[] args) 
    {
        int[] inputArray = new int[] {111, 333, 555, 777, 333, 444, 555};
      
        
        findDuplicatesUsingHashMap(inputArray);
          
    }   
          
}
