package hl;

import java.util.NoSuchElementException;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;

public final class b extends o {

    /* renamed from: a  reason: collision with root package name */
    private final int f38711a;

    /* renamed from: b  reason: collision with root package name */
    private final int f38712b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f38713c;

    /* renamed from: d  reason: collision with root package name */
    private int f38714d;

    public b(char c10, char c11, int i10) {
        this.f38711a = i10;
        this.f38712b = c11;
        boolean z10 = true;
        if (i10 <= 0 ? Intrinsics.b(c10, c11) < 0 : Intrinsics.b(c10, c11) > 0) {
            z10 = false;
        }
        this.f38713c = z10;
        this.f38714d = !z10 ? c11 : c10;
    }

    public char b() {
        int i10 = this.f38714d;
        if (i10 != this.f38712b) {
            this.f38714d = this.f38711a + i10;
        } else if (this.f38713c) {
            this.f38713c = false;
        } else {
            throw new NoSuchElementException();
        }
        return (char) i10;
    }

    public boolean hasNext() {
        return this.f38713c;
    }
}
