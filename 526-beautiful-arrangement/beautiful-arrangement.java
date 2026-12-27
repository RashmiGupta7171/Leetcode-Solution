
class Solution {
    public int countArrangement(int n) {
        boolean[] visited = new boolean[n + 1];
        return backtrack(1, n, visited);
    }

    private int backtrack(int index, int n, boolean[] visited) {

        // All positions are filled
        if (index > n) {
            return 1;
        }

        int count = 0;

        for (int num = 1; num <= n; num++) {

            if (!visited[num] &&
                (num % index == 0 || index % num == 0)) {

                visited[num] = true;

                count += backtrack(index + 1, n, visited);

                // Backtracking
                visited[num] = false;
            }
        }

        return count;
    }
}
