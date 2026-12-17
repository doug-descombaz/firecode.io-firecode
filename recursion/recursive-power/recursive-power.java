// Recursive Power (Recursion, Easy)
// https://firecode.io/problems/java/recursive-power?ref=gh

public class Solution {

  public long simplePow(int base, int exponent) {
    if(exponent == 0){
      return 1;
    }

    return base * simplePow(base, exponent - 1);
  }
}
