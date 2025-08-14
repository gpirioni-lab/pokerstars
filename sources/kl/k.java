package kl;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class k implements e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final k f42478a = new k();

    private k() {
    }

    public /* bridge */ /* synthetic */ Member a() {
        return (Member) c();
    }

    @NotNull
    public List<Type> b() {
        return r.j();
    }

    public Void c() {
        return null;
    }

    public Object call(@NotNull Object[] objArr) {
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }

    @NotNull
    public Type getReturnType() {
        return Void.TYPE;
    }
}
