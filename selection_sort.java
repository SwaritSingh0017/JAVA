public class selection_sort {
    public static void main(String[] args) {
        int arr[] = {2,5,1,4,9};
        int n = arr.length;
        
        for(int i=0; i<n-1; i++){
            int small = i;
            for (int j = i+1; j < n; j++) {
                if(arr[small]>arr[j]){
                    small = j;
                }
            }

            int temp = arr[small];
            arr[small] = arr[i];
            arr[i] = temp;

        }

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
    
}
