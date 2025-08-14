package vf;

import com.pokerstars.mppoker.TournAward;
import com.pokerstars.mppoker.VectorTournAward;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class s0 {
    @NotNull
    public static final List<q0> a(VectorTournAward vectorTournAward) {
        if (vectorTournAward == null) {
            return r.j();
        }
        int size = vectorTournAward.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            TournAward tournAward = vectorTournAward.get(i10);
            arrayList.add(new q0(tournAward.getAmount(), tournAward.getTargetTournEntry(), tournAward.getTicketName(), tournAward.getCustomPrize()));
        }
        return arrayList;
    }
}
