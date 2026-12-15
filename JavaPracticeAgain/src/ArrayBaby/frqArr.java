package ArrayBaby;
//Find the frequency of every element.
public class frqArr
{
    static void fre(int[] arr)
    {
        int n=arr.length;
        boolean[] visited=new boolean[n];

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
            System.out.println(arr[i]+" -> "+count);
        }
    }

    static void main() {
        fre(new int[]{3,2,1,3,1,2,3});
    }

}
