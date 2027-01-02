class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int candidate1 = 0;
        int candidate2 = 0;

        int c1 = 0;
        int c2 = 0;

        for(int n: nums) {
            if(n == candidate1) {
                c1++;
            } else if(n == candidate2) {
                c2++;
            } else if(c1 == 0) {
                candidate1 = n;
                c1 = 1;
            } else if(c2 == 0) {
                candidate2 = n;
                c2 = 1;
            } else {
                c1--;
                c2--;
            }
        }

        c1 = 0;
        c2 = 0;
        for(int n: nums) {
            if(n == candidate1) c1++;
            else if(n == candidate2) c2++;
        }
        
        List<Integer> result = new ArrayList<>();

        if (c1 > nums.length / 3) {
            result.add(candidate1);
        }

        if (c2 > nums.length / 3) {
            result.add(candidate2);
        }

        return result;

    }
}