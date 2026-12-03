import java.math.BigInteger;
import java.util.Scanner;
import java.util.Stack;

class Dzham7_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BigInteger number = input.nextBigInteger();
        Stack<Character> digits = new Stack<>();
        for (char digit : number.abs().toString().toCharArray()) {
            digits.push(digit);
        }

        StringBuilder reversed = new StringBuilder();
        while (!digits.empty()) {
            reversed.append(digits.pop());
        }

        BigInteger result = new BigInteger(reversed.toString());
        System.out.println(number.signum() < 0 ? result.negate() : result);
    }
}
