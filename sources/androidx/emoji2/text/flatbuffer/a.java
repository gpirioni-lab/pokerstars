package androidx.emoji2.text.flatbuffer;

import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import net.sf.scuba.smartcards.ISO7816;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    private static a f5404a;

    /* renamed from: androidx.emoji2.text.flatbuffer.a$a  reason: collision with other inner class name */
    static class C0073a {
        static void a(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) throws IllegalArgumentException {
            if (f(b11) || (((b10 << 28) + (b11 + ISO7816.INS_MANAGE_CHANNEL)) >> 30) != 0 || f(b12) || f(b13)) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            int k10 = ((b10 & 7) << Ascii.DC2) | (k(b11) << 12) | (k(b12) << 6) | k(b13);
            cArr[i10] = e(k10);
            cArr[i10 + 1] = j(k10);
        }

        static void b(byte b10, char[] cArr, int i10) {
            cArr[i10] = (char) b10;
        }

        static void c(byte b10, byte b11, byte b12, char[] cArr, int i10) throws IllegalArgumentException {
            if (f(b11) || ((b10 == -32 && b11 < -96) || ((b10 == -19 && b11 >= -96) || f(b12)))) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            cArr[i10] = (char) (((b10 & 15) << 12) | (k(b11) << 6) | k(b12));
        }

        static void d(byte b10, byte b11, char[] cArr, int i10) throws IllegalArgumentException {
            if (b10 < -62) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
            } else if (!f(b11)) {
                cArr[i10] = (char) (((b10 & Ascii.US) << 6) | k(b11));
            } else {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
            }
        }

        private static char e(int i10) {
            return (char) ((i10 >>> 10) + 55232);
        }

        private static boolean f(byte b10) {
            return b10 > -65;
        }

        static boolean g(byte b10) {
            return b10 >= 0;
        }

        static boolean h(byte b10) {
            return b10 < -16;
        }

        static boolean i(byte b10) {
            return b10 < -32;
        }

        private static char j(int i10) {
            return (char) ((i10 & 1023) + 56320);
        }

        private static int k(byte b10) {
            return b10 & 63;
        }
    }

    public static a b() {
        if (f5404a == null) {
            f5404a = new b();
        }
        return f5404a;
    }

    public abstract String a(ByteBuffer byteBuffer, int i10, int i11);
}
