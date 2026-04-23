import java.util.HashSet;
class Contains_duplicate{
    public static void main(String[] args) {
        int arr[]={1,2,3,5};
        HashSet<Integer> set=new HashSet<>();

        for(int i=0;i<arr.length;i++){
            if(!set.contains(arr[i])){
                set.add(arr[i]);
            }
            else{
                System.out.println("True");
                break;
            }
        }
        if(arr.length==set.size()){
            System.out.println("False");
        }
    }
}