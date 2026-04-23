import java.util.HashMap;

class Single_Number{
    public static void main(String[] args) {
        int arr[]={2,2,1,1,4};

        HashMap<Integer,Integer> map=new HashMap<>();
        int count=1;
        for(int i=0;i<arr.length;i++){
        if(!map.containsKey(arr[i])){
            map.put(arr[i],count);
        }else{
            map.put(arr[i],map.get(arr[i])+1);
        }
    }
    for(var entry:map.entrySet()){
        if(entry.getValue()==1){
            System.out.println(entry.getKey());
        }
    }

    }
}