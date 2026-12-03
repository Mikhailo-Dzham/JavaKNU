class Dzham3_15 {
    public static void main(String[] args) {
        if (args.length != 1 || !args[0].matches("[0-9]{11}")) {
            System.out.println("Передайте 11 цифр UPC одним аргументом.");
            return;
        }

        String code = args[0];
        int sum = 3 * (code.charAt(10) - '0');
        for (int i = 0; i < 10; i += 2) {
            int first = code.charAt(i) - '0';
            int second = code.charAt(i + 1) - '0';
            sum += 3 * first + second;
        }

        int digit = (10 - sum % 10) % 10;
        System.out.println(code + digit);
    }
}
