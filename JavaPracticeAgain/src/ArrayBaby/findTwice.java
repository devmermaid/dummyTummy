package ArrayBaby;
//Print elements that appear exactly twice.
public class findTwice
{
    static void twice(int[] arr)
    {
        int n=arr.length;
        boolean[] visited=new boolean[n];
        boolean found=false;

        for(int i=0;i<n;i++)
        {
            if(visited[i])
            {
                continue;
            }

            int count=1;
            for(int j=i+1;j<n;j++)
            {
                if(arr[j]==arr[i])
                {
                    visited[j]=true;
                    count++;
                }
            }

            if(count==2)
            {
                System.out.print(arr[i]+" ");
                found=true;
            }
        }
        if(!found)
        {
            System.out.println("Did not found any element");
        }
    }
    static void main() {
        twice(new int[]{2,2,3,4,5,3});
    }
}
