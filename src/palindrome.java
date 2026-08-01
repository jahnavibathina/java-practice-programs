class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int reversedHalf = 0;

        while (x > reversedHalf) {
            reversedHalf = reversedHalf * 10 + x % 10;
            x /= 10;
        }
        return x == reversedHalf || x == reversedHalf / 10;
    }
    public static void main(String[] args){
        Solution s=new Solution();
        int number=121;
        boolean result =s.isPalindrome(number);
        System.out.println(number+"is palindrome"+result);
    }
}
