class Solution {
    public int findMinMoves(int[] machines) {
        int n = machines.length;
        int total = 0;

        for (int dress : machines) {
            total += dress;
        }

        if (total % n != 0) {
            return -1;
        }

        int target = total / n;
        int moves = 0;
        int balance = 0;

        for (int dress : machines) {
            int diff = dress - target;

            balance += diff;
            moves = Math.max(moves, Math.max(Math.abs(balance), diff));
        }

        return moves;
    }
}
