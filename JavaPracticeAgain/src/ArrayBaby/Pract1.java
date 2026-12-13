package ArrayBaby;
//Daily sales analysis: An array stores sales for 30 days.
// Find the highest sales, lowest sales, average sales and the
//day with the highest sales
public class Pract1
{
    static void main() {
        int[] arr={234,453,123,456,345,346,2378,546,375,987,346,567,1234};
        //find largest sales
int day=1;
        int max=arr[0];
        for(int i=0;i< arr.length;i++)
        {
            if(arr[i]>max)
            {
                max=arr[i];
                day=i+1;
            }
        }
        System.out.println("Number of highest sales: "+max);

        int min=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]<min)
            {
                min=arr[i];
            }
        }
        System.out.println("Number of lowest sales: "+min);
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            sum=sum+arr[i];
        }
        System.out.println("Number of total sales: "+sum);

        double avg=(double)sum/arr.length;
        System.out.println("Average sales: "+ avg);

        System.out.println("Highest sales day: "+day);

    }
}
