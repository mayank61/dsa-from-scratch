package algorithms;



public class MergeSort {
    public MergeSort() {
        super();
    }


    public static  void mergeSort(int[] arr){
        sortArray(arr,0,arr.length-1);



    }

    private static void sortArray(int[] arr, int i, int j) {
        if(i<j){
            int mid=i+(j-i)/2;
            sortArray(arr,i,mid);
            sortArray(arr,mid+1,j);
            mergeSortedArray(arr,i,mid,j);
        }


    }

    private static void mergeSortedArray(int[] arr, int s, int m, int e) {
        /// we have sorted array  one is from i to m and second is m+1 to j
        //size of first array
        int n1=m-s+1;
        int n2=e-m;
        // since we want to now merge this n1 and n2 elements in same array
        int[] Left =new int[n1];
        int[] Right=new int[n2];
        fillArray(Left,arr,s,m);
        fillArray(Right,arr,m+1,e);
        int k=s;
        int i=0;
        int j=0;
        while (i<n1 && j<n2){
            if(Left[i]<=Right[j]){
                arr[k]=Left[i];
                i++;
            }else{
                arr[k]=Right[j];
                j++;
            }
            k++;
        }
        while(i<n1){
            arr[k]=Left[i];
            k++;
            i++;
        }
        while(j<n2){
            arr[k]=Right[j];
            j++;
            k++;
        }


    }

    private static void fillArray(int[] new_arr, int[] arr, int s, int e) {
        for(int i=0;i<new_arr.length;i++){
            new_arr[i]=arr[i+s];
        }


    }

}
