import java.io.*;
import java.nio.file.*;

class Dzham6_7 {
    public static void main(String[] args) throws Exception {
        double sum = 0;
        try (var input = new RandomAccessFile("input01.bin", "r")) {
            while (input.getFilePointer() < input.length()) {
                sum += input.readDouble();
            }
        }
        System.out.println("Сума: " + sum);
    }

}
