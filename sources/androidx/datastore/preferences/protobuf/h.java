package androidx.datastore.preferences.protobuf;

import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

public abstract class h implements Iterable<Byte>, Serializable {

    /* renamed from: b  reason: collision with root package name */
    public static final h f5033b = new j(a0.f4993c);

    /* renamed from: c  reason: collision with root package name */
    private static final f f5034c;

    /* renamed from: d  reason: collision with root package name */
    private static final Comparator<h> f5035d = new b();

    /* renamed from: a  reason: collision with root package name */
    private int f5036a = 0;

    class a extends c {

        /* renamed from: a  reason: collision with root package name */
        private int f5037a = 0;

        /* renamed from: b  reason: collision with root package name */
        private final int f5038b;

        a() {
            this.f5038b = h.this.size();
        }

        public boolean hasNext() {
            return this.f5037a < this.f5038b;
        }

        public byte nextByte() {
            int i10 = this.f5037a;
            if (i10 < this.f5038b) {
                this.f5037a = i10 + 1;
                return h.this.j(i10);
            }
            throw new NoSuchElementException();
        }
    }

    static class b implements Comparator<h> {
        b() {
        }

        /* renamed from: a */
        public int compare(h hVar, h hVar2) {
            g l10 = hVar.iterator();
            g l11 = hVar2.iterator();
            while (l10.hasNext() && l11.hasNext()) {
                int compare = Integer.compare(h.u(l10.nextByte()), h.u(l11.nextByte()));
                if (compare != 0) {
                    return compare;
                }
            }
            return Integer.compare(hVar.size(), hVar2.size());
        }
    }

    static abstract class c implements g {
        c() {
        }

        /* renamed from: a */
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }

        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private static final class d implements f {
        private d() {
        }

        /* synthetic */ d(a aVar) {
            this();
        }

        public byte[] copyFrom(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }
    }

    private static final class e extends j {
        private static final long serialVersionUID = 1;

        /* renamed from: f  reason: collision with root package name */
        private final int f5040f;

        /* renamed from: g  reason: collision with root package name */
        private final int f5041g;

        e(byte[] bArr, int i10, int i11) {
            super(bArr);
            h.e(i10, i10 + i11, bArr.length);
            this.f5040f = i10;
            this.f5041g = i11;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        /* access modifiers changed from: protected */
        public int D() {
            return this.f5040f;
        }

        public byte c(int i10) {
            h.d(i10, size());
            return this.f5044e[this.f5040f + i10];
        }

        /* access modifiers changed from: protected */
        public void i(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f5044e, D() + i10, bArr, i11, i12);
        }

        /* access modifiers changed from: package-private */
        public byte j(int i10) {
            return this.f5044e[this.f5040f + i10];
        }

        public int size() {
            return this.f5041g;
        }

        /* access modifiers changed from: package-private */
        public Object writeReplace() {
            return h.y(t());
        }
    }

    private interface f {
        byte[] copyFrom(byte[] bArr, int i10, int i11);
    }

    public interface g extends Iterator<Byte> {
        byte nextByte();
    }

    /* renamed from: androidx.datastore.preferences.protobuf.h$h  reason: collision with other inner class name */
    static final class C0064h {

        /* renamed from: a  reason: collision with root package name */
        private final k f5042a;

        /* renamed from: b  reason: collision with root package name */
        private final byte[] f5043b;

        /* synthetic */ C0064h(int i10, a aVar) {
            this(i10);
        }

        public h a() {
            this.f5042a.c();
            return new j(this.f5043b);
        }

        public k b() {
            return this.f5042a;
        }

        private C0064h(int i10) {
            byte[] bArr = new byte[i10];
            this.f5043b = bArr;
            this.f5042a = k.g0(bArr);
        }
    }

    static abstract class i extends h {
        i() {
        }

        public /* bridge */ /* synthetic */ Iterator iterator() {
            return h.super.iterator();
        }
    }

    private static class j extends i {
        private static final long serialVersionUID = 1;

        /* renamed from: e  reason: collision with root package name */
        protected final byte[] f5044e;

        j(byte[] bArr) {
            bArr.getClass();
            this.f5044e = bArr;
        }

        /* access modifiers changed from: package-private */
        public final void B(g gVar) throws IOException {
            gVar.a(this.f5044e, D(), size());
        }

        /* access modifiers changed from: package-private */
        public final boolean C(h hVar, int i10, int i11) {
            if (i11 <= hVar.size()) {
                int i12 = i10 + i11;
                if (i12 > hVar.size()) {
                    throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + hVar.size());
                } else if (!(hVar instanceof j)) {
                    return hVar.s(i10, i12).equals(s(0, i11));
                } else {
                    j jVar = (j) hVar;
                    byte[] bArr = this.f5044e;
                    byte[] bArr2 = jVar.f5044e;
                    int D = D() + i11;
                    int D2 = D();
                    int D3 = jVar.D() + i10;
                    while (D2 < D) {
                        if (bArr[D2] != bArr2[D3]) {
                            return false;
                        }
                        D2++;
                        D3++;
                    }
                    return true;
                }
            } else {
                throw new IllegalArgumentException("Length too large: " + i11 + size());
            }
        }

        /* access modifiers changed from: protected */
        public int D() {
            return 0;
        }

        public byte c(int i10) {
            return this.f5044e[i10];
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof h) || size() != ((h) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof j)) {
                return obj.equals(this);
            }
            j jVar = (j) obj;
            int r10 = r();
            int r11 = jVar.r();
            if (r10 == 0 || r11 == 0 || r10 == r11) {
                return C(jVar, 0, size());
            }
            return false;
        }

        /* access modifiers changed from: protected */
        public void i(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f5044e, i10, bArr, i11, i12);
        }

        /* access modifiers changed from: package-private */
        public byte j(int i10) {
            return this.f5044e[i10];
        }

        public final boolean k() {
            int D = D();
            return s1.n(this.f5044e, D, size() + D);
        }

        public final i o() {
            return i.j(this.f5044e, D(), size(), true);
        }

        /* access modifiers changed from: protected */
        public final int q(int i10, int i11, int i12) {
            return a0.i(i10, this.f5044e, D() + i11, i12);
        }

        public final h s(int i10, int i11) {
            int e10 = h.e(i10, i11, size());
            if (e10 == 0) {
                return h.f5033b;
            }
            return new e(this.f5044e, D() + i10, e10);
        }

        public int size() {
            return this.f5044e.length;
        }

        /* access modifiers changed from: protected */
        public final String w(Charset charset) {
            return new String(this.f5044e, D(), size(), charset);
        }
    }

    private static final class k implements f {
        private k() {
        }

        /* synthetic */ k(a aVar) {
            this();
        }

        public byte[] copyFrom(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }
    }

    static {
        f fVar;
        if (d.c()) {
            fVar = new k((a) null);
        } else {
            fVar = new d((a) null);
        }
        f5034c = fVar;
    }

    h() {
    }

    static void d(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return;
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
    }

    static int e(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        } else if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        } else {
            throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
        }
    }

    public static h f(byte[] bArr) {
        return g(bArr, 0, bArr.length);
    }

    public static h g(byte[] bArr, int i10, int i11) {
        e(i10, i10 + i11, bArr.length);
        return new j(f5034c.copyFrom(bArr, i10, i11));
    }

    public static h h(String str) {
        return new j(str.getBytes(a0.f4991a));
    }

    static C0064h n(int i10) {
        return new C0064h(i10, (a) null);
    }

    /* access modifiers changed from: private */
    public static int u(byte b10) {
        return b10 & UnsignedBytes.MAX_VALUE;
    }

    static h y(byte[] bArr) {
        return new j(bArr);
    }

    static h z(byte[] bArr, int i10, int i11) {
        return new e(bArr, i10, i11);
    }

    /* access modifiers changed from: package-private */
    public abstract void B(g gVar) throws IOException;

    public abstract byte c(int i10);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i10 = this.f5036a;
        if (i10 == 0) {
            int size = size();
            i10 = q(size, 0, size);
            if (i10 == 0) {
                i10 = 1;
            }
            this.f5036a = i10;
        }
        return i10;
    }

    /* access modifiers changed from: protected */
    public abstract void i(byte[] bArr, int i10, int i11, int i12);

    /* access modifiers changed from: package-private */
    public abstract byte j(int i10);

    public abstract boolean k();

    /* renamed from: l */
    public g iterator() {
        return new a();
    }

    public abstract i o();

    /* access modifiers changed from: protected */
    public abstract int q(int i10, int i11, int i12);

    /* access modifiers changed from: protected */
    public final int r() {
        return this.f5036a;
    }

    public abstract h s(int i10, int i11);

    public abstract int size();

    public final byte[] t() {
        int size = size();
        if (size == 0) {
            return a0.f4993c;
        }
        byte[] bArr = new byte[size];
        i(bArr, 0, 0, size);
        return bArr;
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", new Object[]{Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size())});
    }

    public final String v(Charset charset) {
        return size() == 0 ? "" : w(charset);
    }

    /* access modifiers changed from: protected */
    public abstract String w(Charset charset);

    public final String x() {
        return v(a0.f4991a);
    }
}
