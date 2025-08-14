package androidx.privacysandbox.ads.adservices.topics;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<e> f6098a;

    public c(@NotNull List<e> list) {
        this.f6098a = list;
    }

    @NotNull
    public final List<e> a() {
        return this.f6098a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f6098a.size() != cVar.f6098a.size()) {
            return false;
        }
        return Intrinsics.a(new HashSet(this.f6098a), new HashSet(cVar.f6098a));
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.f6098a});
    }

    @NotNull
    public String toString() {
        return "Topics=" + this.f6098a;
    }
}
