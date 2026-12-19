// Valid Anagram (Sorting, Easy)
// https://firecode.io/problems/java/valid-anagram?ref=gh

import java.util.*;

public class Solution {
  public boolean isAnagram(String s, String t) {
    if(s.length() != t.length()){
      return false;
    }
    
    char[] sArr = s.toCharArray();
    Arrays.sort(sArr);
    char[] tArr = t.toCharArray();
    Arrays.sort(tArr);

    for(int i = 0; i < sArr.length; i++){
      if(sArr[i] != tArr[i]){
        return false;
      }
    }

    return true;
  }
}
