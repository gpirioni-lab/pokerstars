package org.ejbca.cvc.util;

import com.google.common.primitives.UnsignedBytes;

public final class StringConverter {
    private static final char[] HEXCHAR = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final String HEXINDEX = "0123456789abcdef          ABCDEF";

    private StringConverter() {
    }

    public static String byteToHex(byte[] bArr) {
        return byteToHex(bArr, (String) null);
    }

    public static byte[] hexToByte(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = i11 + 1;
            bArr[i10] = (byte) (((HEXINDEX.indexOf(str.charAt(i11)) & 15) << 4) + (HEXINDEX.indexOf(str.charAt(i12)) & 15));
            i10++;
            i11 = i12 + 1;
        }
        return bArr;
    }

    public static String byteToHex(byte[] bArr, String str) {
        int length = bArr.length;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < length; i10++) {
            stringBuffer.append(byteToHex(bArr[i10]));
            if (str != null && i10 + 1 < length) {
                stringBuffer.append(str);
            }
        }
        return stringBuffer.toString();
    }

    public static String byteToHex(byte b10) {
        byte b11 = b10 & UnsignedBytes.MAX_VALUE;
        char[] cArr = HEXCHAR;
        char c10 = cArr[(b11 >> 4) & 15];
        char c11 = cArr[b11 & 15];
        return Character.toString(c10) + c11;
    }
}
