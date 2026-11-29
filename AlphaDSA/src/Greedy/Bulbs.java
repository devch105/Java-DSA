package Greedy;

public class Bulbs {
    public static void main(String[] args) {
        
        int arr[] = {0,1,0,1,1,0};
        System.out.println("Answer : "+bruteForce(arr));
    }

    public static int bruteForce(int arr[]){
        int count =0;

        for(int i=0; i<arr.length; i++){
            if(arr[i]==1){
                continue;
            }
            arr[i]=1;
            count++;
            int  j =i+1;
            while(j<arr.length){
                if(arr[j]==1){
                    arr[j]=0;
                }else{
                    arr[j]=1;
                }
                j++;
            }
        }
        return  count;
    }


    public static int optimized(int[] arr) {
    int count = 0;
    int flip = 0;

    for (int i = 0; i < arr.length; i++) {

        int current = arr[i];

        if (flip % 2 == 1) {
            current = 1 - current;
        }

        if (current == 0) {
            count++;
            flip++;
        }
    }

    return count;
}
}
