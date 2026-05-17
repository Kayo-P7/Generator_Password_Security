package model.entities;

import java.security.SecureRandom;

public class SecurityPassword {
    private static final String Character = "abcdefghijklmnopqrstuvwxyz123456789!#+-%*@[]";

    public static String passwordGenerator(int length) {

        SecureRandom sr = new SecureRandom();
        StringBuilder password = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = sr.nextInt(Character.length());
            password.append(Character.charAt(index));
        }
        return password.toString();
    }

}
