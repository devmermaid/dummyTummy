package ArrayBaby;

public class arraycount
{
    static void main() {
        int[] arr={1,2,3,4,6,5};
        int count=0;
        for(int i=0;i< arr.length;i++)
        {
            if(arr[i]>0)
            {
                count++;
            }
        }
        System.out.println(count);
    }
}
