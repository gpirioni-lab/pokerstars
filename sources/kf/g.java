package kf;

import androidx.annotation.RequiresApi;
import jf.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class g extends a {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f39030b;

    public g(@NotNull String str) {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
        this.f39030b = str;
    }

    @RequiresApi
    public boolean b(@NotNull a aVar) {
        return aVar.i(this.f39030b);
    }
}
