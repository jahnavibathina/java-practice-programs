import java.util.*;
class KidsWithCandies {

    public static List<Boolean> kidsWithCandies(int[] candies,int extraCandies){

        List<Boolean> list=new ArrayList<>();

        int max=0;

        for(int c:candies)
            max=Math.max(max,c);

        for(int c:candies)
            list.add(c+extraCandies>=max);

        return list;
    }

    public static void main(String[] args){

        int[] candies={2,3,5,1,3};

        System.out.println(kidsWithCandies(candies,3));
    }
}