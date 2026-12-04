class ThirdSmallest {
    public static void main(String[] args) {

        int arr[] = {10, 25, 5, 40, 30, 2};

        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        int third = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < first) {
                third = second;
                second = first;
                first = arr[i];
            }
            else if (arr[i] < second && arr[i] != first) {
                third = second;
                second = arr[i];
            }
            else if (arr[i] < third && arr[i] != first && arr[i] != second) {
                third = arr[i];
            }
        }

        if (third == Integer.MAX_VALUE) {
            System.out.println("Third smallest number does not exist");
        } else {
            System.out.println("Third Smallest Number: " + third);
        }
    }
}