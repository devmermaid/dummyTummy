package ArrayBaby;

public class arrMAx
{
    static void main() {
        int[] arr={8,2,3,9};
        //find the largest one in array
        int max=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>max)
            {
                max=arr[i];
            }
        }
        System.out.println("MAx: "+max);

        //find the smallest one in array
        int min=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            if(min>arr[i])
            {
                min=arr[i];
            }
        }
        System.out.println("Min: "+min);
    }
}
