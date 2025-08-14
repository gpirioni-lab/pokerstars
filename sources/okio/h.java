package okio;

import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import org.jetbrains.annotations.NotNull;
import p003do.b;

public class h implements Serializable, Comparable<h> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f44232d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final h f44233e = new h(new byte[0]);
    private static final long serialVersionUID = 1;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f44234a;

    /* renamed from: b  reason: collision with root package name */
    private transient int f44235b;

    /* renamed from: c  reason: collision with root package name */
    private transient String f44236c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ h f(a aVar, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = b.c();
            }
            return aVar.e(bArr, i10, i11);
        }

        public final h a(@NotNull String str) {
            byte[] a10 = a.a(str);
            if (a10 != null) {
                return new h(a10);
            }
            return null;
        }

        @NotNull
        public final h b(@NotNull String str) {
            boolean z10;
            if (str.length() % 2 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                int length = str.length() / 2;
                byte[] bArr = new byte[length];
                for (int i10 = 0; i10 < length; i10++) {
                    int i11 = i10 * 2;
                    bArr[i10] = (byte) ((b.e(str.charAt(i11)) << 4) + b.e(str.charAt(i11 + 1)));
                }
                return new h(bArr);
            }
            throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
        }

        @NotNull
        public final h c(@NotNull String str, @NotNull Charset charset) {
            return new h(str.getBytes(charset));
        }

        @NotNull
        public final h d(@NotNull String str) {
            h hVar = new h(f0.a(str));
            hVar.x(str);
            return hVar;
        }

        @NotNull
        public final h e(@NotNull byte[] bArr, int i10, int i11) {
            int f10 = b.f(bArr, i11);
            b.b((long) bArr.length, (long) i10, (long) f10);
            return new h(l.i(bArr, i10, f10 + i10));
        }

        @NotNull
        public final h g(@NotNull InputStream inputStream, int i10) throws IOException {
            boolean z10;
            int i11 = 0;
            if (i10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                byte[] bArr = new byte[i10];
                while (i11 < i10) {
                    int read = inputStream.read(bArr, i11, i10 - i11);
                    if (read != -1) {
                        i11 += read;
                    } else {
                        throw new EOFException();
                    }
                }
                return new h(bArr);
            }
            throw new IllegalArgumentException(("byteCount < 0: " + i10).toString());
        }
    }

    public h(@NotNull byte[] bArr) {
        this.f44234a = bArr;
    }

    @NotNull
    public static final h g(@NotNull String str) {
        return f44232d.d(str);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws IOException {
        h g10 = f44232d.g(objectInputStream, objectInputStream.readInt());
        Field declaredField = h.class.getDeclaredField(CmcdHeadersFactory.OBJECT_TYPE_AUDIO_ONLY);
        declaredField.setAccessible(true);
        declaredField.set(this, g10.f44234a);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f44234a.length);
        objectOutputStream.write(this.f44234a);
    }

    public final boolean A(@NotNull h hVar) {
        return u(0, hVar, 0, hVar.size());
    }

    @NotNull
    public h B() {
        int i10 = 0;
        while (i10 < m().length) {
            byte b10 = m()[i10];
            if (b10 < 65 || b10 > 90) {
                i10++;
            } else {
                byte[] m10 = m();
                byte[] copyOf = Arrays.copyOf(m10, m10.length);
                copyOf[i10] = (byte) (b10 + 32);
                for (int i11 = i10 + 1; i11 < copyOf.length; i11++) {
                    byte b11 = copyOf[i11];
                    if (b11 >= 65 && b11 <= 90) {
                        copyOf[i11] = (byte) (b11 + 32);
                    }
                }
                return new h(copyOf);
            }
        }
        return this;
    }

    @NotNull
    public String C() {
        String p10 = p();
        if (p10 != null) {
            return p10;
        }
        String b10 = f0.b(r());
        x(b10);
        return b10;
    }

    public void D(@NotNull e eVar, int i10, int i11) {
        b.d(this, eVar, i10, i11);
    }

    @NotNull
    public String a() {
        return a.c(m(), (byte[]) null, 1, (Object) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002d A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002b A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int compareTo(@org.jetbrains.annotations.NotNull okio.h r10) {
        /*
            r9 = this;
            int r0 = r9.size()
            int r1 = r10.size()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = 0
        L_0x000e:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L_0x0026
            byte r7 = r9.l(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.l(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L_0x0023
            int r4 = r4 + 1
            goto L_0x000e
        L_0x0023:
            if (r7 >= r8) goto L_0x002d
            goto L_0x002b
        L_0x0026:
            if (r0 != r1) goto L_0x0029
            goto L_0x002e
        L_0x0029:
            if (r0 >= r1) goto L_0x002d
        L_0x002b:
            r3 = -1
            goto L_0x002e
        L_0x002d:
            r3 = 1
        L_0x002e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.h.compareTo(okio.h):int");
    }

    @NotNull
    public h d(@NotNull String str) {
        MessageDigest instance = MessageDigest.getInstance(str);
        instance.update(this.f44234a, 0, size());
        return new h(instance.digest());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            return hVar.size() == m().length && hVar.v(0, m(), 0, m().length);
        }
    }

    public int hashCode() {
        int n10 = n();
        if (n10 != 0) {
            return n10;
        }
        int hashCode = Arrays.hashCode(m());
        w(hashCode);
        return hashCode;
    }

    public final byte l(int i10) {
        return s(i10);
    }

    @NotNull
    public final byte[] m() {
        return this.f44234a;
    }

    public final int n() {
        return this.f44235b;
    }

    public int o() {
        return m().length;
    }

    public final String p() {
        return this.f44236c;
    }

    @NotNull
    public String q() {
        char[] cArr = new char[(m().length * 2)];
        int i10 = 0;
        for (byte b10 : m()) {
            int i11 = i10 + 1;
            cArr[i10] = b.f()[(b10 >> 4) & 15];
            i10 = i11 + 1;
            cArr[i11] = b.f()[b10 & 15];
        }
        return r.u(cArr);
    }

    @NotNull
    public byte[] r() {
        return m();
    }

    public byte s(int i10) {
        return m()[i10];
    }

    public final int size() {
        return o();
    }

    @NotNull
    public final h t() {
        return d("MD5");
    }

    @NotNull
    public String toString() {
        boolean z10;
        boolean z11;
        h hVar;
        String str;
        boolean z12 = true;
        if (m().length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            str = "[size=0]";
        } else {
            int a10 = b.c(m(), 64);
            if (a10 != -1) {
                String C = C();
                String L = r.L(r.L(r.L(C.substring(0, a10), "\\", "\\\\", false, 4, (Object) null), "\n", "\\n", false, 4, (Object) null), "\r", "\\r", false, 4, (Object) null);
                if (a10 < C.length()) {
                    return "[size=" + m().length + " text=" + L + "…]";
                }
                return "[text=" + L + ']';
            } else if (m().length <= 64) {
                str = "[hex=" + q() + ']';
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("[size=");
                sb2.append(m().length);
                sb2.append(" hex=");
                int e10 = b.e(this, 64);
                if (e10 <= m().length) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    if (e10 + 0 < 0) {
                        z12 = false;
                    }
                    if (z12) {
                        if (e10 == m().length) {
                            hVar = this;
                        } else {
                            hVar = new h(l.i(m(), 0, e10));
                        }
                        sb2.append(hVar.q());
                        sb2.append("…]");
                        return sb2.toString();
                    }
                    throw new IllegalArgumentException("endIndex < beginIndex".toString());
                }
                throw new IllegalArgumentException(("endIndex > length(" + m().length + ')').toString());
            }
        }
        return str;
    }

    public boolean u(int i10, @NotNull h hVar, int i11, int i12) {
        return hVar.v(i11, m(), i10, i12);
    }

    public boolean v(int i10, @NotNull byte[] bArr, int i11, int i12) {
        if (i10 < 0 || i10 > m().length - i12 || i11 < 0 || i11 > bArr.length - i12 || !b.a(m(), i10, bArr, i11, i12)) {
            return false;
        }
        return true;
    }

    public final void w(int i10) {
        this.f44235b = i10;
    }

    public final void x(String str) {
        this.f44236c = str;
    }

    @NotNull
    public final h y() {
        return d(McElieceCCA2KeyGenParameterSpec.SHA1);
    }

    @NotNull
    public final h z() {
        return d("SHA-256");
    }
}
