// Decimal to Binary (Recursion, Easy)
// https://firecode.io/problems/java/decimal-to-binary?ref=gh

public class Solution {
  public String toBinary(int decimal) {
    if(decimal == 0){
      return "0";
    }
    
    StringBuilder buff = new StringBuilder();    
    while(decimal > 0){
      buff.insert(0, decimal & 1);
      decimal /= 2;
    }
    return buff.toString();
  }
}
