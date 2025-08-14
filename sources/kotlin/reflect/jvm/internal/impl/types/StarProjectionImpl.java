package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.checker.g;
import org.jetbrains.annotations.NotNull;
import pl.f1;
import sk.m;
import sk.q;

public final class StarProjectionImpl extends k1 {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final f1 f42927a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final m f42928b = o.b(q.PUBLICATION, new StarProjectionImpl$_type$2(this));

    public StarProjectionImpl(@NotNull f1 f1Var) {
        this.f42927a = f1Var;
    }

    private final g0 d() {
        return (g0) this.f42928b.getValue();
    }

    public boolean a() {
        return true;
    }

    @NotNull
    public v1 b() {
        return v1.OUT_VARIANCE;
    }

    @NotNull
    public g0 getType() {
        return d();
    }

    @NotNull
    public j1 m(@NotNull g gVar) {
        return this;
    }
}
