package s9;

public class w0 {
    public static byte[] a(String str) {
        if (str.length() % 2 != 1) {
            int length = str.length();
            byte[] bArr = new byte[(length / 2)];
            for (int i10 = 0; i10 < length; i10 += 2) {
                bArr[i10 / 2] = (byte) ((Character.digit(str.charAt(i10), 16) << 4) + Character.digit(str.charAt(i10 + 1), 16));
            }
            return bArr;
        }
        throw new IllegalArgumentException("Invalid hexadecimal String supplied.");
    }
}
