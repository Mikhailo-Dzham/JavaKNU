import java.io.*;
import java.util.Arrays;

class Dzham6_8 {
    public static void main(String[] args) throws Exception {
        Institute institute = new Institute("Інститут науки",
                new Faculty[]{new Faculty("Фізика"), new Faculty("Хімія")});
        String file = "output-6_8.bin";
        try (var output = new ObjectOutputStream(new FileOutputStream(file))) {
            output.writeObject(institute);
        }
        Institute restored;
        try (var input = new ObjectInputStream(new FileInputStream(file))) {
            restored = (Institute) input.readObject();
        }
        System.out.println(restored.name());
        Arrays.stream(restored.faculties()).map(Faculty::name).forEach(System.out::println);
    }

    record Faculty(String name) implements Serializable {}

    record Institute(String name, Faculty[] faculties) implements Serializable {}
}
