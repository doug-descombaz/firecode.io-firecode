// Is Unique (String, Easy)
// https://firecode.io/problems/java/is-unique?ref=gh

import java.util.HashSet;
import java.util.Set;

public class Solution {
  public boolean areAllAsciiCharactersUnique(String str) {
    boolean[] exists = new boolean[128];

    for(char c : str.toCharArray()){
      if(exists[c]) {
        return false;
      }
      exists[c] = true;
    }

    return true;
  }
}
