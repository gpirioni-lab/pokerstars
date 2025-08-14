package androidx.privacysandbox.ads.adservices.topics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f6094a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f6095b;

    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private String f6096a = "";

        /* renamed from: b  reason: collision with root package name */
        private boolean f6097b = true;

        @NotNull
        public final b a() {
            boolean z10;
            if (this.f6096a.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return new b(this.f6096a, this.f6097b);
            }
            throw new IllegalStateException("adsSdkName must be set".toString());
        }

        @NotNull
        public final a b(@NotNull String str) {
            this.f6096a = str;
            return this;
        }

        @NotNull
        public final a c(boolean z10) {
            this.f6097b = z10;
            return this;
        }
    }

    public b() {
        this((String) null, false, 3, (DefaultConstructorMarker) null);
    }

    public b(@NotNull String str, boolean z10) {
        this.f6094a = str;
        this.f6095b = z10;
    }

    @NotNull
    public final String a() {
        return this.f6094a;
    }

    public final boolean b() {
        return this.f6095b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!Intrinsics.a(this.f6094a, bVar.f6094a) || this.f6095b != bVar.f6095b) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.f6094a.hashCode() * 31) + a.a(this.f6095b);
    }

    @NotNull
    public String toString() {
        return "GetTopicsRequest: adsSdkName=" + this.f6094a + ", shouldRecordObservation=" + this.f6095b;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? false : z10);
    }
}
