package ArrayBaby;

import java.util.Arrays;

//Find union of two arrays

//This code has been written with my bare hands, heheheheh :)
public class unionArr
{
    /**
     * @param arr: what we should look into
     * @param size: arrays size
     * @param x: Element we want to fin
     * @return: this returns method return value we mentioned while declaring
     */
    static boolean exists(int[] arr, int size, int x)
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

    static int[] union(int[] a, int[] b)
    {
        int[] temp=new int[a.length+b.length];
        int ind=0;
        for(int i:a)
        {
            if(!exists(temp,ind,i))
            {
                temp[ind]=i;
                ind++;
            }
        }

        for(int j:b)
        {
            if(!exists(temp, ind, j))
            {
                temp[ind]=j;
                ind++;
            }
        }
        return Arrays.copyOf(temp, ind);
    }

    static void main() {
        int[] a={2,3,4};
        int[] b={6,3,8};
        System.out.println(Arrays.toString(union(a,b)));
    }
}
