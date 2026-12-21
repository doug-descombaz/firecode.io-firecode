// Ransom Note (Hash map, Easy)
// https://firecode.io/problems/java/ransom-note?ref=gh

import java.util.*;

public class Solution {
  private final static int ALPH_SIZE = 26;

  public boolean canConstruct(String ransomNote, String magazine) {
    int[] rHistogram = makeHistogram(ransomNote);
    int[] mHistogram = makeHistogram(magazine);
    
    for(int i = 0; i < ALPH_SIZE; i++){
      if(rHistogram[i] > mHistogram[i]){
        return false;
      }
    }
    return true;
  }

  private int[] makeHistogram(final String str){
    int[] histogram = new int[ALPH_SIZE];
    for(int i = 0; i < str.length(); i++){
      histogram[str.charAt(i) - 'a']++;
    }
    return histogram;
  }
}
