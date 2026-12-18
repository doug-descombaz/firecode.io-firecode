// Unique Number (Array, Easy)
// https://firecode.io/problems/java/unique-number?ref=gh

import java.util.Set;
import java.util.HashSet;
import java.util.NoSuchElementException;

public class Solution {
  public int uniqueNumber(int[] arr) {
    Set<Integer> candidates = new HashSet<>();
    Set<Integer> ruledOut = new HashSet<>();

    for(int i : arr){
      if(ruledOut.contains(i)){
        continue;
      }
      if(candidates.contains(i)){
        ruledOut.add(i);
        candidates.remove(i);
      }
      else{
        candidates.add(i);
      }      
    }

    try{
      return candidates.iterator().next();
    }
    catch(NoSuchElementException  e){
      return Integer.MIN_VALUE;
    }
    
  }
}
