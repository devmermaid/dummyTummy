package ArrayBaby;
//move all zeros in end
import java.util.Arrays;

public class allZerotoEnd
{
    static int[] end(int[] arr)
    {
        int[] res=new int[arr.length];
        int ind=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]!=0) //When you create an array with new, Java fills every slot with a default value for that type.
                // here zeros where filled in all array as per length
            {
                res[ind]=arr[i];
                ind++;
            }
            else {
                System.out.println("Nothing found");
            }
        }
        return res;
    }
    static void main() {
        int[] arr={2,3,0,7,8};
        System.out.println(Arrays.toString(end(arr)));
    }
}
