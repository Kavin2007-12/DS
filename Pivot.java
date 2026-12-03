
public class Pivot {
    public static void main(String[] args) {

        int[] nums = {1, 7, 3, 6, 5, 6};

        int totalSum = 0;
        int leftSum = 0;

        // Step 1: Calculate total sum
        for (int i = 0; i < nums.length; i++) {
            totalSum += nums[i];
        }

        // Step 2: Find pivot index
        for (int i = 0; i < nums.length; i++) {

            totalSum -= nums[i];

            if (leftSum == totalSum) {
                System.out.println("Pivot Index: " + i);
                return;
            }

            leftSum += nums[i];
        }

        System.out.println("Pivot Index: -1");
    }
}

