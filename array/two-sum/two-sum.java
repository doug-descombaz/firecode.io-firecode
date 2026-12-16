// Two Sum (Array, Easy)
// https://firecode.io/problems/java/two-sum?ref=gh

import java.util.HashMap;
import java.util.Map;

public class Solution {
  public static int[] twoSum(int[] arr, int target) {
    // 1) check to see if a map key exists for each element in array
    // (loop by index so we can reference it):
    //    - if it exists, then the value that map key was
    //      referencing is the complement of current array value.
    //      We will return the index pointed to by that
    //      key, and the current loop index.
    // 2) get the complement of the target for each element in array
    //    and place the compliment as they key pointing to the current
    //.   index. 
    
    Map<Integer, Integer> complements = new HashMap<>();
    for(int i = 0; i < arr.length; i++){
      if(complements.containsKey(arr[i])){
        return new int[]{complements.get(arr[i]), i};
      }
      complements.put(target - arr[i], i);
    }

    return new int[]{};
  }
}
