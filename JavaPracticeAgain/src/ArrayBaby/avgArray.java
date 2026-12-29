package ArrayBaby;
//find avg of arr
public class avgArray
{
    static void main() {
        int[] arr={1,2,3,4};
        int sum=0;
        int count=0;
        for(int i=0;i<arr.length;i++)
        {
            sum=sum+arr[i];
            count++;
        }
        System.out.println("Sum: "+sum);
        System.out.println("Count: "+count);
        double avg=(double)sum/count; //Type casting in java
        System.out.println("Average: "+avg);
    }
}
