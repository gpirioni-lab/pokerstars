package ao;

import kotlin.Metadata;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.jetbrains.annotations.NotNull;
import sk.a0;
import sk.c0;
import sk.e0;
import sk.h0;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0006H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\nH\u0016R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lao/r;", "Lao/k;", "", "v", "", "h", "", "i", "", "d", "", "k", "", "c", "Z", "forceQuoting", "Lao/p0;", "writer", "<init>", "(Lao/p0;Z)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public final class r extends k {

    /* renamed from: c  reason: collision with root package name */
    private final boolean f41231c;

    public r(@NotNull p0 p0Var, boolean z10) {
        super(p0Var);
        this.f41231c = z10;
    }

    public void d(byte b10) {
        boolean z10 = this.f41231c;
        String l10 = a0.l(a0.c(b10));
        if (z10) {
            m(l10);
        } else {
            j(l10);
        }
    }

    public void h(int i10) {
        boolean z10 = this.f41231c;
        int c10 = c0.c(i10);
        if (z10) {
            m(Long.toString(((long) c10) & BodyPartID.bodyIdMax, 10));
        } else {
            j(Long.toString(((long) c10) & BodyPartID.bodyIdMax, 10));
        }
    }

    public void i(long j10) {
        boolean z10 = this.f41231c;
        long c10 = e0.c(j10);
        if (z10) {
            m(q.a(c10, 10));
        } else {
            j(p.a(c10, 10));
        }
    }

    public void k(short s10) {
        boolean z10 = this.f41231c;
        String l10 = h0.l(h0.c(s10));
        if (z10) {
            m(l10);
        } else {
            j(l10);
        }
    }
}
