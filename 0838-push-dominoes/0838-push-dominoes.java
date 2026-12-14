
class Solution {
    public String pushDominoes(String dominoes) {
        int n = dominoes.length();
        char[] arr = dominoes.toCharArray();

        int[] forces = new int[n];
        int force = 0;

        // Left to right: R force
        for (int i = 0; i < n; i++) {
            if (arr[i] == 'R') {
                force = n;
            } else if (arr[i] == 'L') {
                force = 0;
            } else {
                force = Math.max(force - 1, 0);
            }
            forces[i] += force;
        }

        force = 0;

        // Right to left: L force
        for (int i = n - 1; i >= 0; i--) {
            if (arr[i] == 'L') {
                force = n;
            } else if (arr[i] == 'R') {
                force = 0;
            } else {
                force = Math.max(force - 1, 0);
            }
            forces[i] -= force;
        }

        // Determine final direction
        for (int i = 0; i < n; i++) {
            if (forces[i] > 0) arr[i] = 'R';
            else if (forces[i] < 0) arr[i] = 'L';
            else arr[i] = '.';
        }

        return new String(arr);
    }
}

