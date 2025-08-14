package pl;

import dn.k;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nm.f;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class z<Type extends k> extends h1<Type> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f f45563a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Type f45564b;

    public z(@NotNull f fVar, @NotNull Type type) {
        super((DefaultConstructorMarker) null);
        this.f45563a = fVar;
        this.f45564b = type;
    }

    @NotNull
    public List<Pair<f, Type>> a() {
        return q.e(y.a(this.f45563a, this.f45564b));
    }

    @NotNull
    public final f c() {
        return this.f45563a;
    }

    @NotNull
    public final Type d() {
        return this.f45564b;
    }

    @NotNull
    public String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f45563a + ", underlyingType=" + this.f45564b + ')';
    }
}
