class MaximumElement {

    public static int max(int[] arr) {
        int max = arr[0];

        for (int n : arr)
            if (n > max)
                max = n;

        return max;
    }

    public static void main(String[] args) {
        int[] arr = {4,8,2,10,6};
        System.out.println(max(arr));
    }
}
