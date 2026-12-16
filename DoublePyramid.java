import java.util.*;
 public class DoublePyramid{
  public static void main(String args[]){
    Scanner sc= new Scanner (System.in);
    System.out.println("enter no:");
    int n =sc.nextInt();
   
    for(int i=1;i<=n;i++)
    {
      for(int s=i;s<=n;s++)
      {
        System.out.print(" ");
      }
      for(int j=1;j<=i;j++){
        System.out.print( j +" ");
       
      }
      
       System.out.println();
    }
    for(int i=n;i>=1;i--)
    {
      for(int s=i;s<=n;s++)
      {
        System.out.print(" ");
      }
      for(int j=1;j<=i;j++){
        System.out.print( j +" ");
       
      }
       System.out.println();
  }
  }
 }
