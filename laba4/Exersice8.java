package laba4;
import java.util.Scanner;

public class Exersice8 {

    public static class Encrypt {
        public static String getEncryptString(String encryptString, int shift) {
            char[] arrayChar = encryptString.toCharArray();
            char[] arrayCharNew = new char[arrayChar.length];

            int s = shift % 65536;
            for (int i = 0; i < arrayChar.length; i++) {
                int code = arrayChar[i];
                int newCode = (code + s) & 0xFFFF; 
                arrayCharNew[i] = (char) newCode;
            }
            return new String(arrayCharNew);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, "UTF-8");

        System.out.println("Введите текст для шифрования");
        String text = sc.nextLine();

        System.out.println("Введите ключ");
        int key;
        try {
            String keyLine = sc.nextLine().trim();
            key = Integer.parseInt(keyLine);
        } catch (NumberFormatException e) {
            System.out.println("Ключ должен быть целым числом.");
            sc.close();
            return;
        }

        String encrypted = Encrypt.getEncryptString(text, key);
        System.out.println("Текст после преобразования: " + encrypted);

        System.out.println("Выполнить обратное преобразование? (y/n)");
        String answer = sc.nextLine().trim().toLowerCase();

        if ("y".equals(answer)) {
            String decrypted = Encrypt.getEncryptString(encrypted, -key);
            System.out.println("Текст после обратного преобразования: " + decrypted);
        } else if ("n".equals(answer)) {
            System.out.println("До свидания!");
        } else {
            System.out.println("Введите корректный ответ");
        }

        sc.close();
    }
}
