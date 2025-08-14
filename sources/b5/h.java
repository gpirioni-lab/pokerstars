package b5;

import b5.o;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0010\u001a\u00020\u0001\u0012\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J*\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00028\u00002\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u000e\u001a\u00020\u00012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016R\u0014\u0010\u0010\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lb5/h;", "Lb5/o;", "Lb5/o$c;", "E", "Lb5/o$d;", "key", "a", "(Lb5/o$d;)Lb5/o$c;", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "c", "Lb5/o;", "left", "d", "Lb5/o$c;", "element", "<init>", "(Lb5/o;Lb5/o$c;)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class h implements o {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final o f8093c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final o.c f8094d;

    public h(@NotNull o oVar, @NotNull o.c cVar) {
        this.f8093c = oVar;
        this.f8094d = cVar;
    }

    public <E extends o.c> E a(@NotNull o.d<E> dVar) {
        h hVar = this;
        while (true) {
            E a10 = hVar.f8094d.a(dVar);
            if (a10 != null) {
                return a10;
            }
            o oVar = hVar.f8093c;
            if (!(oVar instanceof h)) {
                return oVar.a(dVar);
            }
            hVar = (h) oVar;
        }
    }

    @NotNull
    public o b(@NotNull o oVar) {
        return o.b.a(this, oVar);
    }

    @NotNull
    public o c(@NotNull o.d<?> dVar) {
        if (this.f8094d.a(dVar) != null) {
            return this.f8093c;
        }
        o c10 = this.f8093c.c(dVar);
        if (c10 == this.f8093c) {
            return this;
        }
        if (c10 == k.f8106c) {
            return this.f8094d;
        }
        return new h(c10, this.f8094d);
    }

    public <R> R fold(R r10, @NotNull Function2<? super R, ? super o.c, ? extends R> function2) {
        return function2.invoke(this.f8093c.fold(r10, function2), this.f8094d);
    }
}
