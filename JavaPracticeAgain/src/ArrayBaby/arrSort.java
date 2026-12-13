package ArrayBaby;

public class arrSort
{
    //first approach
    static void display(int[] arr)
    {
        for(int i=0;i<arr.length-1;i++)
        {
            if(arr[i]>arr[i+1])
            {
                System.out.println("Not sorted");
                return;
            }
        }
        System.out.println("Sorted");
    }

    //second approach

    static int sort(int[] arr1)
    {
        int count=0;
        for(int i=0;i< arr1.length-1;i++)
        {
            if(arr1[i]>arr1[i+1])
            {
                count++;
            }
        }
        return count;
    }

    //third approach

    static void sort2(int[] arr2)
    {
        for(int i=0;i< arr2.length-1;i++)
        {
            if(arr2[i]>arr2[i+1])
            {
                System.out.println("Not sorted");
                return;
            }
        }
        System.out.println("Sorted");
    }

    static void main() {
        //1
        display(new int[]{1,3,5});

        int[] arr1={7,3,4,6};
        //2
        if(sort(arr1)==0)
        {
            System.out.println("Sorted");
        }
        else
        {
            System.out.println("Not sorted");
        }
//3
        arrSort obj=new arrSort();
        obj.sort2(new int[]{2,3,4,5});
    }
}
