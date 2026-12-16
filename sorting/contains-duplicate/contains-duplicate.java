// Contains Duplicate (Sorting, Easy)
// https://firecode.io/problems/java/contains-duplicate?ref=gh

import java.util.HashSet;
import java.util.Set;

public class Solution {

  public boolean containsDuplicate(int[] nums) {
    int size = 0;

    Set<Integer> ints = new HashSet<>();

    for(int num : nums){
      ints.add(num);
      if(ints.size() == size){
        return true;
      }
      size = ints.size();
    }

    return false;
  }
}
