package ArrayBaby;

public class countDup
{
    static void printDuplicates(int[] arr) {
        int n = arr.length;
        boolean[] visited = new boolean[n];
        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (visited[i]) {
                continue;                       // already counted, skip
            }

            int count = 1;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] == arr[i]) {
                    visited[j] = true;          // mark the repeat (j, not i!)
                    count++;
                }
            }

            if (count > 1) {                    // the only new line
                System.out.println(arr[i] + " ");
                found = true;
            }
            if(count<=1)
            {
                System.out.println("Exact one ele: "+arr[i]);// unique ele or no duplicates
            }
        }

        if (!found) {
            System.out.println("No duplicates");
        }
    }

    static void main() {
        printDuplicates(new int[]{1, 2, 3, 2, 1, 4, 2, 5});   // 1 2
    }
}
