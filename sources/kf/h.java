package kf;

import jf.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class h extends a {

    /* renamed from: b  reason: collision with root package name */
    private final String f39031b;

    /* renamed from: c  reason: collision with root package name */
    private final String f39032c;

    /* renamed from: d  reason: collision with root package name */
    private final String f39033d;

    public h(String str, String str2, String str3) {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
        this.f39031b = str;
        this.f39032c = str2;
        this.f39033d = str3;
    }

    public boolean b(@NotNull a aVar) {
        return aVar.g(this.f39031b, this.f39032c, this.f39033d);
    }
}
