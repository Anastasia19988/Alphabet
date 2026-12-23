public class Main {
    
    public static final int MAX_CHAR = 65536;

    public static void main(String[] args) {

        for (int i = 0; i <= MAX_CHAR; i++) {
            if ((char)i == 'Ё' || (char)i == 'ё') {
                System.out.println((char)i);
            }
            else if ((char)i >= 'А' && (char)i <= 'я') {
                System.out.println((char)i);
            }
        }

    }
}