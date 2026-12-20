// Palindrome Number (Math, Easy)
// https://firecode.io/problems/java/palindrome-number?ref=gh

public class Solution {
  public Boolean isPalindrome(int input) {
    int forward = input;
    int reverse = 0;    
    while(forward > 0){
      reverse = (reverse * 10) + (forward % 10);
      forward /=10;
    }

    System.out.println(input);
    System.out.println(reverse);

    return reverse == input;
  }
}
