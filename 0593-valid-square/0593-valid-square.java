import java.util.Arrays;

class Solution {
    public boolean validSquare(int[] p1, int[] p2, int[] p3, int[] p4) {
        // root((y2-y1)^2 + (x2-x1)^2)
        double s1 = distance(p1[0], p1[1], p2[0], p2[1]);
        double s2 = distance(p2[0], p2[1], p3[0], p3[1]);
        double s3 = distance(p3[0], p3[1], p4[0], p4[1]);
        double s4 = distance(p1[0], p1[1], p4[0], p4[1]);

        double d1 = distance(p1[0], p1[1], p3[0], p3[1]);
        double d2 = distance(p2[0], p2[1], p4[0], p4[1]);

        double[] arr = {s1, s2, s3, s4, d1, d2};
        Arrays.sort(arr);

        if(arr[0] > 0 && arr[0] == arr[1] && arr[1] == arr[2] && arr[2] == arr[3] && arr[4] == arr[5]) return true;
        
        return false;
    }

    public double distance(int x1, int y1, int x2, int y2) {
        double a = Math.pow(Math.abs(y2 - y1), 2);
        double b = Math.pow(Math.abs(x2 - x1), 2);
        double dis = Math.sqrt(a + b);

        return dis;
    }
}
