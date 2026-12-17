// Number of 1 Bits (Bit manipulation, Easy)
// https://firecode.io/problems/java/number-of-1-bits?ref=gh

public class Solution {

  public int hammingWeight(int n) {
    int weight = 0;

    while(n > 0){
      weight += n % 2;
      n /= 2;
    }

    return weight;
  }
}
