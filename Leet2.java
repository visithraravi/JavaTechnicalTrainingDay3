import java.util.*;
//50 LEET CODE
 class Solution {
   
     public double myPow (double x,int n){
        long exp=n;
        if(exp<0){
          x=1/x;
          exp=-exp;
        }
        double res =1;
        while(exp>0){
          if(exp%2==1){
            res=res*x;
          }
        
        x*=x;
        exp=exp/2;
        }
        return res;
      
    }
}
class Main{
public static void main(String args[])
{
Solution s=new Solution();
double res=s.myPow(2.10000,3);
System.out.println(res);
  res=s.myPow(2.00000,-2);
System.out.println(res);

}
}