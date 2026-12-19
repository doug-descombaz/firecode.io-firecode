// First Unique Character in a String (String, Easy)
// https://firecode.io/problems/java/first-unique-character-in-a-string?ref=gh

import java.util.LinkedHashMap;
import java.util.Map;

public class Solution {
  public char firstUniqueChar(String str) {
    Map<Character, Integer> counts = new LinkedHashMap<>();
    for(int i = 0; i < str.length(); i++){
      counts.merge(str.charAt(i), 1, Integer::sum);      
    }
    for(Map.Entry<Character, Integer> entry : counts.entrySet()){
      if(entry.getValue() == 1){
        return entry.getKey();
      }
    }

    return (char)-1;
  }
}
