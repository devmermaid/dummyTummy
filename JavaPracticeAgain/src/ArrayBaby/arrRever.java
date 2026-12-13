package ArrayBaby;
//Reverse array
//Not using second array just doing the swap
public class arrRever
{
    static void main() {
         int[] arr={3,2,1};
         int left=0;
         int right= arr.length-1;
         while(left<right)
         {
             int temp=arr[left];
             arr[left]=arr[right];
             arr[right]=temp;
             left++;
             right--;
         }
        for(int i:arr)
        {
            System.out.print(i);
        }
    }
}
