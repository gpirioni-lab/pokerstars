package net.sf.scuba.util;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

public final class Hex {
    private static final String HEXCHARS = "0123456789abcdefABCDEF";
    private static final boolean LEFT = true;
    private static final String PRINTABLE = " .,:;'`\"<>()[]{}?/\\!@#$%^&*_-=+|~0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final boolean RIGHT = false;

    private Hex() {
    }

    public static String byteToHexString(byte b10) {
        String str;
        byte b11 = b10 & UnsignedBytes.MAX_VALUE;
        StringBuilder sb2 = new StringBuilder();
        if (b11 < 16) {
            str = SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(Integer.toHexString(b11));
        return sb2.toString().toUpperCase();
    }

    public static String bytesToASCIIString(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            char c10 = (char) b10;
            if (PRINTABLE.indexOf(c10) < 0) {
                c10 = '.';
            }
            sb2.append(Character.toString(c10));
        }
        return sb2.toString();
    }

    static String[] bytesToASCIIStrings(byte[] bArr, int i10) {
        byte[][] split = split(bArr, i10);
        String[] strArr = new String[split.length];
        for (int i11 = 0; i11 < split.length; i11++) {
            strArr[i11] = bytesToASCIIString(split[i11]);
        }
        return strArr;
    }

    public static String bytesToHexString(byte[] bArr) {
        return bytesToHexString(bArr, 1000);
    }

    public static String bytesToPrettyString(byte[] bArr) {
        return bytesToPrettyString(bArr, 16, true, 4, (String) null, true);
    }

    public static String bytesToSpacedHexString(byte[] bArr) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < bArr.length; i10++) {
            sb2.append(byteToHexString(bArr[i10]));
            if (i10 < bArr.length - 1) {
                str = StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
            } else {
                str = "";
            }
            sb2.append(str);
        }
        return sb2.toString().toUpperCase();
    }

    private static String[] bytesToSpacedHexStrings(byte[] bArr, int i10, int i11) {
        byte[][] split = split(bArr, i10);
        String[] strArr = new String[split.length];
        for (int i12 = 0; i12 < split.length; i12++) {
            strArr[i12] = pad(bytesToSpacedHexString(split[i12]), i11, ' ', false);
        }
        return strArr;
    }

    static int hexDigitToInt(char c10) throws NumberFormatException {
        switch (c10) {
            case '0':
                return 0;
            case '1':
                return 1;
            case '2':
                return 2;
            case '3':
                return 3;
            case '4':
                return 4;
            case '5':
                return 5;
            case '6':
                return 6;
            case '7':
                return 7;
            case '8':
                return 8;
            case '9':
                return 9;
            default:
                switch (c10) {
                    case 'A':
                        return 10;
                    case 'B':
                        return 11;
                    case 'C':
                        return 12;
                    case 'D':
                        return 13;
                    case 'E':
                        return 14;
                    case 'F':
                        return 15;
                    default:
                        switch (c10) {
                            case 'a':
                                return 10;
                            case 'b':
                                return 11;
                            case 'c':
                                return 12;
                            case 'd':
                                return 13;
                            case 'e':
                                return 14;
                            case 'f':
                                return 15;
                            default:
                                throw new NumberFormatException();
                        }
                }
        }
    }

    public static byte hexStringToByte(String str) throws NumberFormatException {
        byte[] hexStringToBytes = hexStringToBytes(str);
        if (hexStringToBytes != null && hexStringToBytes.length == 1) {
            return hexStringToBytes[0];
        }
        throw new NumberFormatException();
    }

    public static byte[] hexStringToBytes(String str) throws NumberFormatException {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (!Character.isWhitespace(charAt)) {
                if (HEXCHARS.indexOf(charAt) >= 0) {
                    sb2.append(charAt);
                } else {
                    throw new NumberFormatException();
                }
            }
        }
        if (sb2.length() % 2 != 0) {
            sb2.insert(0, SessionDescription.SUPPORTED_SDP_VERSION);
        }
        byte[] bArr = new byte[(sb2.length() / 2)];
        for (int i11 = 0; i11 < sb2.length(); i11 += 2) {
            bArr[i11 / 2] = (byte) (((hexDigitToInt(sb2.charAt(i11)) & 255) << 4) | (hexDigitToInt(sb2.charAt(i11 + 1)) & 255));
        }
        return bArr;
    }

    public static int hexStringToInt(String str) throws NumberFormatException {
        byte[] hexStringToBytes = hexStringToBytes(str);
        if (hexStringToBytes == null || hexStringToBytes.length != 4) {
            throw new NumberFormatException();
        }
        return (hexStringToBytes[3] & UnsignedBytes.MAX_VALUE) | ((hexStringToBytes[0] & UnsignedBytes.MAX_VALUE) << Ascii.CAN) | ((hexStringToBytes[1] & UnsignedBytes.MAX_VALUE) << 16) | ((hexStringToBytes[2] & UnsignedBytes.MAX_VALUE) << 8);
    }

    public static short hexStringToShort(String str) throws NumberFormatException {
        byte[] hexStringToBytes = hexStringToBytes(str);
        if (hexStringToBytes == null || hexStringToBytes.length != 2) {
            throw new NumberFormatException();
        }
        return (short) ((hexStringToBytes[1] & UnsignedBytes.MAX_VALUE) | ((hexStringToBytes[0] & UnsignedBytes.MAX_VALUE) << 8));
    }

    public static String intToHexString(int i10) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        StringBuilder sb2 = new StringBuilder();
        String str7 = SessionDescription.SUPPORTED_SDP_VERSION;
        if (i10 < 268435456) {
            str = str7;
        } else {
            str = "";
        }
        sb2.append(str);
        if (i10 < 16777216) {
            str2 = str7;
        } else {
            str2 = "";
        }
        sb2.append(str2);
        if (i10 < 1048576) {
            str3 = str7;
        } else {
            str3 = "";
        }
        sb2.append(str3);
        if (i10 < 65536) {
            str4 = str7;
        } else {
            str4 = "";
        }
        sb2.append(str4);
        if (i10 < 4096) {
            str5 = str7;
        } else {
            str5 = "";
        }
        sb2.append(str5);
        if (i10 < 256) {
            str6 = str7;
        } else {
            str6 = "";
        }
        sb2.append(str6);
        if (i10 >= 16) {
            str7 = "";
        }
        sb2.append(str7);
        sb2.append(Integer.toHexString(i10));
        return sb2.toString().toUpperCase();
    }

    private static String pad(String str, int i10, char c10, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        if (length >= i10) {
            return str;
        }
        int i11 = i10 - length;
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append(c10);
        }
        if (z10) {
            sb2.append(str);
            return sb2.toString();
        }
        return str + sb2.toString();
    }

    public static String shortToHexString(short s10) {
        String str;
        String str2;
        short s11 = 65535 & s10;
        StringBuilder sb2 = new StringBuilder();
        String str3 = SessionDescription.SUPPORTED_SDP_VERSION;
        if (s11 < 4096) {
            str = str3;
        } else {
            str = "";
        }
        sb2.append(str);
        if (s11 < 256) {
            str2 = str3;
        } else {
            str2 = "";
        }
        sb2.append(str2);
        if (s11 >= 16) {
            str3 = "";
        }
        sb2.append(str3);
        sb2.append(Integer.toHexString(s10));
        String sb3 = sb2.toString();
        if (sb3.length() > 4) {
            sb3 = sb3.substring(sb3.length() - 4, sb3.length());
        }
        return sb3.toUpperCase();
    }

    public static byte[][] split(byte[] bArr, int i10) {
        int i11;
        int length = bArr.length / i10;
        int length2 = bArr.length % i10;
        if (length2 > 0) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        byte[][] bArr2 = new byte[(i11 + length)][];
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            byte[] bArr3 = new byte[i10];
            bArr2[i13] = bArr3;
            System.arraycopy(bArr, i12, bArr3, 0, i10);
            i12 += i10;
        }
        if (length2 > 0) {
            byte[] bArr4 = new byte[length2];
            bArr2[length] = bArr4;
            System.arraycopy(bArr, i12, bArr4, 0, length2);
        }
        return bArr2;
    }

    public static String toHexString(byte[] bArr) {
        return bytesToHexString(bArr, 0, bArr.length, 1000);
    }

    public static String bytesToHexString(byte[] bArr, int i10) {
        return bArr == null ? "NULL" : bytesToHexString(bArr, 0, bArr.length, i10);
    }

    public static String bytesToPrettyString(byte[] bArr, int i10, boolean z10, int i11, String str, boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        String[] bytesToSpacedHexStrings = bytesToSpacedHexStrings(bArr, i10, i10 * 3);
        String[] bytesToASCIIStrings = bytesToASCIIStrings(bArr, i10);
        int i12 = 0;
        while (i12 < bytesToSpacedHexStrings.length) {
            if (z10) {
                String upperCase = Integer.toHexString(i12 * i10).toUpperCase();
                sb2.append(pad(upperCase, i11, '0', true) + ": ");
            } else {
                String str2 = i12 == 0 ? str : "";
                sb2.append(pad(str2, i11, ' ', true) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            }
            sb2.append(bytesToSpacedHexStrings[i12]);
            if (z11) {
                sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + bytesToASCIIStrings[i12]);
            }
            sb2.append("\n");
            i12++;
        }
        return sb2.toString();
    }

    public static String toHexString(byte[] bArr, int i10) {
        return bytesToHexString(bArr, 0, bArr.length, i10);
    }

    public static String bytesToHexString(byte[] bArr, int i10, int i11, int i12) {
        if (bArr == null) {
            return "NULL";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 != 0 && i13 % i12 == 0) {
                sb2.append("\n");
            }
            sb2.append(byteToHexString(bArr[i10 + i13]));
        }
        return sb2.toString();
    }

    public static String bytesToHexString(byte[] bArr, int i10, int i11) {
        return bytesToHexString(bArr, i10, i11, 1000);
    }
}
