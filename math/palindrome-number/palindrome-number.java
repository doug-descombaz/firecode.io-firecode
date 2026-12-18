// Palindrome Number (Math, Easy)
// https://firecode.io/problems/java/palindrome-number?ref=gh

public class Solution {
  public Boolean isPalindrome(int input) {
    if(input == 0){
      return true;
    }

    int reverse = 0;
    int orig = input;
    while(input > 0){
      reverse = reverse * 10 + input % 10;
      input /= 10;
    }

    return reverse == orig;
  }
    
}
