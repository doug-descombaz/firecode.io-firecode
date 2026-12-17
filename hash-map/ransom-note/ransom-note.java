// Ransom Note (Hash map, Easy)
// https://firecode.io/problems/java/ransom-note?ref=gh

import java.util.*;

public class Solution {

  public boolean canConstruct(String ransomNote, String magazine) {
    // Make map w/ counts of each character available in magazine.
    Map<Character, Integer> magChars = new HashMap<>();
    for(char c : magazine.toCharArray()){
      magChars.merge(c, 1, Integer::sum);
    }

    // Loop the ransomNote, and exhaust the available characters from 
    // the magazine. Deduct the count from the note if available. If 
    // not available, return false. 
    for(int i = 0; i < ransomNote.length(); i++){
      if(magChars.merge(ransomNote.charAt(i), -1, Integer::sum) < 0){
        return false;
      }
    }

    return true;
  }
}
