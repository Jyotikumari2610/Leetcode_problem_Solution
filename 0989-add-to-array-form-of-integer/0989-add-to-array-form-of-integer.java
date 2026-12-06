class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        ArrayList<Integer>list=new ArrayList<>();
        int i=num.length-1;
        int carry=0;
        while(i>=0|| k>0 ||carry>0){
                int dig1=0;
                int dig2=0;
                if(i>=0){
                    dig1=num[i];
                }
                dig2=k%10;
                int sum=dig1+dig2+carry;
                int result=sum%10;
                carry=sum/10;
                list.add(result);
                i--;
                k=k/10;
            }
        Collections.reverse(list);
        return list;
    }
}