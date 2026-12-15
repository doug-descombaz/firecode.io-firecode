// Two Sum (Array, Easy)
// https://firecode.io/problems/java/two-sum?ref=gh

import java.util.HashMap;
import java.util.Map;

public class Solution {
  public static int[] twoSum(int[] arr, int target) {
    Map<Integer, Integer> map = new HashMap<>();

    for(int i = 0; i < arr.length; i++) {
      int complimentary = target - arr[i];

      if(map.containsKey(complimentary)){
        return new int[]{map.get(complimentary), i};
      }
      
      if(!map.containsKey(arr[i])){
        map.put(arr[i], i);
      }
    }

    return new int[]{};
  }
}
