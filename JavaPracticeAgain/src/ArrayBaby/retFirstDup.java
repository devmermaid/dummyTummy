package ArrayBaby;
//Find the first repeating element.
public class retFirstDup
{
    static int display(int[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[i]==arr[j])
                {
                    return arr[i];
                }
            }
        }
        return -1; //no return item, this is just to return something for asked data type for method above
    }

    static void main() {
        System.out.println("First duplicate: "+display(new int[]{2,3,2,4,5}));
    }
}
