// Convert Binary Number in a Linked List to Integer (Math, Easy)
// https://firecode.io/problems/java/convert-binary-number-in-a-linked-list-to-integer?ref=gh

public class Solution {

  public int getDecimalValue(ListNode head) {
    var val = 0;

    while(head != null){
      val = (val * 2) + head.data;
      head = head.next;
    }
    return val;
  }
}
