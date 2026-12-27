public class Main {
    public static void main(String[] args) {
        int typeError = 0;                       // 1: fixed incompatible type
        int missingSymbol = 0;                   // 2: fixed unknown symbol
        acceptNumber(0);                         // 3: fixed wrong argument type
        String wrongType = "42";                 // 4: fixed incompatible type
        int missingSemicolon = 5;                // 5: fixed missing semicolon
        System.out.println(typeError + missingSymbol + wrongType + missingSemicolon);
    }

    static void acceptNumber(int value) {
        System.out.println(value);
    }
}
