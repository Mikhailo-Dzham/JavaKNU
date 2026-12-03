class Dzham2_1 {
    public static void main(String[] args) throws Exception {
        int a = 7, b = Integer.MIN_VALUE | 5;
        print("a", a);
        print("b", b);
        print("a & b", a & b);
        print("a | b", a | b);
        print("a ^ b", a ^ b);
        for (int n : new int[]{a, b}) {
            print("~", ~n);
            print("<<", n << 1);
            print(">>", n >> 1);
            print(">>>", n >>> 1);
        }
    }
    static void print(String label, int number) {
        System.out.println(label + ": " + Integer.toBinaryString(number));
    }
}
