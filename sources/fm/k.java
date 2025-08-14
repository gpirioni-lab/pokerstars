package fm;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final q f41569a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<q> f41570b;

    public k() {
        this((q) null, (List) null, 3, (DefaultConstructorMarker) null);
    }

    public k(q qVar, @NotNull List<q> list) {
        this.f41569a = qVar;
        this.f41570b = list;
    }

    @NotNull
    public final List<q> a() {
        return this.f41570b;
    }

    public final q b() {
        return this.f41569a;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(q qVar, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : qVar, (i10 & 2) != 0 ? r.j() : list);
    }
}
