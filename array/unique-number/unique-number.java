// Unique Number (Array, Easy)
// https://firecode.io/problems/java/unique-number?ref=gh

import java.util.HashSet;
import java.util.Set;

public class Solution {
  public int uniqueNumber(int[] arr) {
    Set<Integer> singles = new HashSet<>();
    Set<Integer> dupes = new HashSet<>();
    
    for(int i : arr){
      singles.add(i);
      if(!dupes.add(i)){
        singles.remove(i);
      }
    }
    
    return singles.iterator().next();
  }
}
