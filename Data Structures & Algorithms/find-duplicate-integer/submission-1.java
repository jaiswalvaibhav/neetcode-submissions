class Solution {
    public int findDuplicate(int[] nums) {

        // Taking hint from the fact that the range of values of array is from 1 to n means that if I go to index = nums[i], all values will lie inside the array. No values go out of bound of array. And if somehow we try to build a path of linkedlist from node at i=0 to furtheron, we will hop onto nodes one by one. And since the values of the nodes aren't unique, we'll get into a loop after covering a straight trail
        // Main task is to identify when the circle starts and then locate the duplicate element

        // Create LL
        // Assume both slow and fast start from 0, but then slow==fast will be in the first step itself
        // So, move the pointers one iteration.
        // The min length of the array is already 2 (since it is n+1)
        int slow = nums[0]; // 1, 2, 3, 2
        int fast = nums[nums[0]]; // 3, 2, 
        while(slow!=fast){
            slow=nums[slow];
            fast=nums[nums[fast]];
        }
        int meetingVal = slow; // 2

        int start = 0; // 1

        while(start!=meetingVal){
            start = nums[start]; // 0, 1, 2, 3, 2, 3
            meetingVal= nums[meetingVal]; // 2, 3, 2, 3, 2
        }

        return start;
        
    }

    
}