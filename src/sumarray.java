class SumArray {

    public static int sum(int[] arr){

        int total=0;

        for(int x:arr)
            total+=x;

        return total;
    }

    public static void main(String[] args){

        int[] arr={1,2,3,4,5};

        System.out.println(sum(arr));
    }
}
