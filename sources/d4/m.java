package d4;

import d4.o;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import x3.c;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Ld4/m;", "", "Ld4/l;", "key", "Ld4/o$a;", "a", "Lx3/c;", "Lx3/c;", "referenceCounter", "Ld4/t;", "b", "Ld4/t;", "strongMemoryCache", "Ld4/x;", "c", "Ld4/x;", "weakMemoryCache", "<init>", "(Lx3/c;Ld4/t;Ld4/x;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class m {

    /* renamed from: a  reason: collision with root package name */
    private final c f10907a;

    /* renamed from: b  reason: collision with root package name */
    private final t f10908b;

    /* renamed from: c  reason: collision with root package name */
    private final x f10909c;

    public m(@NotNull c cVar, @NotNull t tVar, @NotNull x xVar) {
        this.f10907a = cVar;
        this.f10908b = tVar;
        this.f10909c = xVar;
    }

    public final o.a a(l lVar) {
        if (lVar == null) {
            return null;
        }
        o.a b10 = this.f10908b.b(lVar);
        if (b10 == null) {
            b10 = this.f10909c.b(lVar);
        }
        if (b10 != null) {
            this.f10907a.c(b10.b());
        }
        return b10;
    }
}
