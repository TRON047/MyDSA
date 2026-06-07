package RecursionAndBackTracking;

//Problem Statement:
//
//Given an array of distinct integers and a target, you have to return the list of all unique combinations where the chosen numbers sum to target. You may return the combinations in any order.
//
//The same number may be chosen from the given array an unlimited number of times. Two combinations are unique if the frequency of at least one of the chosen numbers is different.
//
//It is guaranteed that the number of unique combinations that sum up to target is less than 150 combinations for the given input.

import java.util.ArrayList;
import java.util.List;

// Example 1:
//Input: array = [2,3,6,7], target = 7
//Output: [[2,2,3],[7]]
//Explanation: 2 and 3 are candidates, and 2 + 2 + 3 = 7. Note that 2 can be used multiple times.
//             7 is a candidate, and 7 = 7.
//             These are the only two combinations.
//
//
//Example 2:
//Input: array = [2], target = 1
//Output: []
//Explaination: No combination is possible.
public class Combination_sum_1 {

    static void main() {
        int[] arr = {2, 3, 6, 7};
        int target = 7;

        Solution obj=new Solution();

        List<List<Integer>> ans = obj.combinationSum(arr, target);

        // Output the combinations
        System.out.println("Combinations are: ");
        for (List<Integer> combination : ans) {
            for (int num : combination) {
                System.out.print(num + " ");  // Print each element of the combination
            }
            System.out.println();


        }
    }

}
class Solution{



    public List<List<Integer>> combinationSum(int[] candidates,int target){
        List<List<Integer>> ans =new ArrayList<>();
        findCombination(0,candidates,target,ans,new ArrayList<>());
        //starting index 0
        //puting candidate array
        //puting target as target
        //putting (ans) final data structure where we get combination
        //new ArrayList(), initially we gonna use empty data structure

        return ans;
    }


    // Function to find all combinations recursively
    public void findCombination(int index,int[] arr,int target,List<List<Integer>> ans, List<Integer> ds){

        // Base case: if we have considered all elements in the array
        if(index==arr.length){
            // If the target is zero, we have found a valid combination
            if(target == 0){
                ans.add(new ArrayList<>(ds));  // Add the current combination to the result
            }
            return;
        }

        // Recursive case: pick the element if it's less than or equal to the target
        if(arr[index] <= target){
            ds.add(arr[index]);// Add the current element to the combination

            // Continue with the same index to allow repeated elements
            findCombination(index,arr,target-arr[index],ans,ds);

            ds.remove(ds.size()-1);// Backtrack by removing the last added element
            //or we can write ds.removeLast();
        }

        // Skip the current element and move to the next index
        findCombination(index+1,arr,target,ans,ds);

    }


}
