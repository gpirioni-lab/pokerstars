package vf;

import com.pokerstars.mppoker.ListProvider;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class n {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ListProvider.ItemListInfo f40290a;

    public n(@NotNull ListProvider.ItemListInfo itemListInfo) {
        this.f40290a = itemListInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && Intrinsics.a(this.f40290a, ((n) obj).f40290a);
    }

    public int hashCode() {
        return this.f40290a.hashCode();
    }

    @NotNull
    public String toString() {
        ListProvider.ItemListInfo itemListInfo = this.f40290a;
        return "MfPokerCategoryData(listInfo=" + itemListInfo + ")";
    }
}
