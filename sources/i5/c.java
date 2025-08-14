package i5;

import b5.g;
import b5.s;
import java.util.List;
import kotlin.Metadata;
import on.f;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J,\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Li5/c;", "Li5/b;", "Lb5/s$a;", "D", "Lb5/f;", "request", "Lon/f;", "Lb5/g;", "a", "", "Li5/a;", "Ljava/util/List;", "interceptors", "", "b", "I", "index", "<init>", "(Ljava/util/List;I)V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class c implements b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<a> f11680a;

    /* renamed from: b  reason: collision with root package name */
    private final int f11681b;

    public c(@NotNull List<? extends a> list, int i10) {
        this.f11680a = list;
        this.f11681b = i10;
    }

    @NotNull
    public <D extends s.a> f<g<D>> a(@NotNull b5.f<D> fVar) {
        boolean z10;
        if (this.f11681b < this.f11680a.size()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return this.f11680a.get(this.f11681b).a(fVar, new c(this.f11680a, this.f11681b + 1));
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
