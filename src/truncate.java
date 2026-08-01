class TruncateSentence {

    public static String truncateSentence(String s,int k){

        String[] words=s.split(" ");

        StringBuilder ans=new StringBuilder();

        for(int i=0;i<k;i++){

            ans.append(words[i]);

            if(i!=k-1)
                ans.append(" ");
        }

        return ans.toString();
    }

    public static void main(String[] args){

        System.out.println(truncateSentence("Hello how are you Contestant",4));
    }
}
