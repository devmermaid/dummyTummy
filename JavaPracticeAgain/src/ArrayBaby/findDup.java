package ArrayBaby;

public class findDup
{
    static void frq(int[] arr)
    {
        int n=arr.length;
        for(int i=0;i<n;i++)
        {
            int count=1;
            if(arr[i]==arr[i+1])
            {

            }
            System.out.println(arr[i]+" -> "+ count);
        }
    }
    static void main() {
        frq(new int[]{3,2,1,3,2});
    }
}
