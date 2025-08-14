package zf;

import com.pokerstars.mf.a8;
import org.jetbrains.annotations.NotNull;
import vf.k0;
import zf.o;

public final class m implements o {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f40968a = "table";

    @NotNull
    public String getKey() {
        return this.f40968a;
    }

    public boolean staticTransformer() {
        return o.a.a(this);
    }

    @NotNull
    public String transform(@NotNull String str) {
        k0 k0Var = k0.f40255a;
        int hashCode = str.hashCode();
        Object obj = str;
        switch (hashCode) {
            case -2095492019:
                boolean equals = str.equals("withVideoChat");
                obj = str;
                if (equals) {
                    obj = Boolean.valueOf(k0Var.k0());
                    break;
                }
                break;
            case -769584881:
                boolean equals2 = str.equals("isCashGame");
                obj = str;
                if (equals2) {
                    obj = Boolean.valueOf(k0Var.E());
                    break;
                }
                break;
            case -715864094:
                boolean equals3 = str.equals("isPlayMoney");
                obj = str;
                if (equals3) {
                    obj = Boolean.valueOf(k0Var.I());
                    break;
                }
                break;
            case 29912409:
                boolean equals4 = str.equals("showTheDealInBurgerMenu");
                obj = str;
                if (equals4) {
                    obj = Boolean.valueOf(a8.f30976a.e(8));
                    break;
                }
                break;
            case 109685670:
                boolean equals5 = str.equals("showSessionSummaryInBurgerMenu");
                obj = str;
                if (equals5) {
                    obj = Boolean.valueOf(a8.f30976a.e(4096));
                    break;
                }
                break;
            case 227062144:
                boolean equals6 = str.equals("showRewardsInBurgerMenu");
                obj = str;
                if (equals6) {
                    obj = Boolean.valueOf(a8.f30976a.e(16));
                    break;
                }
                break;
            case 307386741:
                boolean equals7 = str.equals("showSportsInBurgerMenu");
                obj = str;
                if (equals7) {
                    obj = Boolean.valueOf(a8.f30976a.e(256));
                    break;
                }
                break;
            case 614758139:
                boolean equals8 = str.equals("withCasualThemes");
                obj = str;
                if (equals8) {
                    obj = Boolean.valueOf(k0.D());
                    break;
                }
                break;
            case 748589006:
                boolean equals9 = str.equals("showButtonsDividerInBurgerMenu");
                obj = str;
                if (equals9) {
                    obj = Boolean.valueOf(a8.f30976a.f());
                    break;
                }
                break;
            case 1179141713:
                boolean equals10 = str.equals("isCasinoGame");
                obj = str;
                if (equals10) {
                    obj = Boolean.valueOf(k0Var.F());
                    break;
                }
                break;
            case 1540912021:
                boolean equals11 = str.equals("showPokerInBurgerMenu");
                obj = str;
                if (equals11) {
                    obj = Boolean.valueOf(a8.f30976a.e(64));
                    break;
                }
                break;
            case 1661110886:
                boolean equals12 = str.equals("showChallengesInBurgerMenu");
                obj = str;
                if (equals12) {
                    obj = Boolean.valueOf(a8.f30976a.e(4));
                    break;
                }
                break;
            case 1737628907:
                boolean equals13 = str.equals("showCasinoInBurgerMenu");
                obj = str;
                if (equals13) {
                    obj = Boolean.valueOf(a8.f30976a.e(1024));
                    break;
                }
                break;
            case 1976789022:
                boolean equals14 = str.equals("isTournGame");
                obj = str;
                if (equals14) {
                    obj = Boolean.valueOf(k0Var.J());
                    break;
                }
                break;
        }
        return obj.toString();
    }
}
