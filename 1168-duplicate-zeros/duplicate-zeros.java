class Solution {
    public void duplicateZeros(int[] arr) {
        int[] temp = arr.clone();
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = temp[j];
            if (temp[j] == 0 && i + 1 < arr.length) {
                arr[++i] = 0;
            }
            j++;
        }
    }
}