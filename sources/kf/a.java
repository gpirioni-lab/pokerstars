package kf;

import jf.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    private final a.C0674a f39028a;

    public a() {
        this((a.C0674a) null, 1, (DefaultConstructorMarker) null);
    }

    public a(a.C0674a aVar) {
        this.f39028a = aVar;
    }

    public boolean a(@NotNull jf.a aVar) {
        return false;
    }

    public abstract boolean b(@NotNull jf.a aVar);

    public final a.C0674a c() {
        return this.f39028a;
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(a.C0674a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : aVar);
    }
}
