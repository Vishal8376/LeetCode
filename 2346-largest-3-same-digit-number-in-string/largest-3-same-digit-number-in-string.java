class Solution {
    public String largestGoodInteger(String num) {
        String max = "";
        for(int i = 0; i <= num.length() - 3; i++){
            if(num.charAt(i) == num.charAt(i + 1) && num.charAt(i + 1) == num.charAt(i + 2)){
                if(max.length() == 0)
                    max = num.substring(i , i + 3);
                else
                    max = (Character.getNumericValue(num.charAt(i)) > Character.getNumericValue(max.charAt(0))) ? num.substring(i , i + 3) : max;
            }
        }
        return max;
    }
}