package kf;

import com.pokerstars.mpsrv.VectorLimitInfo;
import jf.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class l extends a {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f39035b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f39036c;

    /* renamed from: d  reason: collision with root package name */
    private final VectorLimitInfo f39037d;

    public l(@NotNull String str, @NotNull String str2, VectorLimitInfo vectorLimitInfo) {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
        this.f39035b = str;
        this.f39036c = str2;
        this.f39037d = vectorLimitInfo;
    }

    public boolean a(@NotNull a aVar) {
        return true;
    }

    public boolean b(@NotNull a aVar) {
        return aVar.B(this.f39035b, this.f39036c, this.f39037d);
    }
}
