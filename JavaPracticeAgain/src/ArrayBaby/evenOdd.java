package ArrayBaby;
//Count the number of even and odd elements.
public class evenOdd
{
    int count1=0;
    int count2=0;
    void res(int[] arr)
    {
        for(int i:arr)
        {
            if(i%2==0)
            {
                count1++;
            }
            else
            {
                count2++;
            }
        }
        System.out.println("Even: "+count1);
        System.out.println("Odd: "+count2);
    }
    static void main() {
        evenOdd obj=new evenOdd();
        obj.res(new int[]{2,3,4,1,3,9,6});
    }
}
