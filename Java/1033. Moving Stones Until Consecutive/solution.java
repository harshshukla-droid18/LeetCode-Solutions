
import java.util.Arrays;

class Solution {

    public int[] numMovesStones(int a, int b, int c) {

        int[] stones = {a, b, c};

        Arrays.sort(stones);

        int x = stones[0];
        int y = stones[1];
        int z = stones[2];

        int leftGap = y - x;
        int rightGap = z - y;

        int minMoves;

        if (leftGap == 1 && rightGap == 1) {
            minMoves = 0;
        }
        else if (leftGap <= 2 || rightGap <= 2) {
            minMoves = 1;
        }
        else {
            minMoves = 2;
        }

        int maxMoves = (z - x) - 2;

        return new int[]{minMoves, maxMoves};
    }
}
