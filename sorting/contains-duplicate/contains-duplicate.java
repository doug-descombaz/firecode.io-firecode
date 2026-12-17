// Contains Duplicate (Sorting, Easy)
// https://firecode.io/problems/java/contains-duplicate?ref=gh

import java.util.HashSet;
import java.util.Set;

public class Solution {

  public boolean containsDuplicate(int[] nums) {
    Set<Integer> ints = new HashSet<>();

    for(int num : nums){
      if(!ints.add(num)){
        return true;
      }
    }
    return false;
  }
}
