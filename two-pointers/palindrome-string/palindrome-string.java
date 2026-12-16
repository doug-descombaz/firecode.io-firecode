// Palindrome String (Two pointers, Easy)
// https://firecode.io/problems/java/palindrome-string?ref=gh

public class Solution {
  public boolean isPalindrome(String str) {
    // 1) Loop from the outside in. Only continue to 1/2 length of
    //    string. Left side is increasing, and right side is decreasing
    //    the same amount.
    // 2) Compare the character at the left and right in a case 
    //    insensitive manner. If they are not equal, return false.
    // 3) If we reach the end of the loop, it implies that there were 
    //   no mismatches, so return true.

    // Note: We don't care about empty strings or odd length strings
    //       because both will break the loop when met.
    for(int offset = 0; offset < str.length() / 2; offset++) {
      char l = Character.toLowerCase(str.charAt(offset));
      char r = Character.toLowerCase(str.charAt(str.length() - 1 - offset));
      if(l != r){
        return false;
      }
    }

    return true;
  }
}
