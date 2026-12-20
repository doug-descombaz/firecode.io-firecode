// Reverse Integer (Math, Easy)
// https://firecode.io/problems/java/reverse-integer?ref=gh

public class Solution {
  public int reverse(int input) {
    // ) Create a response variable. 
    // ) For each digit in input. 
    //  ) Shift the response variable digits to the left.
    //  ) Append the lowest order diget from input to response.
    //  ) Pop the lowest order digit from input
    // ) return
    int response = 0;
    while(input > 0){
      response *= 10;
      response += input % 10;
      input /= 10;
    }

    return response;
  }
}
