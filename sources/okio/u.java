package okio;

import org.jetbrains.annotations.NotNull;

public final class u implements c0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g f44258a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final e f44259b;

    /* renamed from: c  reason: collision with root package name */
    private x f44260c;

    /* renamed from: d  reason: collision with root package name */
    private int f44261d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f44262e;

    /* renamed from: f  reason: collision with root package name */
    private long f44263f;

    public u(@NotNull g gVar) {
        int i10;
        this.f44258a = gVar;
        e c10 = gVar.c();
        this.f44259b = c10;
        x xVar = c10.f44221a;
        this.f44260c = xVar;
        if (xVar != null) {
            i10 = xVar.f44273b;
        } else {
            i10 = -1;
        }
        this.f44261d = i10;
    }

    public void close() {
        this.f44262e = true;
    }

    public long read(@NotNull e eVar, long j10) {
        boolean z10;
        x xVar;
        x xVar2;
        boolean z11 = false;
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        } else if (!this.f44262e) {
            x xVar3 = this.f44260c;
            if (xVar3 == null || (xVar3 == (xVar2 = this.f44259b.f44221a) && this.f44261d == xVar2.f44273b)) {
                z11 = true;
            }
            if (!z11) {
                throw new IllegalStateException("Peek source is invalid because upstream source was used".toString());
            } else if (i10 == 0) {
                return 0;
            } else {
                if (!this.f44258a.request(this.f44263f + 1)) {
                    return -1;
                }
                if (this.f44260c == null && (xVar = this.f44259b.f44221a) != null) {
                    this.f44260c = xVar;
                    this.f44261d = xVar.f44273b;
                }
                long min = Math.min(j10, this.f44259b.size() - this.f44263f);
                this.f44259b.u(eVar, this.f44263f, min);
                this.f44263f += min;
                return min;
            }
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    @NotNull
    public d0 timeout() {
        return this.f44258a.timeout();
    }
}
