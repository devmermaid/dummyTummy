package ArrayBaby;

public class countPos{

    int count1=0;
    int count2=0;
    public void display(int[] arr)
    {
        for (int i : arr) {
            if (i > 0) {
                count1++;
            } else {
                count2++;
            }
        }
        System.out.println("Positive: "+count1);
        System.out.println("Negative: "+count2);
    }
    static void main() {
        countPos obj=new countPos();
        obj.display(new int[]{-2,4,5,6,-7,-2,-3,9});
    }
}
