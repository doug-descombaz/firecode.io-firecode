// Is Unique (String, Easy)
// https://firecode.io/problems/java/is-unique?ref=gh

import java.util.HashSet;
import java.util.Set;

public class Solution {
  public boolean areAllAsciiCharactersUnique(String str) {
    if(str.length() > 128){
      return false;
    }

    Set<Character> chars = new HashSet<>();

    for(char c : str.toCharArray()){
      if(!chars.add(c)){
        return false;
      }
    }

    return true;
  }
}
