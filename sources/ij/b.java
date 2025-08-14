package ij;

import java.util.Arrays;
import java.util.Iterator;

public class b implements Iterable<a>, Cloneable {

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f38762d = new String[0];
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public int f38763a = 0;

    /* renamed from: b  reason: collision with root package name */
    String[] f38764b;

    /* renamed from: c  reason: collision with root package name */
    String[] f38765c;

    class a implements Iterator<a> {

        /* renamed from: a  reason: collision with root package name */
        int f38766a = 0;

        a() {
        }

        /* renamed from: a */
        public a next() {
            b bVar = b.this;
            String[] strArr = bVar.f38765c;
            int i10 = this.f38766a;
            String str = strArr[i10];
            String str2 = bVar.f38764b[i10];
            if (str == null) {
                str = "";
            }
            a aVar = new a(str2, str, bVar);
            this.f38766a++;
            return aVar;
        }

        public boolean hasNext() {
            return this.f38766a < b.this.f38763a;
        }

        public void remove() {
            b bVar = b.this;
            int i10 = this.f38766a - 1;
            this.f38766a = i10;
            bVar.o(i10);
        }
    }

    public b() {
        String[] strArr = f38762d;
        this.f38764b = strArr;
        this.f38765c = strArr;
    }

    private void e(String str, String str2) {
        f(this.f38763a + 1);
        String[] strArr = this.f38764b;
        int i10 = this.f38763a;
        strArr[i10] = str;
        this.f38765c[i10] = str2;
        this.f38763a = i10 + 1;
    }

    private void f(int i10) {
        boolean z10;
        if (i10 >= this.f38763a) {
            z10 = true;
        } else {
            z10 = false;
        }
        hj.b.d(z10);
        String[] strArr = this.f38764b;
        int length = strArr.length;
        if (length < i10) {
            int i11 = 4;
            if (length >= 4) {
                i11 = this.f38763a * 2;
            }
            if (i10 <= i11) {
                i10 = i11;
            }
            this.f38764b = j(strArr, i10);
            this.f38765c = j(this.f38765c, i10);
        }
    }

    static String h(String str) {
        return str == null ? "" : str;
    }

    private static String[] j(String[] strArr, int i10) {
        String[] strArr2 = new String[i10];
        System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i10));
        return strArr2;
    }

    /* access modifiers changed from: private */
    public void o(int i10) {
        boolean z10;
        if (i10 >= this.f38763a) {
            z10 = true;
        } else {
            z10 = false;
        }
        hj.b.b(z10);
        int i11 = (this.f38763a - i10) - 1;
        if (i11 > 0) {
            String[] strArr = this.f38764b;
            int i12 = i10 + 1;
            System.arraycopy(strArr, i12, strArr, i10, i11);
            String[] strArr2 = this.f38765c;
            System.arraycopy(strArr2, i12, strArr2, i10, i11);
        }
        int i13 = this.f38763a - 1;
        this.f38763a = i13;
        this.f38764b[i13] = null;
        this.f38765c[i13] = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f38763a == bVar.f38763a && Arrays.equals(this.f38764b, bVar.f38764b)) {
            return Arrays.equals(this.f38765c, bVar.f38765c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f38763a * 31) + Arrays.hashCode(this.f38764b)) * 31) + Arrays.hashCode(this.f38765c);
    }

    /* renamed from: i */
    public b clone() {
        try {
            b bVar = (b) super.clone();
            bVar.f38763a = this.f38763a;
            this.f38764b = j(this.f38764b, this.f38763a);
            this.f38765c = j(this.f38765c, this.f38763a);
            return bVar;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public Iterator<a> iterator() {
        return new a();
    }

    public String k(String str) {
        int l10 = l(str);
        if (l10 == -1) {
            return "";
        }
        return h(this.f38765c[l10]);
    }

    /* access modifiers changed from: package-private */
    public int l(String str) {
        hj.b.f(str);
        for (int i10 = 0; i10 < this.f38763a; i10++) {
            if (str.equals(this.f38764b[i10])) {
                return i10;
            }
        }
        return -1;
    }

    public b n(String str, String str2) {
        int l10 = l(str);
        if (l10 != -1) {
            this.f38765c[l10] = str2;
        } else {
            e(str, str2);
        }
        return this;
    }

    public int size() {
        return this.f38763a;
    }
}
