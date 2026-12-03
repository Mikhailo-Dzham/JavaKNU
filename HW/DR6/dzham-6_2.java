import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

class Dzham6_2 {
    public static void main(String[] args) throws IOException {
        int count = args.length == 0 ? 10 : Integer.parseInt(args[0]);
        if (count < 0) {
            System.out.println("Кількість чисел має бути невід’ємною.");
            return;
        }

        Random random = args.length < 2 ? new Random() : new Random(Long.parseLong(args[1]));
        Path inputFile = Path.of("input.bin");
        writeNumbers(inputFile, count, random);
        transform(inputFile);
    }

    static void writeNumbers(Path file, int count, Random random) throws IOException {
        try (DataOutputStream output = new DataOutputStream(Files.newOutputStream(file))) {
            for (int i = 0; i < count; i++) {
                output.writeInt(random.nextInt(21) - 10);
            }
        }
    }

    static void transform(Path file) throws IOException {
        BigInteger product = BigInteger.ONE;
        try (DataInputStream input = new DataInputStream(Files.newInputStream(file));
             DataOutputStream absolute = new DataOutputStream(Files.newOutputStream(Path.of("absolute.bin")));
             DataOutputStream doubled = new DataOutputStream(Files.newOutputStream(Path.of("changed.bin")))) {
            for (long left = Files.size(file); left > 0; left -= Integer.BYTES) {
                int number = input.readInt();
                boolean even = number % 2 == 0;
                if (even) {
                    product = product.multiply(BigInteger.valueOf(number));
                }
                absolute.writeInt(number < 0 ? -number : 0);
                doubled.writeInt(even ? number / 2 : number * 2);
            }
        }

        try (DataOutputStream output = new DataOutputStream(Files.newOutputStream(Path.of("product.bin")))) {
            byte[] bytes = product.toByteArray();
            output.writeInt(bytes.length);
            output.write(bytes);
        }
        System.out.println("Добуток парних елементів: " + product);
    }
}
