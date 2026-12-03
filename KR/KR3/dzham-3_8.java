import java.util.*;

class Dzham3_8 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        int[] numbers = new int[in.nextInt()];
        for (int j = 0; j < numbers.length; j++) {
            numbers[j] = in.nextInt();
        }
        List<Integer> starts = new ArrayList<>();
        int longest = 0;
        for (int start = 0; start < numbers.length; start++) {
            int end = start + 1;
            if (end < numbers.length) {
                int direction = Integer.compare(numbers[end], numbers[start]);
                while (direction != 0 && end < numbers.length &&
                        Integer.compare(numbers[end], numbers[end - 1]) == direction) {
                    end++;
                }
            }
            int length = end - start;
            if (length > longest) {
                longest = length;
                starts.clear();
            }
            if (length == longest) {
                starts.add(start);
            }
            if (length > 2) {
                start = end - 2;
            }
        }
        for (int position : starts) {
            StringJoiner line = new StringJoiner(" ");
            for (int j = position; j < position + longest; j++) {
                line.add(Integer.toString(numbers[j]));
            }
            System.out.println(line);
        }
    }

}
