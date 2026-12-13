package ArrayBaby;
//Search for an element using Linear Search.
public class linSearch
{
    static void main() {
        int[] arr={4,1,3,2};
        int ele=2;
        boolean res=false;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==ele)
            {
                res=true;
                break;
            }
        }

        if(res)
        {
            System.out.println("Found");
        }
        else
        {
            System.out.println("not");
        }
    }
}
