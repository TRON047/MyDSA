package Arrays_and_Arraylists;

public class MoveZero {
    static void moveZeroes(int[] nums) {
        int insertPos = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                if (i != insertPos) {
                    nums[insertPos] = nums[i];
                    nums[i] = 0;
                }
                insertPos++;
            }
        }

    }

    public static void main(String[] args) {
        int[] nums = {2,0,3,0,4,0,8,9,2,0,1,6 };
        moveZeroes(nums);
        for(int arr : nums)
        {
            System.out.print(arr + " ");
        }

    }
}
