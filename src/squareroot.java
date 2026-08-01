class SquareRoot {

    public static int mySqrt(int x) {

        int i = 0;

        while ((long) i * i <= x)
            i++;

        return i - 1;
    }

    public static void main(String[] args) {

        System.out.println(mySqrt(17));
    }
}
