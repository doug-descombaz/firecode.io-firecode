// Palindrome String (Two pointers, Easy)
// https://firecode.io/problems/java/palindrome-string?ref=gh

public class Solution {
  public boolean isPalindrome(String str) {
    if(str.length() <= 1){
      return true;
    }

    int l = 0;
    int r = str.length() - 1;

    while(l <= r) {
      if(Character.toUpperCase(str.charAt(l)) != Character.toUpperCase(str.charAt(r))){
        return false;
      }

      l++;
      r--;
    }

    return true;
  }
}
