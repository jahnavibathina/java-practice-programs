class MissingNumber {

    public static int missingNumber(int[] nums){

        int n=nums.length;

        int sum=n*(n+1)/2;

        for(int x:nums)
            sum-=x;

        return sum;
    }

    public static void main(String[] args){

        int nums[]={3,0,1};

        System.out.println(missingNumber(nums));
    }
}
