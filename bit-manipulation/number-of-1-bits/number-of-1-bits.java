// Number of 1 Bits (Bit manipulation, Easy)
// https://firecode.io/problems/java/number-of-1-bits?ref=gh

public class Solution {

  public int hammingWeight(int n) {
    int count = 0;
    while(n > 0){
      count += n & 1;
      n /= 2;
    }
    return count;
  }
}
