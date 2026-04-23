import java.util.HashMap;
class Two_Sum{
    public static void main(String[] args) {
        int a[]={2,7,11,15};
        int target=9;
        int num=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<a.length;i++){
            num=a[i];
            int sum=target-num;
            if(map.containsKey(sum)){
                System.out.println(map.get(sum)+" "+i);
            }else{
                map.put(num,i);
            }
        }
    }
}
