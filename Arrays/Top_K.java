import java.util.*;

class Top_K{
    public static void main(String[] args) {
        int arr[]={1,1,2,2,2,3,3,3,3,4};

        HashMap<Integer,Integer> map=new HashMap<>();
        int k=3;
        for(int i=0;i<arr.length;i++){
            if(!map.containsKey(arr[i])){
                map.put(arr[i],1);
            }else{
                map.put(arr[i],map.get(arr[i])+1);
            }
        }

        List<Map.Entry<Integer,Integer>> list=new ArrayList<>(map.entrySet());
        Collections.sort(list,(a,b) -> b.getValue()-a.getValue());

        for(int i=0;i<k;i++){
            System.out.println(list.get(i).getKey());
        }
    }
}