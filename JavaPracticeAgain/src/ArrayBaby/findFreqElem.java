package ArrayBaby;
// Find the frequency of a given target element.

public class findFreqElem
{
    static void frq(int[] arr, int ele)
    {
        int count=0;
        for(int i=0;i<arr.length;i++)
        {
            if(ele==arr[i])
            {
             count++;
            }
        }
        System.out.println("Count of given element: "+ count);
    }
    static void main() {
        frq(new int[]{2,3,2}, 2);
    }
}
