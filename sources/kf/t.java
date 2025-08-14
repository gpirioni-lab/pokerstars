package kf;

import jf.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class t extends a {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f39042b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f39043c;

    public t(@NotNull String str, @NotNull String str2) {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
        this.f39042b = str;
        this.f39043c = str2;
    }

    public boolean b(@NotNull a aVar) {
        return aVar.z(this.f39042b, this.f39043c);
    }
}
