package pl;

import dn.k;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nm.f;
import org.jetbrains.annotations.NotNull;

public final class i0<Type extends k> extends h1<Type> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<Pair<f, Type>> f45499a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<f, Type> f45500b;

    public i0(@NotNull List<? extends Pair<f, ? extends Type>> list) {
        super((DefaultConstructorMarker) null);
        boolean z10;
        this.f45499a = list;
        Map<f, Type> t10 = n0.t(a());
        if (t10.size() == a().size()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f45500b = t10;
            return;
        }
        throw new IllegalArgumentException("Some properties have the same names".toString());
    }

    @NotNull
    public List<Pair<f, Type>> a() {
        return this.f45499a;
    }

    @NotNull
    public String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + a() + ')';
    }
}
