package ArrayBaby;
//copy one array into another empty array
public class copyArr
{
    static int[] copy(int[] a)
    {
        int[] b=new int[a.length];
        for(int i=0;i<a.length;i++){
            b[i]=a[i];
        }
        return b;
    }
    static void main() {
        int[] a={2,3,1,4};
        int[] b=copy(a);
        System.out.println(java.util.Arrays.toString(a));
    }
}
