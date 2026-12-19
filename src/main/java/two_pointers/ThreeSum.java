package two_pointers;

public class ThreeSum {
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        int size = nums.length;
        for(int i=0; i<nums.length; i++){
            if(i > 0 && nums[i] == nums[i - 1]){
                continue;
            }
            int target = -nums[i];
            int j=i+1;
            int k=size-1;
            while(j < k){
                if(nums[j] + nums[k] > target){
                    k--;
                }else if(nums[j] + nums[k] < target){
                    j++;
                }else{
                    List<Integer> res = new ArrayList<>();
                    res.add(nums[i]);
                    res.add(nums[j]);
                    res.add(nums[k]);

                    ans.add(new ArrayList<>(res));
                    int secondVal = nums[j];
                    while(j < k && nums[j] == secondVal){
                        j++;
                    }
                    int thirdVal = nums[k];
                    while(k > j && nums[k] == thirdVal){
                        k--;
                    }
                }
            }
        }

        return ans;
    }
}
