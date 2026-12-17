// Reverse Integer (Math, Easy)
// https://firecode.io/problems/java/reverse-integer?ref=gh

public class Solution {
  public int reverse(int input) {
    int output = 0;
    while(input > 0) {
      output = (output * 10) + (input % 10);
      input = input / 10;
    }

    return output;
  }
}
