// Intersection of Two Arrays (Binary search, Easy)
// https://firecode.io/problems/java/intersection-of-two-arrays?ref=gh

import java.util.HashSet;
import java.util.Set;

public class Solution {

  public int[] intersection(int[] nums1, int[] nums2) {
    // 1) Loop nums1 with abandon and add to set.
    // 2) Loop nums2, and add any intersection into a new set.
    // 3) Convert set to array and return.
    Set<Integer> set1 = new HashSet<>();
    Set<Integer> returnSet = new HashSet<>();

    for(int num1 : nums1){
      set1.add(num1);
    }

    for(int num2 : nums2){
      if(set1.contains(num2)){
        returnSet.add(num2);
      }
    }

    return returnSet.stream().mapToInt(Integer::intValue).toArray();
  }
}
