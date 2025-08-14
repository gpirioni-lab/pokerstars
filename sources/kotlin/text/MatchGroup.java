package kotlin.text;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

public final class MatchGroup {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f43353a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final IntRange f43354b;

    public MatchGroup(@NotNull String str, @NotNull IntRange intRange) {
        this.f43353a = str;
        this.f43354b = intRange;
    }

    @NotNull
    public final String a() {
        return this.f43353a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchGroup)) {
            return false;
        }
        MatchGroup matchGroup = (MatchGroup) obj;
        return Intrinsics.a(this.f43353a, matchGroup.f43353a) && Intrinsics.a(this.f43354b, matchGroup.f43354b);
    }

    public int hashCode() {
        return (this.f43353a.hashCode() * 31) + this.f43354b.hashCode();
    }

    @NotNull
    public String toString() {
        return "MatchGroup(value=" + this.f43353a + ", range=" + this.f43354b + ')';
    }
}
