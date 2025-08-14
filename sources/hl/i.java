package hl;

import java.util.NoSuchElementException;
import kotlin.collections.i0;

public final class i extends i0 {

    /* renamed from: a  reason: collision with root package name */
    private final long f38727a;

    /* renamed from: b  reason: collision with root package name */
    private final long f38728b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f38729c;

    /* renamed from: d  reason: collision with root package name */
    private long f38730d;

    public i(long j10, long j11, long j12) {
        this.f38727a = j12;
        this.f38728b = j11;
        boolean z10 = true;
        int i10 = (j12 > 0 ? 1 : (j12 == 0 ? 0 : -1));
        int i11 = (j10 > j11 ? 1 : (j10 == j11 ? 0 : -1));
        if (i10 <= 0 ? i11 < 0 : i11 > 0) {
            z10 = false;
        }
        this.f38729c = z10;
        this.f38730d = !z10 ? j11 : j10;
    }

    public boolean hasNext() {
        return this.f38729c;
    }

    public long nextLong() {
        long j10 = this.f38730d;
        if (j10 != this.f38728b) {
            this.f38730d = this.f38727a + j10;
        } else if (this.f38729c) {
            this.f38729c = false;
        } else {
            throw new NoSuchElementException();
        }
        return j10;
    }
}
