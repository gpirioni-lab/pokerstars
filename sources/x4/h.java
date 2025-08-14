package x4;

import androidx.core.os.q;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private final String[] f16141a = new String[5];

    /* renamed from: b  reason: collision with root package name */
    private final long[] f16142b = new long[5];

    /* renamed from: c  reason: collision with root package name */
    private int f16143c = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f16144d = 0;

    public void a(String str) {
        int i10 = this.f16143c;
        if (i10 == 5) {
            this.f16144d++;
            return;
        }
        this.f16141a[i10] = str;
        this.f16142b[i10] = System.nanoTime();
        q.a(str);
        this.f16143c++;
    }

    public float b(String str) {
        int i10 = this.f16144d;
        if (i10 > 0) {
            this.f16144d = i10 - 1;
            return 0.0f;
        }
        int i11 = this.f16143c - 1;
        this.f16143c = i11;
        if (i11 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        } else if (str.equals(this.f16141a[i11])) {
            q.b();
            return ((float) (System.nanoTime() - this.f16142b[this.f16143c])) / 1000000.0f;
        } else {
            throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + this.f16141a[this.f16143c] + ".");
        }
    }
}
