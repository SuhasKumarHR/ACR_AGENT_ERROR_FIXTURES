public class Main {
    public static void main(String[] args) {
        String typeError = "not an integer";       // 1: incompatible type fixed
        int missingSymbol = 0;                   // 2: unknown symbol fixed
        acceptNumber(42);                        // 3: wrong argument type fixed
        String wrongType = "42";                 // 4: incompatible type fixed
        int missingSemicolon = 5;                // 5: missing semicolon fixed
        System.out.println(typeError + missingSymbol + wrongType + missingSemicolon);
    }

    static void acceptNumber(int value) {
        System.out.println(value);
    }
}