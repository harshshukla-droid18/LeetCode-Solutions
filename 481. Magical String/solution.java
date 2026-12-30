class Solution {
    public int magicalString(int n) {
        if (n == 1) return 1;
        if (n == 2) return 1;
        if (n == 3) return 1;

        int[] s = new int[n];

        s[0] = 1;
        s[1] = 2;
        s[2] = 2;

        int count = 1;
        int index = 2;
        int num = 1;

        for (int i = 3; i < n; ) {
            int length = s[index];

            for (int j = 0; j < length && i < n; j++) {
                s[i] = num;

                if (num == 1) {
                    count++;
                }

                i++;
            }

            num = 3 - num;
            index++;
        }

        return count;
    }
}