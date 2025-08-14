package i5;

import b5.g;
import b5.s;
import b5.v;
import b5.w;
import kotlin.Metadata;
import l5.a;
import ln.j0;
import on.f;
import on.h;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J4\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Li5/d;", "Li5/a;", "Lb5/s$a;", "D", "Lb5/f;", "request", "Li5/b;", "chain", "Lon/f;", "Lb5/g;", "a", "Ll5/a;", "Ll5/a;", "networkTransport", "b", "subscriptionNetworkTransport", "Lln/j0;", "c", "Lln/j0;", "dispatcher", "<init>", "(Ll5/a;Ll5/a;Lln/j0;)V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class d implements a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a f11682a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f11683b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final j0 f11684c;

    public d(@NotNull a aVar, @NotNull a aVar2, @NotNull j0 j0Var) {
        this.f11682a = aVar;
        this.f11683b = aVar2;
        this.f11684c = j0Var;
    }

    @NotNull
    public <D extends s.a> f<g<D>> a(@NotNull b5.f<D> fVar, @NotNull b bVar) {
        f<g<D>> fVar2;
        s<D> f10 = fVar.f();
        if (f10 instanceof v) {
            fVar2 = this.f11682a.a(fVar);
        } else if (f10 instanceof w) {
            fVar2 = this.f11683b.a(fVar);
        } else {
            throw new IllegalStateException("".toString());
        }
        return h.C(fVar2, this.f11684c);
    }
}
