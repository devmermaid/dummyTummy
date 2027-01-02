package ArrayBaby;

import java.util.Arrays;

//Separate even and odd elements into two arrays
public class sptEvenOdd
{
    void display(int[] arr)
    {
        int[] even=new int[arr.length];
        int[] odd=new int[arr.length];
        int ind1=0;
        int ind2=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]%2==0)
            {
                even[ind1]=arr[i];
                ind1++;
            }
            else
            {
                odd[ind2]=arr[i];
                ind2++;
            }
        }
        for(int i=0;i<ind1;i++)
        {
            System.out.println("even: "+even[i]);
        }
        for(int j=0;j<ind2;j++)
        {
            System.out.println("Odd: "+odd[j]);
        }
    }
    static void main() {
        sptEvenOdd s=new sptEvenOdd();
        s.display(new int[]{2,3,4,5,7});
    }
}
