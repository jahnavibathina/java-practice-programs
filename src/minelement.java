class MinimumElement {

    public static int min(int[] arr) {
        int min = arr[0];

        for (int n : arr)
            if (n < min)
                min = n;

        return min;
    }

    public static void main(String[] args) {
        int[] arr = {8,2,5,1,9};
        System.out.println(min(arr));
    }
}
