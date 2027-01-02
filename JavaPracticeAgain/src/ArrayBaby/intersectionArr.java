package ArrayBaby;
//Find the intersection of two arrays.
import java.util.Arrays;

public class intersectionArr
{
    static boolean exists(int[] arr,int size,int x)
    {
        for(int i=0;i<size;i++)
        {
            if(arr[i]==x)
            {
                return true;
            }
        }
        return false;
    }

    static int[] inter(int[] a, int[]b)
    {
        int[] temp=new int[a.length];//bcz result can't be greater than a or b
        int ind=0;
        for(int i:a)
        {
            if(exists(b, b.length, i) && !exists(temp, ind, i))
            {
                temp[ind]=i;
                ind++;
            }
        }
        return Arrays.copyOf(temp, ind);
    }
    static void main() {
        System.out.println(Arrays.toString(inter(new int[]{2,3,4},new int[]{3,4,5})));
    }
}
