package kf;

import java.util.ArrayList;
import jf.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class w extends a {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f39044b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f39045c;

    /* renamed from: d  reason: collision with root package name */
    private final String f39046d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final ArrayList<String> f39047e;

    public w(@NotNull String str, @NotNull String str2, String str3, @NotNull ArrayList<String> arrayList) {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
        this.f39044b = str;
        this.f39045c = str2;
        this.f39046d = str3;
        this.f39047e = arrayList;
    }

    public boolean b(@NotNull a aVar) {
        return aVar.F(this.f39044b, this.f39045c, this.f39046d, this.f39047e);
    }
}
