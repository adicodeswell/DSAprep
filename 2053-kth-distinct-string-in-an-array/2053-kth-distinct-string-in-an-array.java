class Solution {
    public String kthDistinct(String[] arr, int k) {
        int count = 0;
        if(arr.length == 1 && k == 1) return arr[0];

        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr.length; j++) {
                if(i == j) continue;

                if(arr[i].equals(arr[j])) break;

                if(j == arr.length - 1) count++;
                if(i == arr.length - 1 && j == arr.length - 2) count++;

            }
            if(count == k) {
                return arr[i];
            }
        }

        return "";
    }
}