package we;

import androidx.recyclerview.widget.h;
import com.pokerstars.mppoker.TournamentProvider;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class g1 extends h.b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<TournamentProvider.Player> f28669a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<TournamentProvider.Player> f28670b;

    public g1(@NotNull List<? extends TournamentProvider.Player> list, @NotNull List<? extends TournamentProvider.Player> list2) {
        this.f28669a = list;
        this.f28670b = list2;
    }

    public boolean areContentsTheSame(int i10, int i11) {
        if (!Intrinsics.a(this.f28669a.get(i10).getRank(), this.f28670b.get(i11).getRank()) || !Intrinsics.a(this.f28669a.get(i10).getChipsOrPrize(), this.f28670b.get(i11).getChipsOrPrize()) || !Intrinsics.a(this.f28669a.get(i10).getCountryCode(), this.f28670b.get(i11).getCountryCode()) || !Intrinsics.a(this.f28669a.get(i10).getBounty(), this.f28670b.get(i11).getBounty()) || this.f28669a.get(i10).getKnockouts() != this.f28670b.get(i11).getKnockouts()) {
            return false;
        }
        return true;
    }

    public boolean areItemsTheSame(int i10, int i11) {
        return Intrinsics.a(this.f28669a.get(i10).getName(), this.f28670b.get(i11).getName());
    }

    public int getNewListSize() {
        return this.f28670b.size();
    }

    public int getOldListSize() {
        return this.f28669a.size();
    }
}
