import java.util.*;
public class removeDuplicate {
    public static void main(String[] args) {
        
    //1.without using in build fun
    System.out.println("without using inbuild fun");
    int arr[]={1,2,3,2,4,2,1};
    int temp[]=new int[arr.length];
    int uniqueCount = 0;
    
    for(int i=0 ; i<arr.length ; i++){
         
        boolean flag=false;

        for(int j=0;j<uniqueCount;j++){
            if(arr[i]==temp[j]){
                flag=true;
                break;
            }
        }
        if(!flag){
            temp[uniqueCount++]=arr[i];
        }

    }
              //without inbuild 
    
     // System.out.println("Array without duplicates:");
    //for(int i=0;i<uniqueCount;i++){
      //  System.out.println(temp[i]);
   // }

   //inbuild functions
   int remove[]=Arrays.copyOf(temp, uniqueCount);
    System.out.println(Arrays.toString(remove));
   
    System.out.println("using inbuild function");
    int remove1[]=Arrays.stream(arr).distinct().toArray();
    // [1,2,3,2,1]----->(1,2,3,2,1).distinct()------>(1,2,3).toArray()----->[1,2,3]
    System.out.println(Arrays.toString(remove1));
    //System.out.println(Arrays.stream(arr).distinct().toArray().toString());
}
}
