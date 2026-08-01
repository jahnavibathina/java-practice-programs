class PositiveNegativeCount {

    public static void main(String[] args) {

        int[] arr = {-3,5,-1,6,0,-7};

        int positive = 0, negative = 0;

        for (int n : arr) {

            if (n > 0)
                positive++;
            else if (n < 0)
                negative++;
        }

        System.out.println("Positive = " + positive);
        System.out.println("Negative = " + negative);
    }
}
