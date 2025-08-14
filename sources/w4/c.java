package w4;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.e;
import okio.f;
import okio.g;
import okio.h;
import okio.s;

public abstract class c implements Closeable {

    /* renamed from: g  reason: collision with root package name */
    private static final String[] f15951g = new String[128];

    /* renamed from: a  reason: collision with root package name */
    int f15952a;

    /* renamed from: b  reason: collision with root package name */
    int[] f15953b = new int[32];

    /* renamed from: c  reason: collision with root package name */
    String[] f15954c = new String[32];

    /* renamed from: d  reason: collision with root package name */
    int[] f15955d = new int[32];

    /* renamed from: e  reason: collision with root package name */
    boolean f15956e;

    /* renamed from: f  reason: collision with root package name */
    boolean f15957f;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final String[] f15958a;

        /* renamed from: b  reason: collision with root package name */
        final s f15959b;

        private a(String[] strArr, s sVar) {
            this.f15958a = strArr;
            this.f15959b = sVar;
        }

        public static a a(String... strArr) {
            try {
                h[] hVarArr = new h[strArr.length];
                e eVar = new e();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    c.L(eVar, strArr[i10]);
                    eVar.readByte();
                    hVarArr[i10] = eVar.F0();
                }
                return new a((String[]) strArr.clone(), s.i(hVarArr));
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public enum b {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f15951g[i10] = String.format("\\u%04x", new Object[]{Integer.valueOf(i10)});
        }
        String[] strArr = f15951g;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    c() {
    }

    /* access modifiers changed from: private */
    public static void L(f fVar, String str) throws IOException {
        String str2;
        String[] strArr = f15951g;
        fVar.writeByte(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char charAt = str.charAt(i11);
            if (charAt < 128) {
                str2 = strArr[charAt];
                if (str2 == null) {
                }
            } else if (charAt == 8232) {
                str2 = "\\u2028";
            } else if (charAt == 8233) {
                str2 = "\\u2029";
            }
            if (i10 < i11) {
                fVar.S(str, i10, i11);
            }
            fVar.O(str2);
            i10 = i11 + 1;
        }
        if (i10 < length) {
            fVar.S(str, i10, length);
        }
        fVar.writeByte(34);
    }

    public static c p(g gVar) {
        return new e(gVar);
    }

    /* access modifiers changed from: package-private */
    public final void A(int i10) {
        int i11 = this.f15952a;
        int[] iArr = this.f15953b;
        if (i11 == iArr.length) {
            if (i11 != 256) {
                this.f15953b = Arrays.copyOf(iArr, iArr.length * 2);
                String[] strArr = this.f15954c;
                this.f15954c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                int[] iArr2 = this.f15955d;
                this.f15955d = Arrays.copyOf(iArr2, iArr2.length * 2);
            } else {
                throw new a("Nesting too deep at " + getPath());
            }
        }
        int[] iArr3 = this.f15953b;
        int i12 = this.f15952a;
        this.f15952a = i12 + 1;
        iArr3[i12] = i10;
    }

    public abstract int D(a aVar) throws IOException;

    public abstract void E() throws IOException;

    /* access modifiers changed from: package-private */
    public final b V(String str) throws b {
        throw new b(str + " at path " + getPath());
    }

    public abstract void b() throws IOException;

    public abstract void d() throws IOException;

    public abstract void g() throws IOException;

    public final String getPath() {
        return d.a(this.f15952a, this.f15953b, this.f15954c, this.f15955d);
    }

    public abstract boolean hasNext() throws IOException;

    public abstract void m() throws IOException;

    public abstract boolean nextBoolean() throws IOException;

    public abstract double nextDouble() throws IOException;

    public abstract int nextInt() throws IOException;

    public abstract String nextName() throws IOException;

    public abstract String nextString() throws IOException;

    public abstract void skipValue() throws IOException;

    public abstract b u() throws IOException;
}
