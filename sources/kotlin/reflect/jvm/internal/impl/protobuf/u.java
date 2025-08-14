package kotlin.reflect.jvm.internal.impl.protobuf;

import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;
import kotlin.reflect.jvm.internal.impl.protobuf.d;

class u extends d {
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static final int[] f42743h;

    /* renamed from: b  reason: collision with root package name */
    private final int f42744b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final d f42745c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final d f42746d;

    /* renamed from: e  reason: collision with root package name */
    private final int f42747e;

    /* renamed from: f  reason: collision with root package name */
    private final int f42748f;

    /* renamed from: g  reason: collision with root package name */
    private int f42749g;

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Stack<d> f42750a;

        private b() {
            this.f42750a = new Stack<>();
        }

        /* access modifiers changed from: private */
        public d b(d dVar, d dVar2) {
            c(dVar);
            c(dVar2);
            d pop = this.f42750a.pop();
            while (!this.f42750a.isEmpty()) {
                pop = new u(this.f42750a.pop(), pop);
            }
            return pop;
        }

        private void c(d dVar) {
            if (dVar.k()) {
                e(dVar);
            } else if (dVar instanceof u) {
                u uVar = (u) dVar;
                c(uVar.f42745c);
                c(uVar.f42746d);
            } else {
                String valueOf = String.valueOf(dVar.getClass());
                StringBuilder sb2 = new StringBuilder(valueOf.length() + 49);
                sb2.append("Has a new type of ByteString been created? Found ");
                sb2.append(valueOf);
                throw new IllegalArgumentException(sb2.toString());
            }
        }

        private int d(int i10) {
            int binarySearch = Arrays.binarySearch(u.f42743h, i10);
            return binarySearch < 0 ? (-(binarySearch + 1)) - 1 : binarySearch;
        }

        private void e(d dVar) {
            int d10 = d(dVar.size());
            int i10 = u.f42743h[d10 + 1];
            if (this.f42750a.isEmpty() || this.f42750a.peek().size() >= i10) {
                this.f42750a.push(dVar);
                return;
            }
            int i11 = u.f42743h[d10];
            d pop = this.f42750a.pop();
            while (!this.f42750a.isEmpty() && this.f42750a.peek().size() < i11) {
                pop = new u(this.f42750a.pop(), pop);
            }
            u uVar = new u(pop, dVar);
            while (!this.f42750a.isEmpty()) {
                if (this.f42750a.peek().size() >= u.f42743h[d(uVar.size()) + 1]) {
                    break;
                }
                uVar = new u(this.f42750a.pop(), uVar);
            }
            this.f42750a.push(uVar);
        }
    }

    private static class c implements Iterator<p> {

        /* renamed from: a  reason: collision with root package name */
        private final Stack<u> f42751a;

        /* renamed from: b  reason: collision with root package name */
        private p f42752b;

        private p a(d dVar) {
            while (dVar instanceof u) {
                u uVar = (u) dVar;
                this.f42751a.push(uVar);
                dVar = uVar.f42745c;
            }
            return (p) dVar;
        }

        private p b() {
            while (!this.f42751a.isEmpty()) {
                p a10 = a(this.f42751a.pop().f42746d);
                if (!a10.isEmpty()) {
                    return a10;
                }
            }
            return null;
        }

        /* renamed from: c */
        public p next() {
            p pVar = this.f42752b;
            if (pVar != null) {
                this.f42752b = b();
                return pVar;
            }
            throw new NoSuchElementException();
        }

        public boolean hasNext() {
            return this.f42752b != null;
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }

        private c(d dVar) {
            this.f42751a = new Stack<>();
            this.f42752b = a(dVar);
        }
    }

    private class d implements d.a {

        /* renamed from: a  reason: collision with root package name */
        private final c f42753a;

        /* renamed from: b  reason: collision with root package name */
        private d.a f42754b;

        /* renamed from: c  reason: collision with root package name */
        int f42755c;

        /* renamed from: a */
        public Byte next() {
            return Byte.valueOf(nextByte());
        }

        public boolean hasNext() {
            return this.f42755c > 0;
        }

        public byte nextByte() {
            if (!this.f42754b.hasNext()) {
                this.f42754b = this.f42753a.next().iterator();
            }
            this.f42755c--;
            return this.f42754b.nextByte();
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }

        private d() {
            c cVar = new c(u.this);
            this.f42753a = cVar;
            this.f42754b = cVar.next().iterator();
            this.f42755c = u.this.size();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        int i11 = 1;
        while (i10 > 0) {
            arrayList.add(Integer.valueOf(i10));
            int i12 = i11 + i10;
            i11 = i10;
            i10 = i12;
        }
        arrayList.add(Integer.MAX_VALUE);
        f42743h = new int[arrayList.size()];
        int i13 = 0;
        while (true) {
            int[] iArr = f42743h;
            if (i13 < iArr.length) {
                iArr[i13] = ((Integer) arrayList.get(i13)).intValue();
                i13++;
            } else {
                return;
            }
        }
    }

    static d D(d dVar, d dVar2) {
        u uVar;
        if (dVar instanceof u) {
            uVar = (u) dVar;
        } else {
            uVar = null;
        }
        if (dVar2.size() == 0) {
            return dVar;
        }
        if (dVar.size() != 0) {
            int size = dVar.size() + dVar2.size();
            if (size < 128) {
                return E(dVar, dVar2);
            }
            if (uVar != null && uVar.f42746d.size() + dVar2.size() < 128) {
                dVar2 = new u(uVar.f42745c, E(uVar.f42746d, dVar2));
            } else if (uVar == null || uVar.f42745c.j() <= uVar.f42746d.j() || uVar.j() <= dVar2.j()) {
                if (size >= f42743h[Math.max(dVar.j(), dVar2.j()) + 1]) {
                    return new u(dVar, dVar2);
                }
                return new b().b(dVar, dVar2);
            } else {
                dVar2 = new u(uVar.f42745c, new u(uVar.f42746d, dVar2));
            }
        }
        return dVar2;
    }

    private static p E(d dVar, d dVar2) {
        int size = dVar.size();
        int size2 = dVar2.size();
        byte[] bArr = new byte[(size + size2)];
        dVar.h(bArr, 0, 0, size);
        dVar2.h(bArr, 0, size, size2);
        return new p(bArr);
    }

    private boolean F(d dVar) {
        boolean z10;
        c cVar = new c(this);
        p pVar = (p) cVar.next();
        c cVar2 = new c(dVar);
        p pVar2 = (p) cVar2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int size = pVar.size() - i10;
            int size2 = pVar2.size() - i11;
            int min = Math.min(size, size2);
            if (i10 == 0) {
                z10 = pVar.B(pVar2, i11, min);
            } else {
                z10 = pVar2.B(pVar, i10, min);
            }
            if (!z10) {
                return false;
            }
            i12 += min;
            int i13 = this.f42744b;
            if (i12 < i13) {
                if (min == size) {
                    pVar = (p) cVar.next();
                    i10 = 0;
                } else {
                    i10 += min;
                }
                if (min == size2) {
                    pVar2 = (p) cVar2.next();
                    i11 = 0;
                } else {
                    i11 += min;
                }
            } else if (i12 == i13) {
                return true;
            } else {
                throw new IllegalStateException();
            }
        }
    }

    public boolean equals(Object obj) {
        int t10;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f42744b != dVar.size()) {
            return false;
        }
        if (this.f42744b == 0) {
            return true;
        }
        if (this.f42749g == 0 || (t10 = dVar.t()) == 0 || this.f42749g == t10) {
            return F(dVar);
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f42749g;
        if (i10 == 0) {
            int i11 = this.f42744b;
            i10 = r(i11, 0, i11);
            if (i10 == 0) {
                i10 = 1;
            }
            this.f42749g = i10;
        }
        return i10;
    }

    /* access modifiers changed from: protected */
    public void i(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.f42747e;
        if (i13 <= i14) {
            this.f42745c.i(bArr, i10, i11, i12);
        } else if (i10 >= i14) {
            this.f42746d.i(bArr, i10 - i14, i11, i12);
        } else {
            int i15 = i14 - i10;
            this.f42745c.i(bArr, i10, i11, i15);
            this.f42746d.i(bArr, 0, i11 + i15, i12 - i15);
        }
    }

    /* access modifiers changed from: protected */
    public int j() {
        return this.f42748f;
    }

    /* access modifiers changed from: protected */
    public boolean k() {
        return this.f42744b >= f42743h[this.f42748f];
    }

    public boolean l() {
        int s10 = this.f42745c.s(0, 0, this.f42747e);
        d dVar = this.f42746d;
        if (dVar.s(s10, 0, dVar.size()) == 0) {
            return true;
        }
        return false;
    }

    /* renamed from: n */
    public d.a iterator() {
        return new d();
    }

    public e o() {
        return e.g(new e());
    }

    /* access modifiers changed from: protected */
    public int r(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f42747e;
        if (i13 <= i14) {
            return this.f42745c.r(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f42746d.r(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f42746d.r(this.f42745c.r(i10, i11, i15), 0, i12 - i15);
    }

    /* access modifiers changed from: protected */
    public int s(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f42747e;
        if (i13 <= i14) {
            return this.f42745c.s(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f42746d.s(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f42746d.s(this.f42745c.s(i10, i11, i15), 0, i12 - i15);
    }

    public int size() {
        return this.f42744b;
    }

    /* access modifiers changed from: protected */
    public int t() {
        return this.f42749g;
    }

    public String v(String str) throws UnsupportedEncodingException {
        return new String(u(), str);
    }

    /* access modifiers changed from: package-private */
    public void y(OutputStream outputStream, int i10, int i11) throws IOException {
        int i12 = i10 + i11;
        int i13 = this.f42747e;
        if (i12 <= i13) {
            this.f42745c.y(outputStream, i10, i11);
        } else if (i10 >= i13) {
            this.f42746d.y(outputStream, i10 - i13, i11);
        } else {
            int i14 = i13 - i10;
            this.f42745c.y(outputStream, i10, i14);
            this.f42746d.y(outputStream, 0, i11 - i14);
        }
    }

    private u(d dVar, d dVar2) {
        this.f42749g = 0;
        this.f42745c = dVar;
        this.f42746d = dVar2;
        int size = dVar.size();
        this.f42747e = size;
        this.f42744b = size + dVar2.size();
        this.f42748f = Math.max(dVar.j(), dVar2.j()) + 1;
    }

    private class e extends InputStream {

        /* renamed from: a  reason: collision with root package name */
        private c f42757a;

        /* renamed from: b  reason: collision with root package name */
        private p f42758b;

        /* renamed from: c  reason: collision with root package name */
        private int f42759c;

        /* renamed from: d  reason: collision with root package name */
        private int f42760d;

        /* renamed from: e  reason: collision with root package name */
        private int f42761e;

        /* renamed from: f  reason: collision with root package name */
        private int f42762f;

        public e() {
            b();
        }

        private void a() {
            int i10;
            if (this.f42758b != null && this.f42760d == (i10 = this.f42759c)) {
                this.f42761e += i10;
                this.f42760d = 0;
                if (this.f42757a.hasNext()) {
                    p c10 = this.f42757a.next();
                    this.f42758b = c10;
                    this.f42759c = c10.size();
                    return;
                }
                this.f42758b = null;
                this.f42759c = 0;
            }
        }

        private void b() {
            c cVar = new c(u.this);
            this.f42757a = cVar;
            p c10 = cVar.next();
            this.f42758b = c10;
            this.f42759c = c10.size();
            this.f42760d = 0;
            this.f42761e = 0;
        }

        private int d(byte[] bArr, int i10, int i11) {
            int i12 = i11;
            while (true) {
                if (i12 <= 0) {
                    break;
                }
                a();
                if (this.f42758b != null) {
                    int min = Math.min(this.f42759c - this.f42760d, i12);
                    if (bArr != null) {
                        this.f42758b.h(bArr, this.f42760d, i10, min);
                        i10 += min;
                    }
                    this.f42760d += min;
                    i12 -= min;
                } else if (i12 == i11) {
                    return -1;
                }
            }
            return i11 - i12;
        }

        public int available() throws IOException {
            return u.this.size() - (this.f42761e + this.f42760d);
        }

        public void mark(int i10) {
            this.f42762f = this.f42761e + this.f42760d;
        }

        public boolean markSupported() {
            return true;
        }

        public int read(byte[] bArr, int i10, int i11) {
            bArr.getClass();
            if (i10 >= 0 && i11 >= 0 && i11 <= bArr.length - i10) {
                return d(bArr, i10, i11);
            }
            throw new IndexOutOfBoundsException();
        }

        public synchronized void reset() {
            b();
            d((byte[]) null, 0, this.f42762f);
        }

        public long skip(long j10) {
            if (j10 >= 0) {
                if (j10 > 2147483647L) {
                    j10 = 2147483647L;
                }
                return (long) d((byte[]) null, 0, (int) j10);
            }
            throw new IndexOutOfBoundsException();
        }

        public int read() throws IOException {
            a();
            p pVar = this.f42758b;
            if (pVar == null) {
                return -1;
            }
            int i10 = this.f42760d;
            this.f42760d = i10 + 1;
            return pVar.z(i10) & UnsignedBytes.MAX_VALUE;
        }
    }
}
