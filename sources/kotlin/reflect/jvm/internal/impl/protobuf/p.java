package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.NoSuchElementException;
import kotlin.reflect.jvm.internal.impl.protobuf.d;

class p extends d {

    /* renamed from: b  reason: collision with root package name */
    protected final byte[] f42738b;

    /* renamed from: c  reason: collision with root package name */
    private int f42739c = 0;

    private class b implements d.a {

        /* renamed from: a  reason: collision with root package name */
        private int f42740a;

        /* renamed from: b  reason: collision with root package name */
        private final int f42741b;

        /* renamed from: a */
        public Byte next() {
            return Byte.valueOf(nextByte());
        }

        public boolean hasNext() {
            return this.f42740a < this.f42741b;
        }

        public byte nextByte() {
            try {
                byte[] bArr = p.this.f42738b;
                int i10 = this.f42740a;
                this.f42740a = i10 + 1;
                return bArr[i10];
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw new NoSuchElementException(e10.getMessage());
            }
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b() {
            this.f42740a = 0;
            this.f42741b = p.this.size();
        }
    }

    p(byte[] bArr) {
        this.f42738b = bArr;
    }

    static int D(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public boolean B(p pVar, int i10, int i11) {
        if (i11 > pVar.size()) {
            int size = size();
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(i11);
            sb2.append(size);
            throw new IllegalArgumentException(sb2.toString());
        } else if (i10 + i11 <= pVar.size()) {
            byte[] bArr = this.f42738b;
            byte[] bArr2 = pVar.f42738b;
            int C = C() + i11;
            int C2 = C();
            int C3 = pVar.C() + i10;
            while (C2 < C) {
                if (bArr[C2] != bArr2[C3]) {
                    return false;
                }
                C2++;
                C3++;
            }
            return true;
        } else {
            int size2 = pVar.size();
            StringBuilder sb3 = new StringBuilder(59);
            sb3.append("Ran off end of other: ");
            sb3.append(i10);
            sb3.append(", ");
            sb3.append(i11);
            sb3.append(", ");
            sb3.append(size2);
            throw new IllegalArgumentException(sb3.toString());
        }
    }

    /* access modifiers changed from: protected */
    public int C() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d) || size() != ((d) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof p) {
            return B((p) obj, 0, size());
        }
        if (obj instanceof u) {
            return obj.equals(this);
        }
        String valueOf = String.valueOf(obj.getClass());
        StringBuilder sb2 = new StringBuilder(valueOf.length() + 49);
        sb2.append("Has a new type of ByteString been created? Found ");
        sb2.append(valueOf);
        throw new IllegalArgumentException(sb2.toString());
    }

    public int hashCode() {
        int i10 = this.f42739c;
        if (i10 == 0) {
            int size = size();
            i10 = r(size, 0, size);
            if (i10 == 0) {
                i10 = 1;
            }
            this.f42739c = i10;
        }
        return i10;
    }

    /* access modifiers changed from: protected */
    public void i(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f42738b, i10, bArr, i11, i12);
    }

    /* access modifiers changed from: protected */
    public int j() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public boolean k() {
        return true;
    }

    public boolean l() {
        int C = C();
        return y.f(this.f42738b, C, size() + C);
    }

    /* renamed from: n */
    public d.a iterator() {
        return new b();
    }

    public e o() {
        return e.h(this);
    }

    /* access modifiers changed from: protected */
    public int r(int i10, int i11, int i12) {
        return D(i10, this.f42738b, C() + i11, i12);
    }

    /* access modifiers changed from: protected */
    public int s(int i10, int i11, int i12) {
        int C = C() + i11;
        return y.g(i10, this.f42738b, C, i12 + C);
    }

    public int size() {
        return this.f42738b.length;
    }

    /* access modifiers changed from: protected */
    public int t() {
        return this.f42739c;
    }

    public String v(String str) throws UnsupportedEncodingException {
        return new String(this.f42738b, C(), size(), str);
    }

    /* access modifiers changed from: package-private */
    public void y(OutputStream outputStream, int i10, int i11) throws IOException {
        outputStream.write(this.f42738b, C() + i10, i11);
    }

    public byte z(int i10) {
        return this.f42738b[i10];
    }
}
