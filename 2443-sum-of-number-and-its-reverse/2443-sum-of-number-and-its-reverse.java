class Solution {
    public boolean sumOfNumberAndReverse(int num) {
        if(num==0) return true;
       for(int i=1;i<num;i++){
        int temp=i;
        i=temp;
        String b=""; 
        while(temp!=0){
            int rem=temp%10;;
            temp/=10;
            b+=rem;
        }
        int a=Integer.parseInt(b);
        if((a+i)==num) return true;
       }    
       return false;   
    }
}