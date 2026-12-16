class Solution{
public int numberOfSteps(int num){
int cnt=0;
for(;num>0;cnt++){
if(num%2==0){
num=mun/2;
}
else{
num=num-1;
}
return cnt;
}