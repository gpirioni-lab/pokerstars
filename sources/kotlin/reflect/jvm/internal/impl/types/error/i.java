package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import ml.e;
import ml.h;
import org.jetbrains.annotations.NotNull;

public final class i implements f1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final j f43017a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String[] f43018b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f43019c;

    public i(@NotNull j jVar, @NotNull String... strArr) {
        this.f43017a = jVar;
        this.f43018b = strArr;
        String debugText = b.ERROR_TYPE.getDebugText();
        String debugMessage = jVar.getDebugMessage();
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
        this.f43019c = String.format(debugText, Arrays.copyOf(new Object[]{String.format(debugMessage, Arrays.copyOf(copyOf, copyOf.length))}, 1));
    }

    @NotNull
    public final j b() {
        return this.f43017a;
    }

    @NotNull
    public final String c(int i10) {
        return this.f43018b[i10];
    }

    @NotNull
    public List<pl.f1> getParameters() {
        return r.j();
    }

    @NotNull
    public Collection<g0> i() {
        return r.j();
    }

    @NotNull
    public h l() {
        return e.f43866h.a();
    }

    @NotNull
    public f1 m(@NotNull g gVar) {
        return this;
    }

    @NotNull
    public pl.h n() {
        return k.f43020a.h();
    }

    public boolean o() {
        return false;
    }

    @NotNull
    public String toString() {
        return this.f43019c;
    }
}
