import java.util.*;
import java.util.regex.*;
public class ThucHanh {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("===== MENU CHƯƠNG TRÌNH =====");
            System.out.println("1. Two Sum (Tìm cặp số có tổng bằng K)");
            System.out.println("2. Move Zeroes (Dồn số 0 về cuối)");
            System.out.println("3. Valid Palindrome (Chuỗi đối xứng)");
            System.out.println("4. Reverse Words (Đảo ngược từ)");
            System.out.println("5. Happy Number (Số hạnh phúc)");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bản: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    twoSum();
                    break;
                case 2:
                    moveZeroes();
                    break;
                case 3:
                    validPalindrome();
                    break;
                case 4:
                    reverseWords();
                    break;
                case 5:
                    happyNumber();
                    break;
                case 0:
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        } while (choice != 6);
    }
    //FR1
    static void twoSum() {
        int[] arr = {2, 7, 11, 15};
        System.out.print("Nhập target: ");
        int target = sc.nextInt();

        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("Tìm thấy tại vị trí: i = " + i + ", j = " + j);
                    found = true;
                    return;
                }
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy cặp số phù hợp.");
        }
    }
    //FR2
    static void moveZeroes() {
        int[] arr = {0, 1, 0, 3, 12};
        int index = 0;

        for (int num : arr) {
            if (num != 0) {
                arr[index++] = num;
            }
        }
        while (index < arr.length) {
            arr[index++] = 0;
        }

        System.out.println("Mảng sau khi dồn số 0:");
        System.out.println(Arrays.toString(arr));
    }
    //FR3
    static void validPalindrome() {
        System.out.print("Nhập chuỗi: ");
        String input = sc.nextLine();

        String cleaned = input.replaceAll("[^a-zA-Z]", "").toLowerCase();

        int left = 0, right = cleaned.length() - 1;
        boolean isPalindrome = true;

        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println("Kết quả: " + isPalindrome);
    }
    //FR4
    static void reverseWords() {
        System.out.print("Nhập chuỗi: ");
        String input = sc.nextLine();

        String[] words = input.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if (i != 0) sb.append(" ");
        }

        System.out.println("Chuỗi sau xử lý:");
        System.out.println(sb.toString());
    }
    //FR5
    static void happyNumber() {
        System.out.print("Nhập số n: ");
        int n = sc.nextInt();

        Set<Integer> seen = new HashSet<>();

        while (n != 1 && !seen.contains(n)) {
            seen.add(n);
            n = sumOfSquares(n);
        }

        if (n == 1) {
            System.out.println("Đây là số hạnh phúc");
        } else {
            System.out.println("Đây KHÔNG phải số hạnh phúc");
        }
    }

    static int sumOfSquares(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }
        return sum;
    }
}