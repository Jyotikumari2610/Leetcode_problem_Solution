class Solution {
    public int secondHighest(String s) {
       /* //the approach is like find out and store the integer value of string by stringbuilder 
       and then use hashset to store that value thatis storing only unique elements after that perform the operation to find the secondlargest element of that set//
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                sb.append(ch);
            }
        }
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<sb.length();i++){
            set.add(sb.charAt(i)-'0');
        }
        int largest=Integer.MIN_VALUE;
        int scndLargest=Integer.MIN_VALUE;
        for(int num:set){
            if(num>largest){
                scndLargest=largest;
                largest=num;
            }else if(num>scndLargest && num!=largest){
                scndLargest=num;
            }
        }
        return (scndLargest!=Integer.MIN_VALUE)?scndLargest:-1;*/
        int fst=-1,scnd=-1;
        for(char ch:s.toCharArray()){
            if(ch>='0' && ch<='9'){
            int num=ch-'0';
            if(num>fst){
                scnd=fst;
                fst=num;
            }else if(num>scnd && num!=fst){
                scnd=num;
            }
            }
        }
        return (scnd!=-1)?scnd:-1;
    }
}