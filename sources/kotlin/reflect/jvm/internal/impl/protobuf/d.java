package kotlin.reflect.jvm.internal.impl.protobuf;

import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public abstract class d implements Iterable<Byte> {

    /* renamed from: a  reason: collision with root package name */
    public static final d f42670a = new p(new byte[0]);

    public interface a extends Iterator<Byte> {
        byte nextByte();
    }

    static {
        Class<d> cls = d.class;
    }

    d() {
    }

    private static d b(Iterator<d> it, int i10) {
        if (i10 == 1) {
            return it.next();
        }
        int i11 = i10 >>> 1;
        return b(it, i11).c(b(it, i10 - i11));
    }

    public static d d(Iterable<d> iterable) {
        Collection collection;
        if (!(iterable instanceof Collection)) {
            collection = new ArrayList();
            for (d add : iterable) {
                collection.add(add);
            }
        } else {
            collection = (Collection) iterable;
        }
        if (collection.isEmpty()) {
            return f42670a;
        }
        return b(collection.iterator(), collection.size());
    }

    public static d e(byte[] bArr) {
        return f(bArr, 0, bArr.length);
    }

    public static d f(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new p(bArr2);
    }

    public static d g(String str) {
        try {
            return new p(str.getBytes(WebComponentsConstants.UTF_8));
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    public static b q() {
        return new b(128);
    }

    public d c(d dVar) {
        int size = size();
        int size2 = dVar.size();
        if (((long) size) + ((long) size2) < 2147483647L) {
            return u.D(this, dVar);
        }
        StringBuilder sb2 = new StringBuilder(53);
        sb2.append("ByteString would be too long: ");
        sb2.append(size);
        sb2.append("+");
        sb2.append(size2);
        throw new IllegalArgumentException(sb2.toString());
    }

    public void h(byte[] bArr, int i10, int i11, int i12) {
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i10);
            throw new IndexOutOfBoundsException(sb2.toString());
        } else if (i11 < 0) {
            StringBuilder sb3 = new StringBuilder(30);
            sb3.append("Target offset < 0: ");
            sb3.append(i11);
            throw new IndexOutOfBoundsException(sb3.toString());
        } else if (i12 >= 0) {
            int i13 = i10 + i12;
            if (i13 <= size()) {
                int i14 = i11 + i12;
                if (i14 > bArr.length) {
                    StringBuilder sb4 = new StringBuilder(34);
                    sb4.append("Target end offset < 0: ");
                    sb4.append(i14);
                    throw new IndexOutOfBoundsException(sb4.toString());
                } else if (i12 > 0) {
                    i(bArr, i10, i11, i12);
                }
            } else {
                StringBuilder sb5 = new StringBuilder(34);
                sb5.append("Source end offset < 0: ");
                sb5.append(i13);
                throw new IndexOutOfBoundsException(sb5.toString());
            }
        } else {
            StringBuilder sb6 = new StringBuilder(23);
            sb6.append("Length < 0: ");
            sb6.append(i12);
            throw new IndexOutOfBoundsException(sb6.toString());
        }
    }

    /* access modifiers changed from: protected */
    public abstract void i(byte[] bArr, int i10, int i11, int i12);

    public boolean isEmpty() {
        return size() == 0;
    }

    /* access modifiers changed from: protected */
    public abstract int j();

    /* access modifiers changed from: protected */
    public abstract boolean k();

    public abstract boolean l();

    /* renamed from: n */
    public abstract a iterator();

    public abstract e o();

    /* access modifiers changed from: protected */
    public abstract int r(int i10, int i11, int i12);

    /* access modifiers changed from: protected */
    public abstract int s(int i10, int i11, int i12);

    public abstract int size();

    /* access modifiers changed from: protected */
    public abstract int t();

    public String toString() {
        return String.format("<ByteString@%s size=%d>", new Object[]{Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size())});
    }

    public byte[] u() {
        int size = size();
        if (size == 0) {
            return j.f42726a;
        }
        byte[] bArr = new byte[size];
        i(bArr, 0, 0, size);
        return bArr;
    }

    public abstract String v(String str) throws UnsupportedEncodingException;

    public String w() {
        try {
            return v(WebComponentsConstants.UTF_8);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    /* access modifiers changed from: package-private */
    public void x(OutputStream outputStream, int i10, int i11) throws IOException {
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i10);
            throw new IndexOutOfBoundsException(sb2.toString());
        } else if (i11 >= 0) {
            int i12 = i10 + i11;
            if (i12 > size()) {
                StringBuilder sb3 = new StringBuilder(39);
                sb3.append("Source end offset exceeded: ");
                sb3.append(i12);
                throw new IndexOutOfBoundsException(sb3.toString());
            } else if (i11 > 0) {
                y(outputStream, i10, i11);
            }
        } else {
            StringBuilder sb4 = new StringBuilder(23);
            sb4.append("Length < 0: ");
            sb4.append(i11);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
    }

    /* access modifiers changed from: package-private */
    public abstract void y(OutputStream outputStream, int i10, int i11) throws IOException;

    public static final class b extends OutputStream {

        /* renamed from: f  reason: collision with root package name */
        private static final byte[] f42671f = new byte[0];

        /* renamed from: a  reason: collision with root package name */
        private final int f42672a;

        /* renamed from: b  reason: collision with root package name */
        private final ArrayList<d> f42673b;

        /* renamed from: c  reason: collision with root package name */
        private int f42674c;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f42675d;

        /* renamed from: e  reason: collision with root package name */
        private int f42676e;

        b(int i10) {
            if (i10 >= 0) {
                this.f42672a = i10;
                this.f42673b = new ArrayList<>();
                this.f42675d = new byte[i10];
                return;
            }
            throw new IllegalArgumentException("Buffer size < 0");
        }

        private byte[] a(byte[] bArr, int i10) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i10));
            return bArr2;
        }

        private void b(int i10) {
            this.f42673b.add(new p(this.f42675d));
            int length = this.f42674c + this.f42675d.length;
            this.f42674c = length;
            this.f42675d = new byte[Math.max(this.f42672a, Math.max(i10, length >>> 1))];
            this.f42676e = 0;
        }

        private void d() {
            int i10 = this.f42676e;
            byte[] bArr = this.f42675d;
            if (i10 >= bArr.length) {
                this.f42673b.add(new p(this.f42675d));
                this.f42675d = f42671f;
            } else if (i10 > 0) {
                this.f42673b.add(new p(a(bArr, i10)));
            }
            this.f42674c += this.f42676e;
            this.f42676e = 0;
        }

        public synchronized int g() {
            return this.f42674c + this.f42676e;
        }

        public synchronized d m() {
            d();
            return d.d(this.f42673b);
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", new Object[]{Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(g())});
        }

        public synchronized void write(int i10) {
            if (this.f42676e == this.f42675d.length) {
                b(1);
            }
            byte[] bArr = this.f42675d;
            int i11 = this.f42676e;
            this.f42676e = i11 + 1;
            bArr[i11] = (byte) i10;
        }

        public synchronized void write(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = this.f42675d;
            int length = bArr2.length;
            int i12 = this.f42676e;
            if (i11 <= length - i12) {
                System.arraycopy(bArr, i10, bArr2, i12, i11);
                this.f42676e += i11;
            } else {
                int length2 = bArr2.length - i12;
                System.arraycopy(bArr, i10, bArr2, i12, length2);
                int i13 = i11 - length2;
                b(i13);
                System.arraycopy(bArr, i10 + length2, this.f42675d, 0, i13);
                this.f42676e = i13;
            }
        }
    }
}
