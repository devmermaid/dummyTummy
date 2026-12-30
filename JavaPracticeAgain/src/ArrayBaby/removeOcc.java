package ArrayBaby;
//Remove all occurrences of a given element.
public class removeOcc {

    static void remove(int[] a, int target) {
        int[] b = new int[a.length];
        int ind = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] != target) {
                b[ind] = a[i];
                ind++;
            }
        }

        int[] result = java.util.Arrays.copyOf(b, ind);
        System.out.println("After removed: " + java.util.Arrays.toString(result));
    }

    public static void main(String[] args) {
        remove(new int[]{2, 3, 3}, 3);          // [2]
    }
}