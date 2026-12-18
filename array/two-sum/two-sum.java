// Two Sum (Array, Easy)
// https://firecode.io/problems/java/two-sum?ref=gh

import java.util.HashMap;
import java.util.Map;

public class Solution {
  public static int[] twoSum(int[] arr, int target) {
    // 1. Make a map for holding value -> index positions.
    // 2. With each indexed element in the array, arr, 
    //  2.1 Get the complement of the target value.
    //  2.2 Check to see if the complement exists in the map.
    //  2.2.1 If it does, then the map value, and current position are
    //        the two indexes. Return.
    //  2.3 Add the current value -> index into the map.
    // 3. Return an empty array. 

    Map<Integer, Integer> positions = new HashMap<>();
    for(int i = 0; i < arr.length; i++){
      int compliment = target - arr[i];
      if(positions.containsKey(compliment)){
        return new int[]{positions.get(compliment), i};
      }
      positions.put(arr[i], i);
    }

    return new int[]{};
  }
}
