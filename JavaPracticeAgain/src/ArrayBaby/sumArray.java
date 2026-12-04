package ArrayBaby;

public class sumArray
{
    static void main() {
        int[] arr={1,2,3,4};
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            sum=sum+arr[i];
        }
        System.out.println("Sum of all array elemets: "+sum);
    }
}
