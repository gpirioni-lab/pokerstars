package hl;

import java.util.NoSuchElementException;
import kotlin.collections.h0;

public final class g extends h0 {

    /* renamed from: a  reason: collision with root package name */
    private final int f38719a;

    /* renamed from: b  reason: collision with root package name */
    private final int f38720b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f38721c;

    /* renamed from: d  reason: collision with root package name */
    private int f38722d;

    public g(int i10, int i11, int i12) {
        this.f38719a = i12;
        this.f38720b = i11;
        boolean z10 = true;
        if (i12 <= 0 ? i10 < i11 : i10 > i11) {
            z10 = false;
        }
        this.f38721c = z10;
        this.f38722d = !z10 ? i11 : i10;
    }

    public boolean hasNext() {
        return this.f38721c;
    }

    public int nextInt() {
        int i10 = this.f38722d;
        if (i10 != this.f38720b) {
            this.f38722d = this.f38719a + i10;
        } else if (this.f38721c) {
            this.f38721c = false;
        } else {
            throw new NoSuchElementException();
        }
        return i10;
    }
}
