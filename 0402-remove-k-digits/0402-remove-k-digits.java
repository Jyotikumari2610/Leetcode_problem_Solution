class Solution {
    public String removeKdigits(String num, int k) {
     StringBuilder sb=new StringBuilder(num);//convert string to string builder
       while(k>0){
         int i=1;
         boolean removed=false;
         while(i<sb.length()){//traverse string builder from left to right
           //char ch=sb.charAt(i);
            char previous = sb.charAt(i-1);
            char current=sb.charAt(i);
            //compare adjacent digits
            if(previous>current){
                sb.deleteCharAt(i-1);
                k--;
                removed = true;
                break;
            }
            else{
                i++;
            }
         }
            if(!removed){
                break;
            }
         }
       // If k is still greater than 0, remove digits from the end
       while(k>0&& sb.length()>0){
            sb.deleteCharAt(sb.length()-1);
            k--;
        }
        //remove leading zeros
       while (sb.length() > 0 && sb.charAt(0) == '0') {
            sb.deleteCharAt(0);
        }
        // If the result is empty, return "0"
        if (sb.length() == 0) {
            return "0";
        }
        return sb.toString();
        
    }
}