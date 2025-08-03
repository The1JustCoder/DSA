import java.util.Arrays;
class QuickSort
{
    public static void main(String[] args)
    {
        int[] arr = {4, 3, 6, 0, 9, 8, 7, 11, 5};
        Quick(arr, 0, arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    public static void Quick(int[] arr, int s, int e)
    {
        if(s<e)
        {
            int pI = partitionIndex(arr,s, e);
            Quick(arr, s, pI-1);
            Quick(arr, pI+1, e);
            // above two calls are interchangeable
        }
    }
    
    public static int partitionIndex(int[] arr,int s,int e)
    {
        int i = s;
        int j = e;
        int pivot = s;
        while(i<j)
        {
            while(i<=e && arr[i]<=arr[pivot])
            i++;
            while(j>=s && arr[j]>arr[pivot])
            j--;
            if(i<j)
            {
                int t = arr[i];
                arr[i] = arr[j];
                arr[j] = t;
            }
        }
        int t = arr[j];
        arr[j] = arr[pivot];
        arr[pivot] = t;
        return j;
    }
}
