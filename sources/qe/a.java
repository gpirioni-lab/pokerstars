package qe;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ne.b;
import org.jetbrains.annotations.NotNull;

public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<b> f27749a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f27750b;

    public a(@NotNull List<b> list, @NotNull String str) {
        this.f27749a = list;
        this.f27750b = str;
    }

    @NotNull
    public final String a() {
        return this.f27750b;
    }

    @NotNull
    public final List<b> b() {
        return this.f27749a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f27749a, aVar.f27749a) && Intrinsics.a(this.f27750b, aVar.f27750b);
    }

    public int hashCode() {
        return (this.f27749a.hashCode() * 31) + this.f27750b.hashCode();
    }

    @NotNull
    public String toString() {
        List<b> list = this.f27749a;
        String str = this.f27750b;
        return "Address(suggestedAddresses=" + list + ", enteredAddress=" + str + ")";
    }
}
