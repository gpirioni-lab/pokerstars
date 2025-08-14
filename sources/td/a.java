package td;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f28390a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f28391b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f28392c;

    public a(boolean z10, boolean z11, @NotNull String str) {
        this.f28390a = z10;
        this.f28391b = z11;
        this.f28392c = str;
    }

    @NotNull
    public final Map<String, Object> a() {
        return n0.l(y.a(FirebaseAnalytics.Param.SUCCESS, Boolean.valueOf(this.f28390a)), y.a("changed", Boolean.valueOf(this.f28391b)), y.a("kind", this.f28392c));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f28390a == aVar.f28390a && this.f28391b == aVar.f28391b && Intrinsics.a(this.f28392c, aVar.f28392c);
    }

    public int hashCode() {
        boolean z10 = this.f28390a;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.f28391b;
        if (!z12) {
            z11 = z12;
        }
        return ((i10 + (z11 ? 1 : 0)) * 31) + this.f28392c.hashCode();
    }

    @NotNull
    public String toString() {
        boolean z10 = this.f28390a;
        boolean z11 = this.f28391b;
        String str = this.f28392c;
        return "MfACMSPayload(success=" + z10 + ", changed=" + z11 + ", kind=" + str + ")";
    }
}
