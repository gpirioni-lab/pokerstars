package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.NoSuchElementException;
import kotlin.reflect.jvm.internal.impl.protobuf.d;

class c extends p {

    /* renamed from: d  reason: collision with root package name */
    private final int f42665d;

    /* renamed from: e  reason: collision with root package name */
    private final int f42666e;

    private class b implements d.a {

        /* renamed from: a  reason: collision with root package name */
        private int f42667a;

        /* renamed from: b  reason: collision with root package name */
        private final int f42668b;

        /* renamed from: a */
        public Byte next() {
            return Byte.valueOf(nextByte());
        }

        public boolean hasNext() {
            return this.f42667a < this.f42668b;
        }

        public byte nextByte() {
            int i10 = this.f42667a;
            if (i10 < this.f42668b) {
                byte[] bArr = c.this.f42738b;
                this.f42667a = i10 + 1;
                return bArr[i10];
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b() {
            int C = c.this.C();
            this.f42667a = C;
            this.f42668b = C + c.this.size();
        }
    }

    c(byte[] bArr, int i10, int i11) {
        super(bArr);
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("Offset too small: ");
            sb2.append(i10);
            throw new IllegalArgumentException(sb2.toString());
        } else if (i11 < 0) {
            StringBuilder sb3 = new StringBuilder(29);
            sb3.append("Length too small: ");
            sb3.append(i10);
            throw new IllegalArgumentException(sb3.toString());
        } else if (((long) i10) + ((long) i11) <= ((long) bArr.length)) {
            this.f42665d = i10;
            this.f42666e = i11;
        } else {
            StringBuilder sb4 = new StringBuilder(48);
            sb4.append("Offset+Length too large: ");
            sb4.append(i10);
            sb4.append("+");
            sb4.append(i11);
            throw new IllegalArgumentException(sb4.toString());
        }
    }

    /* access modifiers changed from: protected */
    public int C() {
        return this.f42665d;
    }

    /* access modifiers changed from: protected */
    public void i(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f42738b, C() + i10, bArr, i11, i12);
    }

    /* renamed from: n */
    public d.a iterator() {
        return new b();
    }

    public int size() {
        return this.f42666e;
    }

    public byte z(int i10) {
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(28);
            sb2.append("Index too small: ");
            sb2.append(i10);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        } else if (i10 < size()) {
            return this.f42738b[this.f42665d + i10];
        } else {
            int size = size();
            StringBuilder sb3 = new StringBuilder(41);
            sb3.append("Index too large: ");
            sb3.append(i10);
            sb3.append(", ");
            sb3.append(size);
            throw new ArrayIndexOutOfBoundsException(sb3.toString());
        }
    }
}
