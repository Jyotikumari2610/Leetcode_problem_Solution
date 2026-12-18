class Solution {
    public String convertToBase7(int num) {
        if(num==0){
            return "0";
        }
        boolean ntive=num<0;
        num=Math.abs(num);
        String rev="";
        while(num>0){
            int digit=num%7;
            rev=digit+rev;
            num=num/7;
        }
        if(ntive){
            return "-"+rev;
        }
        return rev;
    }
}