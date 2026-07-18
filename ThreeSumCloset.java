package Week1;

public class ThreeSumCloset {
    public int threeSumClosest(int[] nums, int target) {
        int arrSize = nums.length - 1;
        int ans = 0, minGap = Integer.MAX_VALUE;

        for (int i = 0; i <= arrSize; i++){
            for (int j = 0; j <= arrSize - 1; j++){
                if (nums[j] > nums[j + 1]){
                    int mid = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = mid;
                }
            }
        }

        for (int i = 0; i <= arrSize; i++) System.out.print(nums[i] + " ");
        System.out.println();
        for (int i = 0; i <= arrSize; i++){
            int k = arrSize;
            for (int j = i + 1; j <= arrSize - 1; j++){
                while (k - 1 > j){
                    if (nums[k] <= target - nums[i] - nums[j]) break;
                    k--;
                }
                int sumLower = nums[k] + nums[i] + nums[j];
                if (k != arrSize){
                    int sumUpper = nums[k + 1] + nums[i] + nums[j];
                    if (Math.abs(target - sumUpper) < minGap){
                        minGap = Math.abs(target - sumUpper);
                        System.out.println(i + " " + j + " " + (k + 1) + " " + sumUpper);
                        ans = sumUpper;
                    }
                }

                if (Math.abs(target - sumLower) < minGap){
                    minGap = Math.abs(target - sumLower);
                    System.out.println(i + " " + j + " " + k + " " + sumLower);
                    ans = sumLower;
                }
            }
        }
        return ans;
    }
}
