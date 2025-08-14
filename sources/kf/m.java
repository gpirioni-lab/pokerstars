package kf;

import com.pokerstars.mpsrv.PYRLoginAction;
import jf.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class m extends a {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f39038b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f39039c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final PYRLoginAction f39040d;

    public m(@NotNull String str, @NotNull String str2, @NotNull PYRLoginAction pYRLoginAction) {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
        this.f39038b = str;
        this.f39039c = str2;
        this.f39040d = pYRLoginAction;
    }

    public boolean b(@NotNull a aVar) {
        return aVar.s(this.f39038b, this.f39039c, this.f39040d);
    }
}
