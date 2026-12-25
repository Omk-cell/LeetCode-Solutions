class Solution {
    public int[] sortedSquares(int[] nums) {

        ArrayList<Integer> neg = new ArrayList<>();
        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> result = new ArrayList<>();

        // Separate negative and positive numbers
        for (int num : nums) {
            if (num < 0)
                neg.add(num);
            else
                pos.add(num);
        }

        // Square negative numbers
        for (int i = 0; i < neg.size(); i++) {
            int num = neg.get(i);
            neg.set(i, num * num);
        }

        // Reverse negative list
        Collections.reverse(neg);

        // Square positive numbers
        for (int i = 0; i < pos.size(); i++) {
            int num = pos.get(i);
            pos.set(i, num * num);
        }

        // Merge both lists in sorted order
        int i = 0, j = 0;

        while (i < neg.size() && j < pos.size()) {

            if (neg.get(i) < pos.get(j)) {
                result.add(neg.get(i));
                i++;
            } else {
                result.add(pos.get(j));
                j++;
            }
        }

        // Add remaining negative numbers
        while (i < neg.size()) {
            result.add(neg.get(i));
            i++;
        }

        // Add remaining positive numbers
        while (j < pos.size()) {
            result.add(pos.get(j));
            j++;
        }

        // Convert ArrayList into int[]
        int[] arr = new int[result.size()];

        for (int k = 0; k < result.size(); k++) {
            arr[k] = result.get(k);
        }

        return arr;
    }
}