import java.util.HashMap;
class Majority_Element{
    public static void main(String[] args) {
        int arr[]={2,1,2,4,4,4,4};
        HashMap<Integer,Integer> map=new HashMap<>();
        int count=1;
        for(int i=0;i<arr.length;i++){
            if(!map.containsKey(arr[i])){
                map.put(arr[i],count);
            }else{
                map.put(arr[i],map.get(arr[i])+1);
            }
        }
        int n=arr.length/2;
        for(var maj:map.entrySet()){
            if(maj.getValue()>n){
                System.out.println(maj.getKey());

            }
        }
    }
}