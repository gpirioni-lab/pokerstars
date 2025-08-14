package m5;

import c5.h;
import c5.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lm5/b;", "Lm5/f;", "Lc5/h;", "request", "Lc5/j;", "a", "(Lc5/h;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "Lm5/e;", "Ljava/util/List;", "interceptors", "", "b", "I", "index", "<init>", "(Ljava/util/List;I)V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class b implements f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<e> f12365a;

    /* renamed from: b  reason: collision with root package name */
    private final int f12366b;

    public b(@NotNull List<? extends e> list, int i10) {
        this.f12365a = list;
        this.f12366b = i10;
    }

    public Object a(@NotNull h hVar, @NotNull d<? super j> dVar) {
        boolean z10;
        if (this.f12366b < this.f12365a.size()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return this.f12365a.get(this.f12366b).a(hVar, new b(this.f12365a, this.f12366b + 1), dVar);
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
