class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
         int[] temp = new int[nums1.length];
        int a = 0;

        for (int i = 0; i < nums1.length; i++) {

            for (int j = 0; j < nums2.length; j++) {

                if (nums1[i] == nums2[j]) {

                    temp[a] = nums1[i];
                    a++;

                    nums2[j] = -1;
                    break;
                }
            }
        }

        int[] ans = new int[a];

        for (int i = 0; i < a; i++) {
            ans[i] = temp[i];
        }

        return ans;

    }
}