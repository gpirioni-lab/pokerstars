package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.t1;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;

abstract class e implements f1 {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f5010a;

        /* JADX WARNING: Can't wrap try/catch for region: R(36:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|36) */
        /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.datastore.preferences.protobuf.t1$b[] r0 = androidx.datastore.preferences.protobuf.t1.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f5010a = r0
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.BOOL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f5010a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.BYTES     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f5010a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.DOUBLE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f5010a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.ENUM     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f5010a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.FIXED32     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f5010a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.FIXED64     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f5010a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.FLOAT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f5010a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.INT32     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f5010a     // Catch:{ NoSuchFieldError -> 0x006c }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.INT64     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f5010a     // Catch:{ NoSuchFieldError -> 0x0078 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.MESSAGE     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f5010a     // Catch:{ NoSuchFieldError -> 0x0084 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.SFIXED32     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f5010a     // Catch:{ NoSuchFieldError -> 0x0090 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.SFIXED64     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f5010a     // Catch:{ NoSuchFieldError -> 0x009c }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.SINT32     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f5010a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.SINT64     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f5010a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.STRING     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f5010a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.UINT32     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f5010a     // Catch:{ NoSuchFieldError -> 0x00cc }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.UINT64     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.e.a.<clinit>():void");
        }
    }

    private static final class b extends e {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f5011a;

        /* renamed from: b  reason: collision with root package name */
        private final byte[] f5012b;

        /* renamed from: c  reason: collision with root package name */
        private int f5013c;

        /* renamed from: d  reason: collision with root package name */
        private final int f5014d;

        /* renamed from: e  reason: collision with root package name */
        private int f5015e;

        /* renamed from: f  reason: collision with root package name */
        private int f5016f;

        /* renamed from: g  reason: collision with root package name */
        private int f5017g;

        public b(ByteBuffer byteBuffer, boolean z10) {
            super((a) null);
            this.f5011a = z10;
            this.f5012b = byteBuffer.array();
            int arrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            this.f5013c = arrayOffset;
            this.f5014d = arrayOffset;
            this.f5015e = byteBuffer.arrayOffset() + byteBuffer.limit();
        }

        /* JADX WARNING: Removed duplicated region for block: B:1:0x000f A[LOOP:0: B:1:0x000f->B:4:0x001c, LOOP_START] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void A() throws java.io.IOException {
            /*
                r3 = this;
                int r0 = r3.f5017g
                int r1 = r3.f5016f
                int r1 = androidx.datastore.preferences.protobuf.t1.a(r1)
                r2 = 4
                int r1 = androidx.datastore.preferences.protobuf.t1.c(r1, r2)
                r3.f5017g = r1
            L_0x000f:
                int r1 = r3.getFieldNumber()
                r2 = 2147483647(0x7fffffff, float:NaN)
                if (r1 == r2) goto L_0x001e
                boolean r1 = r3.skipField()
                if (r1 != 0) goto L_0x000f
            L_0x001e:
                int r1 = r3.f5016f
                int r2 = r3.f5017g
                if (r1 != r2) goto L_0x0027
                r3.f5017g = r0
                return
            L_0x0027:
                androidx.datastore.preferences.protobuf.b0 r0 = androidx.datastore.preferences.protobuf.b0.g()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.e.b.A():void");
        }

        private void B() throws IOException {
            int i10 = this.f5015e;
            int i11 = this.f5013c;
            if (i10 - i11 >= 10) {
                byte[] bArr = this.f5012b;
                int i12 = 0;
                while (i12 < 10) {
                    int i13 = i11 + 1;
                    if (bArr[i11] >= 0) {
                        this.f5013c = i13;
                        return;
                    } else {
                        i12++;
                        i11 = i13;
                    }
                }
            }
            C();
        }

        private void C() throws IOException {
            int i10 = 0;
            while (i10 < 10) {
                if (j() < 0) {
                    i10++;
                } else {
                    return;
                }
            }
            throw b0.e();
        }

        private void D(int i10) throws IOException {
            w(i10);
            if ((i10 & 3) != 0) {
                throw b0.g();
            }
        }

        private void E(int i10) throws IOException {
            w(i10);
            if ((i10 & 7) != 0) {
                throw b0.g();
            }
        }

        private boolean i() {
            return this.f5013c == this.f5015e;
        }

        private byte j() throws IOException {
            int i10 = this.f5013c;
            if (i10 != this.f5015e) {
                byte[] bArr = this.f5012b;
                this.f5013c = i10 + 1;
                return bArr[i10];
            }
            throw b0.k();
        }

        private Object k(t1.b bVar, Class<?> cls, p pVar) throws IOException {
            switch (a.f5010a[bVar.ordinal()]) {
                case 1:
                    return Boolean.valueOf(readBool());
                case 2:
                    return readBytes();
                case 3:
                    return Double.valueOf(readDouble());
                case 4:
                    return Integer.valueOf(readEnum());
                case 5:
                    return Integer.valueOf(readFixed32());
                case 6:
                    return Long.valueOf(readFixed64());
                case 7:
                    return Float.valueOf(readFloat());
                case 8:
                    return Integer.valueOf(readInt32());
                case 9:
                    return Long.valueOf(readInt64());
                case 10:
                    return d(cls, pVar);
                case 11:
                    return Integer.valueOf(readSFixed32());
                case 12:
                    return Long.valueOf(readSFixed64());
                case 13:
                    return Integer.valueOf(readSInt32());
                case 14:
                    return Long.valueOf(readSInt64());
                case 15:
                    return readStringRequireUtf8();
                case 16:
                    return Integer.valueOf(readUInt32());
                case 17:
                    return Long.valueOf(readUInt64());
                default:
                    throw new RuntimeException("unsupported field type.");
            }
        }

        private <T> T l(g1<T> g1Var, p pVar) throws IOException {
            int i10 = this.f5017g;
            this.f5017g = t1.c(t1.a(this.f5016f), 4);
            try {
                T newInstance = g1Var.newInstance();
                g1Var.a(newInstance, this, pVar);
                g1Var.makeImmutable(newInstance);
                if (this.f5016f == this.f5017g) {
                    return newInstance;
                }
                throw b0.g();
            } finally {
                this.f5017g = i10;
            }
        }

        private int m() throws IOException {
            w(4);
            return n();
        }

        private int n() {
            int i10 = this.f5013c;
            byte[] bArr = this.f5012b;
            this.f5013c = i10 + 4;
            return ((bArr[i10 + 3] & UnsignedBytes.MAX_VALUE) << Ascii.CAN) | (bArr[i10] & UnsignedBytes.MAX_VALUE) | ((bArr[i10 + 1] & UnsignedBytes.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UnsignedBytes.MAX_VALUE) << 16);
        }

        private long o() throws IOException {
            w(8);
            return p();
        }

        private long p() {
            int i10 = this.f5013c;
            byte[] bArr = this.f5012b;
            this.f5013c = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        private <T> T q(g1<T> g1Var, p pVar) throws IOException {
            int t10 = t();
            w(t10);
            int i10 = this.f5015e;
            int i11 = this.f5013c + t10;
            this.f5015e = i11;
            try {
                T newInstance = g1Var.newInstance();
                g1Var.a(newInstance, this, pVar);
                g1Var.makeImmutable(newInstance);
                if (this.f5013c == i11) {
                    return newInstance;
                }
                throw b0.g();
            } finally {
                this.f5015e = i10;
            }
        }

        private int t() throws IOException {
            byte b10;
            int i10 = this.f5013c;
            int i11 = this.f5015e;
            if (i11 != i10) {
                byte[] bArr = this.f5012b;
                int i12 = i10 + 1;
                byte b11 = bArr[i10];
                if (b11 >= 0) {
                    this.f5013c = i12;
                    return b11;
                } else if (i11 - i12 < 9) {
                    return (int) v();
                } else {
                    int i13 = i12 + 1;
                    byte b12 = b11 ^ (bArr[i12] << 7);
                    if (b12 < 0) {
                        b10 = b12 ^ Byte.MIN_VALUE;
                    } else {
                        int i14 = i13 + 1;
                        byte b13 = b12 ^ (bArr[i13] << 14);
                        if (b13 >= 0) {
                            b10 = b13 ^ 16256;
                        } else {
                            i13 = i14 + 1;
                            byte b14 = b13 ^ (bArr[i14] << Ascii.NAK);
                            if (b14 < 0) {
                                b10 = b14 ^ -2080896;
                            } else {
                                i14 = i13 + 1;
                                byte b15 = bArr[i13];
                                b10 = (b14 ^ (b15 << 28)) ^ 266354560;
                                if (b15 < 0) {
                                    i13 = i14 + 1;
                                    if (bArr[i14] < 0) {
                                        i14 = i13 + 1;
                                        if (bArr[i13] < 0) {
                                            i13 = i14 + 1;
                                            if (bArr[i14] < 0) {
                                                i14 = i13 + 1;
                                                if (bArr[i13] < 0) {
                                                    i13 = i14 + 1;
                                                    if (bArr[i14] < 0) {
                                                        throw b0.e();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i13 = i14;
                    }
                    this.f5013c = i13;
                    return b10;
                }
            } else {
                throw b0.k();
            }
        }

        private long v() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte j11 = j();
                j10 |= ((long) (j11 & Ascii.DEL)) << i10;
                if ((j11 & 128) == 0) {
                    return j10;
                }
            }
            throw b0.e();
        }

        private void w(int i10) throws IOException {
            if (i10 < 0 || i10 > this.f5015e - this.f5013c) {
                throw b0.k();
            }
        }

        private void x(int i10) throws IOException {
            if (this.f5013c != i10) {
                throw b0.k();
            }
        }

        private void y(int i10) throws IOException {
            if (t1.b(this.f5016f) != i10) {
                throw b0.d();
            }
        }

        private void z(int i10) throws IOException {
            w(i10);
            this.f5013c += i10;
        }

        public <T> T a(g1<T> g1Var, p pVar) throws IOException {
            y(2);
            return q(g1Var, pVar);
        }

        public <T> void b(List<T> list, g1<T> g1Var, p pVar) throws IOException {
            int i10;
            if (t1.b(this.f5016f) == 2) {
                int i11 = this.f5016f;
                do {
                    list.add(q(g1Var, pVar));
                    if (!i()) {
                        i10 = this.f5013c;
                    } else {
                        return;
                    }
                } while (t() == i11);
                this.f5013c = i10;
                return;
            }
            throw b0.d();
        }

        public <T> T c(g1<T> g1Var, p pVar) throws IOException {
            y(3);
            return l(g1Var, pVar);
        }

        public <T> T d(Class<T> cls, p pVar) throws IOException {
            y(2);
            return q(c1.a().d(cls), pVar);
        }

        public <T> T e(Class<T> cls, p pVar) throws IOException {
            y(3);
            return l(c1.a().d(cls), pVar);
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(3:19|20|(2:22|35)(3:30|23|24)) */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0052, code lost:
            if (skipField() != false) goto L_0x0054;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x005a, code lost:
            throw new androidx.datastore.preferences.protobuf.b0("Unable to parse map entry.");
         */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x004e */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public <K, V> void f(java.util.Map<K, V> r8, androidx.datastore.preferences.protobuf.k0.a<K, V> r9, androidx.datastore.preferences.protobuf.p r10) throws java.io.IOException {
            /*
                r7 = this;
                r0 = 2
                r7.y(r0)
                int r1 = r7.t()
                r7.w(r1)
                int r2 = r7.f5015e
                int r3 = r7.f5013c
                int r3 = r3 + r1
                r7.f5015e = r3
                K r1 = r9.f5124b     // Catch:{ all -> 0x005b }
                V r3 = r9.f5126d     // Catch:{ all -> 0x005b }
            L_0x0016:
                int r4 = r7.getFieldNumber()     // Catch:{ all -> 0x005b }
                r5 = 2147483647(0x7fffffff, float:NaN)
                if (r4 != r5) goto L_0x0025
                r8.put(r1, r3)     // Catch:{ all -> 0x005b }
                r7.f5015e = r2
                return
            L_0x0025:
                r5 = 1
                java.lang.String r6 = "Unable to parse map entry."
                if (r4 == r5) goto L_0x0046
                if (r4 == r0) goto L_0x0039
                boolean r4 = r7.skipField()     // Catch:{ a -> 0x004e }
                if (r4 == 0) goto L_0x0033
                goto L_0x0016
            L_0x0033:
                androidx.datastore.preferences.protobuf.b0 r4 = new androidx.datastore.preferences.protobuf.b0     // Catch:{ a -> 0x004e }
                r4.<init>(r6)     // Catch:{ a -> 0x004e }
                throw r4     // Catch:{ a -> 0x004e }
            L_0x0039:
                androidx.datastore.preferences.protobuf.t1$b r4 = r9.f5125c     // Catch:{ a -> 0x004e }
                V r5 = r9.f5126d     // Catch:{ a -> 0x004e }
                java.lang.Class r5 = r5.getClass()     // Catch:{ a -> 0x004e }
                java.lang.Object r3 = r7.k(r4, r5, r10)     // Catch:{ a -> 0x004e }
                goto L_0x0016
            L_0x0046:
                androidx.datastore.preferences.protobuf.t1$b r4 = r9.f5123a     // Catch:{ a -> 0x004e }
                r5 = 0
                java.lang.Object r1 = r7.k(r4, r5, r5)     // Catch:{ a -> 0x004e }
                goto L_0x0016
            L_0x004e:
                boolean r4 = r7.skipField()     // Catch:{ all -> 0x005b }
                if (r4 == 0) goto L_0x0055
                goto L_0x0016
            L_0x0055:
                androidx.datastore.preferences.protobuf.b0 r8 = new androidx.datastore.preferences.protobuf.b0     // Catch:{ all -> 0x005b }
                r8.<init>(r6)     // Catch:{ all -> 0x005b }
                throw r8     // Catch:{ all -> 0x005b }
            L_0x005b:
                r8 = move-exception
                r7.f5015e = r2
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.e.b.f(java.util.Map, androidx.datastore.preferences.protobuf.k0$a, androidx.datastore.preferences.protobuf.p):void");
        }

        public <T> void g(List<T> list, g1<T> g1Var, p pVar) throws IOException {
            int i10;
            if (t1.b(this.f5016f) == 3) {
                int i11 = this.f5016f;
                do {
                    list.add(l(g1Var, pVar));
                    if (!i()) {
                        i10 = this.f5013c;
                    } else {
                        return;
                    }
                } while (t() == i11);
                this.f5013c = i10;
                return;
            }
            throw b0.d();
        }

        public int getFieldNumber() throws IOException {
            if (i()) {
                return Integer.MAX_VALUE;
            }
            int t10 = t();
            this.f5016f = t10;
            if (t10 == this.f5017g) {
                return Integer.MAX_VALUE;
            }
            return t1.a(t10);
        }

        public int getTag() {
            return this.f5016f;
        }

        public String r(boolean z10) throws IOException {
            y(2);
            int t10 = t();
            if (t10 == 0) {
                return "";
            }
            w(t10);
            if (z10) {
                byte[] bArr = this.f5012b;
                int i10 = this.f5013c;
                if (!s1.n(bArr, i10, i10 + t10)) {
                    throw b0.c();
                }
            }
            String str = new String(this.f5012b, this.f5013c, t10, a0.f4991a);
            this.f5013c += t10;
            return str;
        }

        public boolean readBool() throws IOException {
            y(0);
            if (t() != 0) {
                return true;
            }
            return false;
        }

        public void readBoolList(List<Boolean> list) throws IOException {
            int i10;
            boolean z10;
            int i11;
            boolean z11;
            if (list instanceof f) {
                f fVar = (f) list;
                int b10 = t1.b(this.f5016f);
                if (b10 == 0) {
                    do {
                        fVar.addBoolean(readBool());
                        if (!i()) {
                            i11 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i11;
                } else if (b10 == 2) {
                    int t10 = this.f5013c + t();
                    while (this.f5013c < t10) {
                        if (t() != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        fVar.addBoolean(z11);
                    }
                    x(t10);
                } else {
                    throw b0.d();
                }
            } else {
                int b11 = t1.b(this.f5016f);
                if (b11 == 0) {
                    do {
                        list.add(Boolean.valueOf(readBool()));
                        if (!i()) {
                            i10 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i10;
                } else if (b11 == 2) {
                    int t11 = this.f5013c + t();
                    while (this.f5013c < t11) {
                        if (t() != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        list.add(Boolean.valueOf(z10));
                    }
                    x(t11);
                } else {
                    throw b0.d();
                }
            }
        }

        public h readBytes() throws IOException {
            h hVar;
            y(2);
            int t10 = t();
            if (t10 == 0) {
                return h.f5033b;
            }
            w(t10);
            if (this.f5011a) {
                hVar = h.z(this.f5012b, this.f5013c, t10);
            } else {
                hVar = h.g(this.f5012b, this.f5013c, t10);
            }
            this.f5013c += t10;
            return hVar;
        }

        public void readBytesList(List<h> list) throws IOException {
            int i10;
            if (t1.b(this.f5016f) == 2) {
                do {
                    list.add(readBytes());
                    if (!i()) {
                        i10 = this.f5013c;
                    } else {
                        return;
                    }
                } while (t() == this.f5016f);
                this.f5013c = i10;
                return;
            }
            throw b0.d();
        }

        public double readDouble() throws IOException {
            y(1);
            return Double.longBitsToDouble(o());
        }

        public void readDoubleList(List<Double> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof m) {
                m mVar = (m) list;
                int b10 = t1.b(this.f5016f);
                if (b10 == 1) {
                    do {
                        mVar.addDouble(readDouble());
                        if (!i()) {
                            i11 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i11;
                } else if (b10 == 2) {
                    int t10 = t();
                    E(t10);
                    int i12 = this.f5013c + t10;
                    while (this.f5013c < i12) {
                        mVar.addDouble(Double.longBitsToDouble(p()));
                    }
                } else {
                    throw b0.d();
                }
            } else {
                int b11 = t1.b(this.f5016f);
                if (b11 == 1) {
                    do {
                        list.add(Double.valueOf(readDouble()));
                        if (!i()) {
                            i10 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i10;
                } else if (b11 == 2) {
                    int t11 = t();
                    E(t11);
                    int i13 = this.f5013c + t11;
                    while (this.f5013c < i13) {
                        list.add(Double.valueOf(Double.longBitsToDouble(p())));
                    }
                } else {
                    throw b0.d();
                }
            }
        }

        public int readEnum() throws IOException {
            y(0);
            return t();
        }

        public void readEnumList(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof z) {
                z zVar = (z) list;
                int b10 = t1.b(this.f5016f);
                if (b10 == 0) {
                    do {
                        zVar.addInt(readEnum());
                        if (!i()) {
                            i11 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i11;
                } else if (b10 == 2) {
                    int t10 = this.f5013c + t();
                    while (this.f5013c < t10) {
                        zVar.addInt(t());
                    }
                } else {
                    throw b0.d();
                }
            } else {
                int b11 = t1.b(this.f5016f);
                if (b11 == 0) {
                    do {
                        list.add(Integer.valueOf(readEnum()));
                        if (!i()) {
                            i10 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i10;
                } else if (b11 == 2) {
                    int t11 = this.f5013c + t();
                    while (this.f5013c < t11) {
                        list.add(Integer.valueOf(t()));
                    }
                } else {
                    throw b0.d();
                }
            }
        }

        public int readFixed32() throws IOException {
            y(5);
            return m();
        }

        public void readFixed32List(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof z) {
                z zVar = (z) list;
                int b10 = t1.b(this.f5016f);
                if (b10 == 2) {
                    int t10 = t();
                    D(t10);
                    int i12 = this.f5013c + t10;
                    while (this.f5013c < i12) {
                        zVar.addInt(n());
                    }
                } else if (b10 == 5) {
                    do {
                        zVar.addInt(readFixed32());
                        if (!i()) {
                            i11 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i11;
                } else {
                    throw b0.d();
                }
            } else {
                int b11 = t1.b(this.f5016f);
                if (b11 == 2) {
                    int t11 = t();
                    D(t11);
                    int i13 = this.f5013c + t11;
                    while (this.f5013c < i13) {
                        list.add(Integer.valueOf(n()));
                    }
                } else if (b11 == 5) {
                    do {
                        list.add(Integer.valueOf(readFixed32()));
                        if (!i()) {
                            i10 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i10;
                } else {
                    throw b0.d();
                }
            }
        }

        public long readFixed64() throws IOException {
            y(1);
            return o();
        }

        public void readFixed64List(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof i0) {
                i0 i0Var = (i0) list;
                int b10 = t1.b(this.f5016f);
                if (b10 == 1) {
                    do {
                        i0Var.addLong(readFixed64());
                        if (!i()) {
                            i11 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i11;
                } else if (b10 == 2) {
                    int t10 = t();
                    E(t10);
                    int i12 = this.f5013c + t10;
                    while (this.f5013c < i12) {
                        i0Var.addLong(p());
                    }
                } else {
                    throw b0.d();
                }
            } else {
                int b11 = t1.b(this.f5016f);
                if (b11 == 1) {
                    do {
                        list.add(Long.valueOf(readFixed64()));
                        if (!i()) {
                            i10 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i10;
                } else if (b11 == 2) {
                    int t11 = t();
                    E(t11);
                    int i13 = this.f5013c + t11;
                    while (this.f5013c < i13) {
                        list.add(Long.valueOf(p()));
                    }
                } else {
                    throw b0.d();
                }
            }
        }

        public float readFloat() throws IOException {
            y(5);
            return Float.intBitsToFloat(m());
        }

        public void readFloatList(List<Float> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof w) {
                w wVar = (w) list;
                int b10 = t1.b(this.f5016f);
                if (b10 == 2) {
                    int t10 = t();
                    D(t10);
                    int i12 = this.f5013c + t10;
                    while (this.f5013c < i12) {
                        wVar.addFloat(Float.intBitsToFloat(n()));
                    }
                } else if (b10 == 5) {
                    do {
                        wVar.addFloat(readFloat());
                        if (!i()) {
                            i11 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i11;
                } else {
                    throw b0.d();
                }
            } else {
                int b11 = t1.b(this.f5016f);
                if (b11 == 2) {
                    int t11 = t();
                    D(t11);
                    int i13 = this.f5013c + t11;
                    while (this.f5013c < i13) {
                        list.add(Float.valueOf(Float.intBitsToFloat(n())));
                    }
                } else if (b11 == 5) {
                    do {
                        list.add(Float.valueOf(readFloat()));
                        if (!i()) {
                            i10 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i10;
                } else {
                    throw b0.d();
                }
            }
        }

        public int readInt32() throws IOException {
            y(0);
            return t();
        }

        public void readInt32List(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof z) {
                z zVar = (z) list;
                int b10 = t1.b(this.f5016f);
                if (b10 == 0) {
                    do {
                        zVar.addInt(readInt32());
                        if (!i()) {
                            i11 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i11;
                } else if (b10 == 2) {
                    int t10 = this.f5013c + t();
                    while (this.f5013c < t10) {
                        zVar.addInt(t());
                    }
                    x(t10);
                } else {
                    throw b0.d();
                }
            } else {
                int b11 = t1.b(this.f5016f);
                if (b11 == 0) {
                    do {
                        list.add(Integer.valueOf(readInt32()));
                        if (!i()) {
                            i10 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i10;
                } else if (b11 == 2) {
                    int t11 = this.f5013c + t();
                    while (this.f5013c < t11) {
                        list.add(Integer.valueOf(t()));
                    }
                    x(t11);
                } else {
                    throw b0.d();
                }
            }
        }

        public long readInt64() throws IOException {
            y(0);
            return u();
        }

        public void readInt64List(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof i0) {
                i0 i0Var = (i0) list;
                int b10 = t1.b(this.f5016f);
                if (b10 == 0) {
                    do {
                        i0Var.addLong(readInt64());
                        if (!i()) {
                            i11 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i11;
                } else if (b10 == 2) {
                    int t10 = this.f5013c + t();
                    while (this.f5013c < t10) {
                        i0Var.addLong(u());
                    }
                    x(t10);
                } else {
                    throw b0.d();
                }
            } else {
                int b11 = t1.b(this.f5016f);
                if (b11 == 0) {
                    do {
                        list.add(Long.valueOf(readInt64()));
                        if (!i()) {
                            i10 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i10;
                } else if (b11 == 2) {
                    int t11 = this.f5013c + t();
                    while (this.f5013c < t11) {
                        list.add(Long.valueOf(u()));
                    }
                    x(t11);
                } else {
                    throw b0.d();
                }
            }
        }

        public int readSFixed32() throws IOException {
            y(5);
            return m();
        }

        public void readSFixed32List(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof z) {
                z zVar = (z) list;
                int b10 = t1.b(this.f5016f);
                if (b10 == 2) {
                    int t10 = t();
                    D(t10);
                    int i12 = this.f5013c + t10;
                    while (this.f5013c < i12) {
                        zVar.addInt(n());
                    }
                } else if (b10 == 5) {
                    do {
                        zVar.addInt(readSFixed32());
                        if (!i()) {
                            i11 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i11;
                } else {
                    throw b0.d();
                }
            } else {
                int b11 = t1.b(this.f5016f);
                if (b11 == 2) {
                    int t11 = t();
                    D(t11);
                    int i13 = this.f5013c + t11;
                    while (this.f5013c < i13) {
                        list.add(Integer.valueOf(n()));
                    }
                } else if (b11 == 5) {
                    do {
                        list.add(Integer.valueOf(readSFixed32()));
                        if (!i()) {
                            i10 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i10;
                } else {
                    throw b0.d();
                }
            }
        }

        public long readSFixed64() throws IOException {
            y(1);
            return o();
        }

        public void readSFixed64List(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof i0) {
                i0 i0Var = (i0) list;
                int b10 = t1.b(this.f5016f);
                if (b10 == 1) {
                    do {
                        i0Var.addLong(readSFixed64());
                        if (!i()) {
                            i11 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i11;
                } else if (b10 == 2) {
                    int t10 = t();
                    E(t10);
                    int i12 = this.f5013c + t10;
                    while (this.f5013c < i12) {
                        i0Var.addLong(p());
                    }
                } else {
                    throw b0.d();
                }
            } else {
                int b11 = t1.b(this.f5016f);
                if (b11 == 1) {
                    do {
                        list.add(Long.valueOf(readSFixed64()));
                        if (!i()) {
                            i10 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i10;
                } else if (b11 == 2) {
                    int t11 = t();
                    E(t11);
                    int i13 = this.f5013c + t11;
                    while (this.f5013c < i13) {
                        list.add(Long.valueOf(p()));
                    }
                } else {
                    throw b0.d();
                }
            }
        }

        public int readSInt32() throws IOException {
            y(0);
            return i.b(t());
        }

        public void readSInt32List(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof z) {
                z zVar = (z) list;
                int b10 = t1.b(this.f5016f);
                if (b10 == 0) {
                    do {
                        zVar.addInt(readSInt32());
                        if (!i()) {
                            i11 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i11;
                } else if (b10 == 2) {
                    int t10 = this.f5013c + t();
                    while (this.f5013c < t10) {
                        zVar.addInt(i.b(t()));
                    }
                } else {
                    throw b0.d();
                }
            } else {
                int b11 = t1.b(this.f5016f);
                if (b11 == 0) {
                    do {
                        list.add(Integer.valueOf(readSInt32()));
                        if (!i()) {
                            i10 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i10;
                } else if (b11 == 2) {
                    int t11 = this.f5013c + t();
                    while (this.f5013c < t11) {
                        list.add(Integer.valueOf(i.b(t())));
                    }
                } else {
                    throw b0.d();
                }
            }
        }

        public long readSInt64() throws IOException {
            y(0);
            return i.c(u());
        }

        public void readSInt64List(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof i0) {
                i0 i0Var = (i0) list;
                int b10 = t1.b(this.f5016f);
                if (b10 == 0) {
                    do {
                        i0Var.addLong(readSInt64());
                        if (!i()) {
                            i11 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i11;
                } else if (b10 == 2) {
                    int t10 = this.f5013c + t();
                    while (this.f5013c < t10) {
                        i0Var.addLong(i.c(u()));
                    }
                } else {
                    throw b0.d();
                }
            } else {
                int b11 = t1.b(this.f5016f);
                if (b11 == 0) {
                    do {
                        list.add(Long.valueOf(readSInt64()));
                        if (!i()) {
                            i10 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i10;
                } else if (b11 == 2) {
                    int t11 = this.f5013c + t();
                    while (this.f5013c < t11) {
                        list.add(Long.valueOf(i.c(u())));
                    }
                } else {
                    throw b0.d();
                }
            }
        }

        public String readString() throws IOException {
            return r(false);
        }

        public void readStringList(List<String> list) throws IOException {
            s(list, false);
        }

        public void readStringListRequireUtf8(List<String> list) throws IOException {
            s(list, true);
        }

        public String readStringRequireUtf8() throws IOException {
            return r(true);
        }

        public int readUInt32() throws IOException {
            y(0);
            return t();
        }

        public void readUInt32List(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof z) {
                z zVar = (z) list;
                int b10 = t1.b(this.f5016f);
                if (b10 == 0) {
                    do {
                        zVar.addInt(readUInt32());
                        if (!i()) {
                            i11 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i11;
                } else if (b10 == 2) {
                    int t10 = this.f5013c + t();
                    while (this.f5013c < t10) {
                        zVar.addInt(t());
                    }
                } else {
                    throw b0.d();
                }
            } else {
                int b11 = t1.b(this.f5016f);
                if (b11 == 0) {
                    do {
                        list.add(Integer.valueOf(readUInt32()));
                        if (!i()) {
                            i10 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i10;
                } else if (b11 == 2) {
                    int t11 = this.f5013c + t();
                    while (this.f5013c < t11) {
                        list.add(Integer.valueOf(t()));
                    }
                } else {
                    throw b0.d();
                }
            }
        }

        public long readUInt64() throws IOException {
            y(0);
            return u();
        }

        public void readUInt64List(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (list instanceof i0) {
                i0 i0Var = (i0) list;
                int b10 = t1.b(this.f5016f);
                if (b10 == 0) {
                    do {
                        i0Var.addLong(readUInt64());
                        if (!i()) {
                            i11 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i11;
                } else if (b10 == 2) {
                    int t10 = this.f5013c + t();
                    while (this.f5013c < t10) {
                        i0Var.addLong(u());
                    }
                    x(t10);
                } else {
                    throw b0.d();
                }
            } else {
                int b11 = t1.b(this.f5016f);
                if (b11 == 0) {
                    do {
                        list.add(Long.valueOf(readUInt64()));
                        if (!i()) {
                            i10 = this.f5013c;
                        } else {
                            return;
                        }
                    } while (t() == this.f5016f);
                    this.f5013c = i10;
                } else if (b11 == 2) {
                    int t11 = this.f5013c + t();
                    while (this.f5013c < t11) {
                        list.add(Long.valueOf(u()));
                    }
                    x(t11);
                } else {
                    throw b0.d();
                }
            }
        }

        public void s(List<String> list, boolean z10) throws IOException {
            int i10;
            int i11;
            if (t1.b(this.f5016f) != 2) {
                throw b0.d();
            } else if (!(list instanceof g0) || z10) {
                do {
                    list.add(r(z10));
                    if (!i()) {
                        i10 = this.f5013c;
                    } else {
                        return;
                    }
                } while (t() == this.f5016f);
                this.f5013c = i10;
            } else {
                g0 g0Var = (g0) list;
                do {
                    g0Var.A(readBytes());
                    if (!i()) {
                        i11 = this.f5013c;
                    } else {
                        return;
                    }
                } while (t() == this.f5016f);
                this.f5013c = i11;
            }
        }

        public boolean skipField() throws IOException {
            int i10;
            if (i() || (i10 = this.f5016f) == this.f5017g) {
                return false;
            }
            int b10 = t1.b(i10);
            if (b10 == 0) {
                B();
                return true;
            } else if (b10 == 1) {
                z(8);
                return true;
            } else if (b10 == 2) {
                z(t());
                return true;
            } else if (b10 == 3) {
                A();
                return true;
            } else if (b10 == 5) {
                z(4);
                return true;
            } else {
                throw b0.d();
            }
        }

        public long u() throws IOException {
            long j10;
            int i10;
            long j11;
            long j12;
            byte b10;
            int i11 = this.f5013c;
            int i12 = this.f5015e;
            if (i12 != i11) {
                byte[] bArr = this.f5012b;
                int i13 = i11 + 1;
                byte b11 = bArr[i11];
                if (b11 >= 0) {
                    this.f5013c = i13;
                    return (long) b11;
                } else if (i12 - i13 < 9) {
                    return v();
                } else {
                    int i14 = i13 + 1;
                    byte b12 = b11 ^ (bArr[i13] << 7);
                    if (b12 < 0) {
                        b10 = b12 ^ Byte.MIN_VALUE;
                    } else {
                        int i15 = i14 + 1;
                        byte b13 = b12 ^ (bArr[i14] << 14);
                        if (b13 >= 0) {
                            i10 = i15;
                            j10 = (long) (b13 ^ 16256);
                        } else {
                            i14 = i15 + 1;
                            byte b14 = b13 ^ (bArr[i15] << Ascii.NAK);
                            if (b14 < 0) {
                                b10 = b14 ^ -2080896;
                            } else {
                                long j13 = (long) b14;
                                int i16 = i14 + 1;
                                long j14 = j13 ^ (((long) bArr[i14]) << 28);
                                if (j14 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i17 = i16 + 1;
                                    long j15 = j14 ^ (((long) bArr[i16]) << 35);
                                    if (j15 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i16 = i17 + 1;
                                        j14 = j15 ^ (((long) bArr[i17]) << 42);
                                        if (j14 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i17 = i16 + 1;
                                            j15 = j14 ^ (((long) bArr[i16]) << 49);
                                            if (j15 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                int i18 = i17 + 1;
                                                long j16 = (j15 ^ (((long) bArr[i17]) << 56)) ^ 71499008037633920L;
                                                if (j16 < 0) {
                                                    i10 = i18 + 1;
                                                    if (((long) bArr[i18]) < 0) {
                                                        throw b0.e();
                                                    }
                                                } else {
                                                    i10 = i18;
                                                }
                                                j10 = j16;
                                            }
                                        }
                                    }
                                    j10 = j15 ^ j11;
                                }
                                j10 = j14 ^ j12;
                                i10 = i16;
                            }
                        }
                        this.f5013c = i10;
                        return j10;
                    }
                    j10 = (long) b10;
                    this.f5013c = i10;
                    return j10;
                }
            } else {
                throw b0.k();
            }
        }
    }

    private e() {
    }

    /* synthetic */ e(a aVar) {
        this();
    }

    public static e h(ByteBuffer byteBuffer, boolean z10) {
        if (byteBuffer.hasArray()) {
            return new b(byteBuffer, z10);
        }
        throw new IllegalArgumentException("Direct buffers not yet supported");
    }
}
