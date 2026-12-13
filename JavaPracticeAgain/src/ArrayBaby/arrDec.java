package ArrayBaby;
//find if array sorted in descending order
public class arrDec
{
    static void sort(int[] arr)
    {
        for(int i=0;i<arr.length-1;i++)
        {
            if(arr[1]<arr[i+1])
            {
                System.out.println("Not sorted");
                return;
            }
        }
        System.out.println("Sorted");
    }
    static void main() {
        sort(new int[]{4,3,1});
    }
}
