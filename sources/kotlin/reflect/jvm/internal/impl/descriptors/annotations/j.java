package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import ml.h;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import rm.g;
import sk.m;
import sk.q;

public final class j implements c {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final h f42651a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final c f42652b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<f, g<?>> f42653c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final m f42654d = o.b(q.PUBLICATION, new a(this));

    static final class a extends t implements Function0<o0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j f42655l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(j jVar) {
            super(0);
            this.f42655l = jVar;
        }

        @NotNull
        /* renamed from: b */
        public final o0 invoke() {
            return this.f42655l.f42651a.o(this.f42655l.f()).n();
        }
    }

    public j(@NotNull h hVar, @NotNull c cVar, @NotNull Map<f, ? extends g<?>> map) {
        this.f42651a = hVar;
        this.f42652b = cVar;
        this.f42653c = map;
    }

    @NotNull
    public Map<f, g<?>> a() {
        return this.f42653c;
    }

    @NotNull
    public c f() {
        return this.f42652b;
    }

    @NotNull
    public a1 getSource() {
        return a1.f45488a;
    }

    @NotNull
    public g0 getType() {
        return (g0) this.f42654d.getValue();
    }
}
