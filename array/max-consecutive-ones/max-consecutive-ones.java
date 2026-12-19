// Max Consecutive Ones (Array, Easy)
// https://firecode.io/problems/java/max-consecutive-ones?ref=gh

public class Solution {

  public int findMaxConsecutiveOnes(int[] nums) {
    int max = 0;
    int streak = 0;

    for(int num : nums){
      if(num == 1){
        streak++;
      }
      else{
        streak = 0;
      }
      max = max > streak ? max : streak;
    }

    return max;
  }
}
