Segregate zeroes - 
Given an array arr[] consisting of only 0's and 1's. Modify the array in-place to segregate 0s onto the left side and 1s onto the right side of the array.

Examples :

Input: arr[] = [0, 1, 0, 1, 0, 0, 1, 1, 1, 0]
Output: [0, 0, 0, 0, 0, 1, 1, 1, 1, 1]
Explanation:  After segregation, all the 0's are on the left and 1's are on the right. Modified array will be [0, 0, 0, 0, 0, 1, 1, 1, 1, 1].
class Solution {
    int[] segregate0and1(int[] arr) {
        // code here
        int i = 0;
        int j = arr.length-1; 
        
        while(i < j){
            if(arr[i] == 0){
                i++;
            }
            
            else if(arr[j] == 1){
                j--;
            }
            
            else {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
        }
        return arr;
    }
}

-----------------------------------------------------------------------------------------------------------------------------------------------------------

  167. Two Sum II - Input Array Is Sorted

  class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i = 0; 
        int j = numbers.length-1;
        int arr[] = new int[2];
        while(i < j){
            int sum = numbers[i] + numbers[j];
            if(sum == target){
                arr[0] = i+1;
                arr[1] = j+1;
                return arr;
            }
            else if(sum < target){
                i++;
            }
            else if(sum > target){
                j--;
            }
        }
        return arr;
    }
}
