class CountVowels{

    public static int count(String s){

        int c=0;

        s=s.toLowerCase();

        for(char ch:s.toCharArray()){

            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
                c++;
        }

        return c;
    }

    public static void main(String[] args){

        System.out.println(count("Programming"));
    }
}
