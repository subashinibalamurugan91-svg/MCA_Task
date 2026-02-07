package array;

public class SearchElement {
    public static void main(String[] args) {
        int[] arr = {1, 4, 7};
        int search = 4;
        boolean found = false;

        for (int x : arr) {
            if (x == search) {
                found = true;
                break;
            }
        }

        System.out.println(found ? "Present" : "Not Present");
    }
}
