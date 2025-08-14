package vf;

import com.pokerstars.mf.e1;
import com.pokerstars.mppoker.PKRGameItemType;
import com.pokerstars.mppoker.PKRPrizeUnit;
import org.jetbrains.annotations.NotNull;
import sk.r;

public final class a {

    /* renamed from: vf.a$a  reason: collision with other inner class name */
    public /* synthetic */ class C0699a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f40082a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f40083b;

        /* JADX WARNING: Can't wrap try/catch for region: R(37:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|25|26|27|28|29|30|(2:31|32)|33|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|51) */
        /* JADX WARNING: Can't wrap try/catch for region: R(40:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|(2:17|18)|19|21|22|23|25|26|27|28|29|30|31|32|33|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|51) */
        /* JADX WARNING: Can't wrap try/catch for region: R(41:0|(2:1|2)|3|5|6|7|9|10|11|(2:13|14)|15|(2:17|18)|19|21|22|23|25|26|27|28|29|30|31|32|33|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|51) */
        /* JADX WARNING: Can't wrap try/catch for region: R(43:0|1|2|3|5|6|7|9|10|11|(2:13|14)|15|17|18|19|21|22|23|25|26|27|28|29|30|31|32|33|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|51) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0046 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0050 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x005a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x0075 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x007d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x0085 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x008d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x0095 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x009d */
        static {
            /*
                com.pokerstars.mppoker.PKRPrizeUnit[] r0 = com.pokerstars.mppoker.PKRPrizeUnit.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.pokerstars.mppoker.PKRPrizeUnit r2 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Seat     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.pokerstars.mppoker.PKRPrizeUnit r3 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Ticket     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                com.pokerstars.mppoker.PKRPrizeUnit r4 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Package     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                r4 = 4
                com.pokerstars.mppoker.PKRPrizeUnit r5 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_SeatPlus     // Catch:{ NoSuchFieldError -> 0x002b }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                r5 = 5
                com.pokerstars.mppoker.PKRPrizeUnit r6 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_TicketPlus     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r0[r6] = r5     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                r6 = 6
                com.pokerstars.mppoker.PKRPrizeUnit r7 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_PackagePlus     // Catch:{ NoSuchFieldError -> 0x003d }
                int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r0[r7] = r6     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                r7 = 7
                com.pokerstars.mppoker.PKRPrizeUnit r8 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_RM     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r0[r8] = r7     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                com.pokerstars.mppoker.PKRPrizeUnit r8 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Unknown     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r9 = 8
                r0[r8] = r9     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                com.pokerstars.mppoker.PKRPrizeUnit r8 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_PM     // Catch:{ NoSuchFieldError -> 0x005a }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x005a }
                r9 = 9
                r0[r8] = r9     // Catch:{ NoSuchFieldError -> 0x005a }
            L_0x005a:
                com.pokerstars.mppoker.PKRPrizeUnit r8 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Fpp     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r9 = 10
                r0[r8] = r9     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                f40082a = r0
                com.pokerstars.mppoker.PKRGameItemType[] r0 = com.pokerstars.mppoker.PKRGameItemType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRGameItemType r8 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Table     // Catch:{ NoSuchFieldError -> 0x0075 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0075 }
                r0[r8] = r1     // Catch:{ NoSuchFieldError -> 0x0075 }
            L_0x0075:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_RingGame     // Catch:{ NoSuchFieldError -> 0x007d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x007d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x007d }
            L_0x007d:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SpinAndGo     // Catch:{ NoSuchFieldError -> 0x0085 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0085 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0085 }
            L_0x0085:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SitAndGo     // Catch:{ NoSuchFieldError -> 0x008d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008d }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x008d }
            L_0x008d:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_ProgressivePlus     // Catch:{ NoSuchFieldError -> 0x0095 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0095 }
                r0[r1] = r5     // Catch:{ NoSuchFieldError -> 0x0095 }
            L_0x0095:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Tournament     // Catch:{ NoSuchFieldError -> 0x009d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009d }
                r0[r1] = r6     // Catch:{ NoSuchFieldError -> 0x009d }
            L_0x009d:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Unknown     // Catch:{ NoSuchFieldError -> 0x00a5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a5 }
                r0[r1] = r7     // Catch:{ NoSuchFieldError -> 0x00a5 }
            L_0x00a5:
                f40083b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vf.a.C0699a.<clinit>():void");
        }
    }

    @NotNull
    public static final e1 a(@NotNull PKRGameItemType pKRGameItemType, @NotNull String str, @NotNull PKRPrizeUnit pKRPrizeUnit) {
        switch (C0699a.f40083b[pKRGameItemType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return e1.Companion.a(str);
            case 6:
                switch (C0699a.f40082a[pKRPrizeUnit.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return e1.Companion.a(str);
                    case 8:
                    case 9:
                        return e1.PLAY;
                    case 10:
                        return e1.FPP;
                    default:
                        throw new r();
                }
            case 7:
                return e1.PLAY;
            default:
                throw new r();
        }
    }
}
