// Max Consecutive Ones (Array, Easy)
// https://firecode.io/problems/java/max-consecutive-ones?ref=gh

public class Solution {

  public int findMaxConsecutiveOnes(int[] nums) {
    int max = 0;
    int curr = 0;

    for(int num : nums){
      if(num == 1){
        curr++;
      }
      else{
        curr = 0;
      }
      max = max > curr ? max : curr;
    }

    return max;
  }
}
