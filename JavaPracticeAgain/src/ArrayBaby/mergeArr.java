package ArrayBaby;
//merge two arrays
import java.util.Arrays;

public class mergeArr {
    static int[] merge(int[] a, int[] b)
    {
        int[] res=new int[a.length+b.length];
        int ind=0;
        for(int i=0;i<a.length;i++)
        {
            res[ind]=a[i];
            ind++;
        }
        for(int j=0;j<b.length;j++)
        {
            res[ind]=b[j];
            ind++;
        }
        return res;
    }
    static void main() {
        int[] a={1,2,3};
        int[] b={4,5,6};
        System.out.println(Arrays.toString(merge(a,b)));
    }
}
