public class BacktrackingSubsetsOfChar{
    public static void SingleSubSet(char[] arr, int index, String current) {
        if (index == arr.length) {
            System.out.println(current + " ");
            return;
        }

        // include current character
        SingleSubSet(arr, index + 1, current + arr[index] + " ");

        // exclude current character
        SingleSubSet(arr, index + 1, current);
    }

    public static void main(String[] args) {
        char[] arr = {'A', 'B', 'C'};
        SingleSubSet(arr, 0, "");
    }
}
