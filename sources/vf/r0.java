package vf;

import android.text.TextUtils;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.d8;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.g1;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.BuyInProvider;
import com.pokerstars.mppoker.Error;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.NGTournSpeedTypes;
import com.pokerstars.mppoker.PKRBreakType;
import com.pokerstars.mppoker.PKRBubbleRuleIntervalType;
import com.pokerstars.mppoker.PKRBuyInMoneyInfo;
import com.pokerstars.mppoker.PKRBuyInRegErrorCode;
import com.pokerstars.mppoker.PKRGameItemType;
import com.pokerstars.mppoker.PKRMultidayTournProps;
import com.pokerstars.mppoker.PKRMysteryBountyType;
import com.pokerstars.mppoker.PKRPrizeUnit;
import com.pokerstars.mppoker.PKRTournStatus;
import com.pokerstars.mppoker.PKRTournVariants;
import com.pokerstars.mppoker.TournamentProvider;
import com.pokerstars.mppoker.VectorCurrencyBalance;
import com.pokerstars.mppoker.VectorMultidayTourn;
import com.pokerstars.mppoker.VectorString;
import com.pokerstars.mppoker.VectorTournAward;
import com.pokerstars.mppoker.VectorTournamentProviderBubbleRule;
import com.pokerstars.mppoker.VectorTournamentProviderLevel;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Translation;
import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import le.t0;
import le.u0;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.r;
import tf.q;
import we.p1;
import we.w1;

public final class r0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final r0 f40477a = new r0();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static long f40478b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static long f40479c;

    /* renamed from: d  reason: collision with root package name */
    private static String f40480d;

    /* renamed from: e  reason: collision with root package name */
    private static TournamentProvider f40481e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static TournamentProvider.BuyInInfo f40482f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static List<? extends Pair<? extends CharSequence, ? extends CharSequence>> f40483g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static List<String> f40484h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static List<t0> f40485i = r.j();
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public static List<q0> f40486j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final m f40487k = o.a(d.f40496l);
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private static final m f40488l = o.a(g.f40506l);
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private static final m f40489m = o.a(c.f40495l);

    public static abstract class a {
        public abstract void a(@NotNull d8 d8Var);
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f40490a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f40491b;

        /* renamed from: c  reason: collision with root package name */
        public static final /* synthetic */ int[] f40492c;

        /* renamed from: d  reason: collision with root package name */
        public static final /* synthetic */ int[] f40493d;

        /* renamed from: e  reason: collision with root package name */
        public static final /* synthetic */ int[] f40494e;

        /* JADX WARNING: Can't wrap try/catch for region: R(60:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|29|30|31|32|33|34|35|36|37|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|(2:57|58)|59|61|62|63|64|65|67|68|69|70|71|72|73|74|(2:75|76)|77|79) */
        /* JADX WARNING: Can't wrap try/catch for region: R(62:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|25|26|27|29|30|31|32|33|34|35|36|37|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|(2:57|58)|59|61|62|63|64|65|67|68|69|70|71|72|73|74|(2:75|76)|77|79) */
        /* JADX WARNING: Can't wrap try/catch for region: R(65:0|(2:1|2)|3|5|6|7|9|10|11|(2:13|14)|15|(2:17|18)|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|(2:57|58)|59|61|62|63|64|65|67|68|69|70|71|72|73|74|75|76|77|79) */
        /* JADX WARNING: Can't wrap try/catch for region: R(66:0|(2:1|2)|3|5|6|7|9|10|11|(2:13|14)|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|(2:57|58)|59|61|62|63|64|65|67|68|69|70|71|72|73|74|75|76|77|79) */
        /* JADX WARNING: Can't wrap try/catch for region: R(67:0|1|2|3|5|6|7|9|10|11|(2:13|14)|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|(2:57|58)|59|61|62|63|64|65|67|68|69|70|71|72|73|74|75|76|77|79) */
        /* JADX WARNING: Can't wrap try/catch for region: R(69:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|34|35|36|37|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|61|62|63|64|65|67|68|69|70|71|72|73|74|75|76|77|79) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0057 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x005f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x0067 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x0080 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x0088 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x0098 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x00a0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x00b0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x00ba */
        /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x00c4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x00df */
        /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x00f8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:71:0x0100 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:73:0x0108 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:75:0x0110 */
        static {
            /*
                com.pokerstars.mppoker.PKRTournStatus[] r0 = com.pokerstars.mppoker.PKRTournStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.pokerstars.mppoker.PKRTournStatus r2 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_SeatsAvail     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.pokerstars.mppoker.PKRTournStatus r3 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Started     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                com.pokerstars.mppoker.PKRTournStatus r4 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Closed     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                r4 = 4
                com.pokerstars.mppoker.PKRTournStatus r5 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_RegistrationPaused     // Catch:{ NoSuchFieldError -> 0x002b }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                r5 = 5
                com.pokerstars.mppoker.PKRTournStatus r6 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Unknown     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r0[r6] = r5     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                r6 = 6
                com.pokerstars.mppoker.PKRTournStatus r7 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Published     // Catch:{ NoSuchFieldError -> 0x003d }
                int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r0[r7] = r6     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                r7 = 7
                com.pokerstars.mppoker.PKRTournStatus r8 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Cancelled     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r0[r8] = r7     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                f40490a = r0
                com.pokerstars.mppoker.PKRMultidayTournProps[] r0 = com.pokerstars.mppoker.PKRMultidayTournProps.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRMultidayTournProps r8 = com.pokerstars.mppoker.PKRMultidayTournProps.PKRMTP_Time     // Catch:{ NoSuchFieldError -> 0x0057 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0057 }
                r0[r8] = r1     // Catch:{ NoSuchFieldError -> 0x0057 }
            L_0x0057:
                com.pokerstars.mppoker.PKRMultidayTournProps r8 = com.pokerstars.mppoker.PKRMultidayTournProps.PKRMTP_Plrs     // Catch:{ NoSuchFieldError -> 0x005f }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x005f }
                r0[r8] = r2     // Catch:{ NoSuchFieldError -> 0x005f }
            L_0x005f:
                com.pokerstars.mppoker.PKRMultidayTournProps r8 = com.pokerstars.mppoker.PKRMultidayTournProps.PKRMTP_Lvls     // Catch:{ NoSuchFieldError -> 0x0067 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0067 }
                r0[r8] = r3     // Catch:{ NoSuchFieldError -> 0x0067 }
            L_0x0067:
                com.pokerstars.mppoker.PKRMultidayTournProps r8 = com.pokerstars.mppoker.PKRMultidayTournProps.PKRMTP_Money     // Catch:{ NoSuchFieldError -> 0x006f }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x006f }
                r0[r8] = r4     // Catch:{ NoSuchFieldError -> 0x006f }
            L_0x006f:
                f40491b = r0
                com.pokerstars.mppoker.PKRPrizeUnit[] r0 = com.pokerstars.mppoker.PKRPrizeUnit.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRPrizeUnit r8 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_PM     // Catch:{ NoSuchFieldError -> 0x0080 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0080 }
                r0[r8] = r1     // Catch:{ NoSuchFieldError -> 0x0080 }
            L_0x0080:
                com.pokerstars.mppoker.PKRPrizeUnit r8 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Unknown     // Catch:{ NoSuchFieldError -> 0x0088 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0088 }
                r0[r8] = r2     // Catch:{ NoSuchFieldError -> 0x0088 }
            L_0x0088:
                com.pokerstars.mppoker.PKRPrizeUnit r8 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Fpp     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r0[r8] = r3     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                com.pokerstars.mppoker.PKRPrizeUnit r8 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_RM     // Catch:{ NoSuchFieldError -> 0x0098 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0098 }
                r0[r8] = r4     // Catch:{ NoSuchFieldError -> 0x0098 }
            L_0x0098:
                com.pokerstars.mppoker.PKRPrizeUnit r8 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Seat     // Catch:{ NoSuchFieldError -> 0x00a0 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a0 }
                r0[r8] = r5     // Catch:{ NoSuchFieldError -> 0x00a0 }
            L_0x00a0:
                com.pokerstars.mppoker.PKRPrizeUnit r8 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_SeatPlus     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r0[r8] = r6     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                com.pokerstars.mppoker.PKRPrizeUnit r6 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Package     // Catch:{ NoSuchFieldError -> 0x00b0 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b0 }
                r0[r6] = r7     // Catch:{ NoSuchFieldError -> 0x00b0 }
            L_0x00b0:
                com.pokerstars.mppoker.PKRPrizeUnit r6 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_PackagePlus     // Catch:{ NoSuchFieldError -> 0x00ba }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ba }
                r7 = 8
                r0[r6] = r7     // Catch:{ NoSuchFieldError -> 0x00ba }
            L_0x00ba:
                com.pokerstars.mppoker.PKRPrizeUnit r6 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Ticket     // Catch:{ NoSuchFieldError -> 0x00c4 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c4 }
                r7 = 9
                r0[r6] = r7     // Catch:{ NoSuchFieldError -> 0x00c4 }
            L_0x00c4:
                com.pokerstars.mppoker.PKRPrizeUnit r6 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_TicketPlus     // Catch:{ NoSuchFieldError -> 0x00ce }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ce }
                r7 = 10
                r0[r6] = r7     // Catch:{ NoSuchFieldError -> 0x00ce }
            L_0x00ce:
                f40492c = r0
                com.pokerstars.mppoker.PKRBubbleRuleIntervalType[] r0 = com.pokerstars.mppoker.PKRBubbleRuleIntervalType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRBubbleRuleIntervalType r6 = com.pokerstars.mppoker.PKRBubbleRuleIntervalType.PKRBRI_Hand     // Catch:{ NoSuchFieldError -> 0x00df }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x00df }
                r0[r6] = r1     // Catch:{ NoSuchFieldError -> 0x00df }
            L_0x00df:
                com.pokerstars.mppoker.PKRBubbleRuleIntervalType r6 = com.pokerstars.mppoker.PKRBubbleRuleIntervalType.PKRBRI_Minute     // Catch:{ NoSuchFieldError -> 0x00e7 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e7 }
                r0[r6] = r2     // Catch:{ NoSuchFieldError -> 0x00e7 }
            L_0x00e7:
                f40493d = r0
                com.pokerstars.mppoker.PKRBlindLevelIntervalRuleType[] r0 = com.pokerstars.mppoker.PKRBlindLevelIntervalRuleType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRBlindLevelIntervalRuleType r6 = com.pokerstars.mppoker.PKRBlindLevelIntervalRuleType.PKRBLIR_None     // Catch:{ NoSuchFieldError -> 0x00f8 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f8 }
                r0[r6] = r1     // Catch:{ NoSuchFieldError -> 0x00f8 }
            L_0x00f8:
                com.pokerstars.mppoker.PKRBlindLevelIntervalRuleType r1 = com.pokerstars.mppoker.PKRBlindLevelIntervalRuleType.PKRBLIR_Unknown     // Catch:{ NoSuchFieldError -> 0x0100 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0100 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0100 }
            L_0x0100:
                com.pokerstars.mppoker.PKRBlindLevelIntervalRuleType r1 = com.pokerstars.mppoker.PKRBlindLevelIntervalRuleType.PKRBLIR_Bubble     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                com.pokerstars.mppoker.PKRBlindLevelIntervalRuleType r1 = com.pokerstars.mppoker.PKRBlindLevelIntervalRuleType.PKRBLIR_NumPlayers     // Catch:{ NoSuchFieldError -> 0x0110 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0110 }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x0110 }
            L_0x0110:
                com.pokerstars.mppoker.PKRBlindLevelIntervalRuleType r1 = com.pokerstars.mppoker.PKRBlindLevelIntervalRuleType.PKRBLIR_PercentPlayers     // Catch:{ NoSuchFieldError -> 0x0118 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0118 }
                r0[r1] = r5     // Catch:{ NoSuchFieldError -> 0x0118 }
            L_0x0118:
                f40494e = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vf.r0.b.<clinit>():void");
        }
    }

    static final class c extends t implements Function0<HashMap<String, ArrayDeque<d8>>> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f40495l = new c();

        c() {
            super(0);
        }

        @NotNull
        public final HashMap<String, ArrayDeque<d8>> invoke() {
            return new HashMap<>();
        }
    }

    static final class d extends t implements Function0<HashMap<String, Error>> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f40496l = new d();

        d() {
            super(0);
        }

        @NotNull
        public final HashMap<String, Error> invoke() {
            return new HashMap<>(1);
        }
    }

    public static final class e extends TournamentProvider {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f40497a;

        public static final class a extends a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Error f40498a;

            a(Error error) {
                this.f40498a = error;
            }

            public void a(@NotNull d8 d8Var) {
                d8Var.b(this.f40498a);
            }
        }

        public static final class b extends a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ long f40499a;

            b(long j10) {
                this.f40499a = j10;
            }

            public void a(@NotNull d8 d8Var) {
                d8Var.c(this.f40499a);
            }
        }

        public static final class c extends a {
            c() {
            }

            public void a(@NotNull d8 d8Var) {
                d8Var.d();
            }
        }

        public static final class d extends a {
            d() {
            }

            public void a(@NotNull d8 d8Var) {
                d8Var.e();
            }
        }

        /* renamed from: vf.r0$e$e  reason: collision with other inner class name */
        public static final class C0710e extends a {
            C0710e() {
            }

            public void a(@NotNull d8 d8Var) {
                d8Var.f();
            }
        }

        public static final class f extends a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ long f40500a;

            f(long j10) {
                this.f40500a = j10;
            }

            public void a(@NotNull d8 d8Var) {
                d8Var.g(this.f40500a);
            }
        }

        public static final class g extends a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Error f40501a;

            g(Error error) {
                this.f40501a = error;
            }

            public void a(@NotNull d8 d8Var) {
                d8Var.h(this.f40501a);
            }
        }

        public static final class h extends a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ long f40502a;

            h(long j10) {
                this.f40502a = j10;
            }

            public void a(@NotNull d8 d8Var) {
                d8Var.i(this.f40502a);
            }
        }

        public static final class i extends a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Error f40503a;

            i(Error error) {
                this.f40503a = error;
            }

            public void a(@NotNull d8 d8Var) {
                d8Var.j(this.f40503a);
            }
        }

        public static final class j extends a {
            j() {
            }

            public void a(@NotNull d8 d8Var) {
                d8Var.k();
            }
        }

        public static final class k extends a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Error f40504a;

            k(Error error) {
                this.f40504a = error;
            }

            public void a(@NotNull d8 d8Var) {
                d8Var.m(this.f40504a);
            }
        }

        public static final class l extends a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ long f40505a;

            l(long j10) {
                this.f40505a = j10;
            }

            public void a(@NotNull d8 d8Var) {
                d8Var.n(this.f40505a);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(String str) {
            super(str);
            this.f40497a = str;
        }

        public void onBuyInInfoError(@NotNull Error error) {
            if (!(error.getCode() == ((short) PKRBuyInRegErrorCode.PKRBIREC_MultiEntryFlight.swigValue()) || error.getCode() == ((short) PKRBuyInRegErrorCode.PKRBIREC_FrNotAllowedSharedLiquidity.swigValue()))) {
                r0.f40477a.k2().put(this.f40497a, error);
            }
            r0.f40477a.j3(this.f40497a, new a(error));
        }

        public void onBuyInInfoUpdated(long j10, @NotNull TournamentProvider.BuyInInfo buyInInfo) {
            r0.f40482f = buyInInfo;
            MfLobbyService.n1().P();
            r0.f40477a.j3(this.f40497a, new b(j10));
        }

        public void onInfoUpdated() {
            TournamentProvider.Info info;
            List<String> list;
            long currentTimeMillis = System.currentTimeMillis();
            if (r0.f40478b + 1500 < currentTimeMillis || r0.f40479c < 5) {
                r0.f40478b = currentTimeMillis;
                r0.f40479c = r0.f40479c + 1;
                r0 r0Var = r0.f40477a;
                TournamentProvider Y = r0Var.Y();
                if (!(Y == null || (info = Y.getInfo()) == null)) {
                    VectorString ticketNames = info.getTicketNames();
                    if (ticketNames != null) {
                        list = f.f40159i0.b(ticketNames);
                    } else {
                        list = null;
                    }
                    r0.f40484h = list;
                    r0.f40486j = s0.a(info.getAwards());
                }
                r0.f40483g = r0Var.u2(r0Var.B());
                MfLobbyService.n1().P();
                r0Var.j3(this.f40497a, new c());
            }
        }

        public void onPlayerInfoUpdated(long j10) {
            MfLobbyService.n1().P();
            r0.f40477a.j3(this.f40497a, new d());
        }

        public void onPlayerListUpdated() {
            r0.f40477a.j3(this.f40497a, new C0710e());
        }

        public void onRegistedIn(long j10, @NotNull String str) {
            super.onRegistedIn(j10, str);
            requestPlayerInfo();
            requestStructureInfo();
            r0 r0Var = r0.f40477a;
            if (r0Var.Z0()) {
                Lobby.requestTournamentTickets();
            }
            r0Var.j3(this.f40497a, new f(j10));
            if (r0Var.X2()) {
                sitAtTable();
            } else if (k1.TOURNEY_PUSH.on()) {
                r0Var.r3();
            }
        }

        public void onRegisterInError(@NotNull Error error) {
            super.onRegisterInError(error);
            r0.f40477a.j3(this.f40497a, new g(error));
        }

        public void onSitAtTable(long j10) {
            super.onSitAtTable(j10);
            r0.f40477a.j3(this.f40497a, new h(j10));
        }

        public void onSitAtTableError(@NotNull Error error) {
            super.onSitAtTableError(error);
            r0.f40477a.j3(this.f40497a, new i(error));
        }

        public void onStructureInfoUpdated(long j10) {
            VectorTournamentProviderLevel vectorTournamentProviderLevel;
            ArrayList arrayList;
            TournamentProvider.StructureInfo structureInfo;
            r0 r0Var = r0.f40477a;
            TournamentProvider Y = r0Var.Y();
            if (Y == null || (structureInfo = Y.getStructureInfo()) == null) {
                vectorTournamentProviderLevel = null;
            } else {
                vectorTournamentProviderLevel = structureInfo.getLevels();
            }
            if (vectorTournamentProviderLevel != null) {
                int size = vectorTournamentProviderLevel.size();
                ArrayList arrayList2 = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    TournamentProvider.Level level = vectorTournamentProviderLevel.get(i10);
                    long smallBlind = level.getSmallBlind();
                    long highBet = level.getHighBet();
                    long ante = level.getAnte();
                    long addTimeBank = level.getAddTimeBank();
                    long time = level.getTime();
                    t0 t0Var = r6;
                    t0 t0Var2 = new t0(smallBlind, highBet, ante, addTimeBank, time);
                    arrayList2.add(t0Var);
                }
                arrayList = arrayList2;
            } else {
                arrayList = r.j();
            }
            r0Var.s3(arrayList);
            MfLobbyService.n1().P();
            r0.f40477a.j3(this.f40497a, new j());
        }

        public void onUnregisterError(@NotNull Error error) {
            super.onUnregisterError(error);
            r0.f40477a.j3(this.f40497a, new k(error));
        }

        public void onUnregistered(long j10) {
            super.onUnregistered(j10);
            requestPlayerInfo();
            requestStructureInfo();
            Lobby.requestTournamentTickets();
            if (k1.TOURNEY_PUSH.on()) {
                r0 r0Var = r0.f40477a;
                if (rd.e.b(r0Var.m2().hashCode())) {
                    sd.a.g("poker", "push.remove-tourn", r0Var.s1(), 0, 8, (Object) null);
                }
            }
            r0.f40477a.j3(this.f40497a, new l(j10));
        }
    }

    public static final class f extends a {
        f() {
        }

        public void a(@NotNull d8 d8Var) {
            d8Var.l();
        }
    }

    static final class g extends t implements Function0<HashMap<String, TournamentProvider>> {

        /* renamed from: l  reason: collision with root package name */
        public static final g f40506l = new g();

        g() {
            super(0);
        }

        @NotNull
        public final HashMap<String, TournamentProvider> invoke() {
            return new HashMap<>(1);
        }
    }

    private r0() {
    }

    private final long L1() {
        TournamentProvider.Info n22;
        if (!w2() || (n22 = n2()) == null) {
            return 0;
        }
        return n22.getRegStarts();
    }

    private final boolean L2() {
        return Y2() && U0() < S0();
    }

    public static /* synthetic */ CharSequence N(r0 r0Var, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        return r0Var.M(z10, z11, z12);
    }

    private final int O1() {
        PKRTournStatus pKRTournStatus;
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 == null || (pKRTournStatus = n22.getTournStatus()) == null) {
            BuyInProvider Q = Q();
            if (Q == null || (gameItem = Q.getGameItem()) == null) {
                pKRTournStatus = null;
            } else {
                pKRTournStatus = gameItem.getTournStatus();
            }
            if (pKRTournStatus == null) {
                pKRTournStatus = PKRTournStatus.PKRTS_Published;
            }
        }
        switch (b.f40490a[pKRTournStatus.ordinal()]) {
            case 1:
                return 16;
            case 2:
                return 32;
            case 3:
                return 64;
            case 4:
                return 128;
            case 5:
            case 6:
            case 7:
                return 0;
            default:
                throw new r();
        }
    }

    private final String P0(g0 g0Var, boolean z10, boolean z11, int i10) {
        StringBuilder sb2;
        switch (b.f40492c[o1().ordinal()]) {
            case 1:
            case 3:
            case 4:
                e1 l12 = l1();
                if (g0Var == g0.TOTAL_PRIZE_POOL || !(!B().isEmpty())) {
                    String l10 = f1.l(n1(), l12, 2, 1, (q) null, false, 48, (Object) null);
                    if (!z10) {
                        return l10;
                    }
                    String r10 = z2.r("TXTCLI_Prize_Pool", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                    return r10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + l10;
                }
                q0 q0Var = B().get(i10);
                if (q0Var.c()) {
                    return q0Var.d();
                }
                if (!(q0Var.b().length() == 0)) {
                    return q0Var.b();
                }
                String r11 = z2.r("TXTCLI_Prize", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                String l11 = f1.l(q0Var.a(), l12, 2, 1, (q) null, false, 48, (Object) null);
                String c10 = p1.c(p1.f28760a, 1, false, 2, (Object) null);
                if (z10) {
                    sb2.append(c10);
                    sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                    sb2.append(r11);
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(c10);
                }
                sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                sb2.append(l11);
                return sb2.toString();
            case 5:
            case 6:
                if (n1() <= 1 || z11) {
                    return z2.r("TXTCLI_1_Seat", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                }
                return z2.r("TXTCLI_N0_Seats", String.valueOf(n1()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
            case 7:
            case 8:
                if (n1() <= 1 || z11) {
                    return z2.r("TXTCLI_1_Package", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                }
                return z2.r("TXTCLI_N0_Packages", String.valueOf(n1()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
            case 9:
            case 10:
                if (n1() <= 1 || z11) {
                    return z2.r("TXTCLI_1_ticket", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                }
                return z2.r("TXTCLI_N0_tickets", String.valueOf(n1()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
            default:
                if (n1() > 0) {
                    return f1.l(n1(), l1(), 2, 1, (q) null, false, 48, (Object) null);
                }
                return "TBD";
        }
    }

    private final BuyInProvider Q() {
        BuyInProvider u10 = q.f40310c.u();
        boolean z10 = true;
        if (u10 == null || !u10.isInfoReady()) {
            z10 = false;
        }
        if (z10) {
            return u10;
        }
        return null;
    }

    static /* synthetic */ String Q0(r0 r0Var, g0 g0Var, boolean z10, boolean z11, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        return r0Var.P0(g0Var, z10, z11, i10);
    }

    private final String V() {
        String str;
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 == null || (str = n22.getCurrency()) == null) {
            BuyInProvider Q = Q();
            if (Q == null || (gameItem = Q.getGameItem()) == null) {
                str = null;
            } else {
                str = gameItem.getCurrency();
            }
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    private final NGTournSpeedTypes W1() {
        NGTournSpeedTypes nGTournSpeedTypes;
        GameItem gameItem;
        NGTournSpeedTypes speed;
        TournamentProvider.Info n22 = n2();
        if (n22 != null && (speed = n22.getSpeed()) != null) {
            return speed;
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            nGTournSpeedTypes = null;
        } else {
            nGTournSpeedTypes = gameItem.getSpeed();
        }
        if (nGTournSpeedTypes == null) {
            return NGTournSpeedTypes.NGTournSpeed_Last;
        }
        return nGTournSpeedTypes;
    }

    private final String Z() {
        String str;
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 == null || (str = n22.getCustomSpeedName()) == null) {
            BuyInProvider Q = Q();
            if (Q == null || (gameItem = Q.getGameItem()) == null) {
                str = null;
            } else {
                str = gameItem.getCustomSpeedName();
            }
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002e, code lost:
        if (r0.size() > 0) goto L_0x0016;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0012, code lost:
        if (r0.size() > 0) goto L_0x0016;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean c3() {
        /*
            r3 = this;
            com.pokerstars.mppoker.TournamentProvider$Info r0 = r3.n2()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0018
            com.pokerstars.mppoker.VectorString r0 = r0.getTicketNames()
            if (r0 == 0) goto L_0x0018
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x0015
            goto L_0x0016
        L_0x0015:
            r1 = 0
        L_0x0016:
            r2 = r1
            goto L_0x0031
        L_0x0018:
            com.pokerstars.mppoker.BuyInProvider r0 = r3.Q()
            if (r0 == 0) goto L_0x0031
            com.pokerstars.mppoker.GameItem r0 = r0.getGameItem()
            if (r0 == 0) goto L_0x0031
            com.pokerstars.mppoker.VectorString r0 = r0.getTicketNames()
            if (r0 == 0) goto L_0x0031
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x0015
            goto L_0x0016
        L_0x0031:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.r0.c3():boolean");
    }

    private final boolean d3() {
        return (j2() & ((long) PKRTournVariants.PKRTV_TicketOrBuyin.swigValue())) != 0;
    }

    private final HashMap<String, ArrayDeque<d8>> e1() {
        return (HashMap) f40489m.getValue();
    }

    private final PKRTournStatus i2() {
        PKRTournStatus pKRTournStatus;
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 == null || (pKRTournStatus = n22.getTournStatus()) == null) {
            BuyInProvider Q = Q();
            if (Q == null || (gameItem = Q.getGameItem()) == null) {
                pKRTournStatus = null;
            } else {
                pKRTournStatus = gameItem.getTournStatus();
            }
        }
        if (pKRTournStatus == null) {
            return PKRTournStatus.PKRTS_Unknown;
        }
        return pKRTournStatus;
    }

    /* access modifiers changed from: private */
    public final HashMap<String, Error> k2() {
        return (HashMap) f40487k.getValue();
    }

    public static final String l2() {
        return f40480d;
    }

    public static /* synthetic */ void m3(r0 r0Var, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        r0Var.l3(str);
    }

    private final Pair<CharSequence, CharSequence> n(int i10, int i11, long j10, boolean z10) {
        String str;
        String str2;
        if (i10 == i11) {
            str = p1.c(p1.f28760a, i10 + 1, false, 2, (Object) null);
        } else {
            p1 p1Var = p1.f28760a;
            str = p1.c(p1Var, i10 + 1, false, 2, (Object) null) + " - " + p1.c(p1Var, i11 + 1, false, 2, (Object) null);
        }
        if (z10) {
            str2 = P0(g0.PRIZES, true, true, i10);
        } else {
            str2 = f1.l(j10, l1(), 2, 1, (q) null, false, 48, (Object) null);
        }
        return new Pair<>(str, str2);
    }

    private final PKRPrizeUnit o1() {
        PKRPrizeUnit pKRPrizeUnit;
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 == null || (pKRPrizeUnit = n22.getPrizeUnit()) == null) {
            BuyInProvider Q = Q();
            if (Q == null || (gameItem = Q.getGameItem()) == null) {
                pKRPrizeUnit = null;
            } else {
                pKRPrizeUnit = gameItem.getPrizeUnit();
            }
        }
        if (pKRPrizeUnit == null) {
            return PKRPrizeUnit.PKRPU_Unknown;
        }
        return pKRPrizeUnit;
    }

    private final HashMap<String, TournamentProvider> o2() {
        return (HashMap) f40488l.getValue();
    }

    private final void o3(String str) {
        if (Intrinsics.a(str, f40480d)) {
            f40480d = null;
            f40481e = null;
            f40486j = null;
            f40484h = null;
            f40482f = null;
        }
        TournamentProvider remove = o2().remove(str);
        if (remove != null) {
            remove.delete();
        }
        Error remove2 = k2().remove(str);
        if (remove2 != null) {
            remove2.delete();
        }
    }

    public static /* synthetic */ String q1(r0 r0Var, g0 g0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return r0Var.p1(g0Var, z10);
    }

    /* access modifiers changed from: private */
    public final void r3() {
        long j10;
        TournamentProvider.Info info;
        TournamentProvider tournamentProvider = f40481e;
        long j11 = 0;
        if (tournamentProvider == null || (info = tournamentProvider.getInfo()) == null) {
            j10 = 0;
        } else {
            j10 = info.getStartTime();
        }
        org.joda.time.b G = w1.G(j10, false, 2, (Object) null);
        if (G.getMillis() - w1.G(Configuration.getServerTime(), false, 2, (Object) null).getMillis() >= ((long) MfLobbyService.n1().W1())) {
            long millis = G.getMillis() - ((long) MfLobbyService.n1().X1());
            int hashCode = m2().hashCode();
            String s12 = s1();
            if (rd.e.f("⏱️ " + z2.r("TXTMOB_Your_Poker_Tournament_is_start_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), z2.r("TXTMOB_Reminder_for_tournament_XN0X___ELL", s12, (String) null, (String) null, (String) null, (String) null, 60, (Object) null), millis, "pn_default", hashCode, "poker", "push.received-tourn", s12, "push.received-silent-tourn", s12)) {
                j11 = 1;
            }
            sd.a.f("poker", "push.create-tourn", s12, j11);
        }
    }

    /* access modifiers changed from: private */
    public final String s1() {
        String str;
        if (!r.E(W0())) {
            str = W0();
        } else if (!r.E(Y0())) {
            str = Y0();
        } else {
            str = e0();
        }
        return str.toLowerCase(Locale.ROOT);
    }

    public static final void t3(String str) {
        TournamentProvider tournamentProvider;
        if (str != null && !Intrinsics.a(f40480d, str)) {
            f40480d = str;
            f40478b = 0;
            f40479c = 0;
            r0 r0Var = f40477a;
            if (r0Var.o2().containsKey(str)) {
                tournamentProvider = r0Var.o2().get(str);
            } else {
                tournamentProvider = new e(str);
            }
            f40481e = tournamentProvider;
            r0Var.j3(str, new f());
            TournamentProvider tournamentProvider2 = f40481e;
            if (tournamentProvider2 != null) {
                r0Var.o2().put(str, tournamentProvider2);
                tournamentProvider2.requestPlayerInfo();
                tournamentProvider2.requestStructureInfo();
            }
        }
    }

    /* access modifiers changed from: private */
    public final List<Pair<CharSequence, CharSequence>> u2(List<q0> list) {
        boolean z10;
        boolean z11;
        int i10;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        Integer num = null;
        String str = "";
        long j10 = 0;
        boolean z12 = false;
        int i11 = 0;
        Integer num2 = null;
        while (i11 < size) {
            q0 q0Var = list.get(i11);
            if (i11 == list.size() - 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (q0Var.a() == j10 && q0Var.c() == z12 && Intrinsics.a(q0Var.d(), str)) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                if (!(num == null || num2 == null)) {
                    arrayList.add(n(num.intValue(), num2.intValue(), j10, z12));
                }
                num = Integer.valueOf(i11);
                num2 = Integer.valueOf(i11);
                long a10 = q0Var.a();
                String d10 = q0Var.d();
                z12 = q0Var.c();
                j10 = a10;
                str = d10;
            } else {
                num2 = Integer.valueOf(i11);
            }
            if (z10) {
                if (z11) {
                    if (num == null) {
                        num = Integer.valueOf(i11);
                    }
                    arrayList.add(n(num.intValue(), num2.intValue(), j10, z12));
                } else {
                    i10 = i11;
                    arrayList.add(n(i11, i11, q0Var.a(), q0Var.c()));
                    i11 = i10 + 1;
                }
            }
            i10 = i11;
            i11 = i10 + 1;
        }
        return arrayList;
    }

    public static /* synthetic */ void v3(r0 r0Var, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        r0Var.u3(str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0093  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String w1(boolean r15, boolean r16) {
        /*
            r14 = this;
            com.pokerstars.mppoker.TournamentProvider r0 = f40481e
            if (r0 == 0) goto L_0x00a8
            com.pokerstars.mppoker.TournamentProvider$StructureInfo r0 = r0.getStructureInfo()
            if (r0 == 0) goto L_0x00a8
            vf.r0 r1 = f40477a
            com.pokerstars.mppoker.TournamentProvider$Info r2 = r1.n2()
            if (r2 == 0) goto L_0x00a5
            java.lang.String r2 = r2.getCurrency()
            if (r2 == 0) goto L_0x00a5
            r2 = 1
            r3 = 0
            r4 = 0
            if (r15 == 0) goto L_0x0035
            long r6 = r0.getRebuyPrice()
            long r8 = r0.getRebuyFppPrice()
            int r10 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r10 <= 0) goto L_0x002b
            goto L_0x002c
        L_0x002b:
            r2 = 0
        L_0x002c:
            long r3 = r0.getRebuyFppPrice()
            long r8 = r0.getRebuyRake()
            goto L_0x004b
        L_0x0035:
            long r6 = r0.getAddonPrice()
            long r8 = r0.getAddonFppPrice()
            int r10 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r10 <= 0) goto L_0x0042
            goto L_0x0043
        L_0x0042:
            r2 = 0
        L_0x0043:
            long r3 = r0.getAddonFppPrice()
            long r8 = r0.getAddonRake()
        L_0x004b:
            if (r2 == 0) goto L_0x0052
            if (r16 == 0) goto L_0x0052
            long r3 = r3 + r8
        L_0x0050:
            r5 = r3
            goto L_0x005f
        L_0x0052:
            if (r2 == 0) goto L_0x0057
            if (r16 != 0) goto L_0x0057
            goto L_0x0050
        L_0x0057:
            if (r2 != 0) goto L_0x005e
            if (r16 == 0) goto L_0x005e
            long r3 = r6 + r8
            goto L_0x0050
        L_0x005e:
            r5 = r6
        L_0x005f:
            if (r2 == 0) goto L_0x0093
            com.pokerstars.mf.e1 r7 = r1.O()
            r8 = 2
            r9 = 1
            r10 = 0
            r11 = 0
            r12 = 48
            r13 = 0
            java.lang.String r0 = com.pokerstars.mf.f1.l(r5, r7, r8, r9, r10, r11, r12, r13)
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 62
            r8 = 0
            java.lang.String r1 = "TXTCLI_StarsCoin"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = " "
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            goto L_0x00a6
        L_0x0093:
            com.pokerstars.mf.e1 r7 = r1.O()
            r8 = 2
            r9 = 1
            tf.q$a r0 = tf.q.f39874p0
            tf.q r10 = r0.c()
            r11 = 1
            java.lang.String r0 = com.pokerstars.mf.f1.j(r5, r7, r8, r9, r10, r11)
            goto L_0x00a6
        L_0x00a5:
            r0 = 0
        L_0x00a6:
            if (r0 != 0) goto L_0x00aa
        L_0x00a8:
            java.lang.String r0 = "TBD"
        L_0x00aa:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.r0.w1(boolean, boolean):java.lang.String");
    }

    public final long A() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getAvgStack();
        }
        return 0;
    }

    public final long A0() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getHiBet();
        }
        return 0;
    }

    public final long A1() {
        TournamentProvider.StructureInfo structureInfo;
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider == null || (structureInfo = tournamentProvider.getStructureInfo()) == null) {
            return 0;
        }
        return structureInfo.getRebuyEnd();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0022, code lost:
        if (r0.getStartDelayMinutes() > 0) goto L_0x0010;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000c, code lost:
        if (r0.getStartDelayMinutes() > 0) goto L_0x0010;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean A2() {
        /*
            r3 = this;
            com.pokerstars.mppoker.TournamentProvider$Info r0 = r3.n2()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0012
            int r0 = r0.getStartDelayMinutes()
            if (r0 <= 0) goto L_0x000f
            goto L_0x0010
        L_0x000f:
            r1 = 0
        L_0x0010:
            r2 = r1
            goto L_0x0025
        L_0x0012:
            com.pokerstars.mppoker.BuyInProvider r0 = r3.Q()
            if (r0 == 0) goto L_0x0025
            com.pokerstars.mppoker.GameItem r0 = r0.getGameItem()
            if (r0 == 0) goto L_0x0025
            int r0 = r0.getStartDelayMinutes()
            if (r0 <= 0) goto L_0x000f
            goto L_0x0010
        L_0x0025:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.r0.A2():boolean");
    }

    @NotNull
    public final List<q0> B() {
        List<q0> list;
        GameItem gameItem;
        VectorTournAward awards;
        List<q0> list2 = f40486j;
        if (list2 != null) {
            return list2;
        }
        List<q0> r10 = q.f40310c.r();
        if (r10 != null) {
            return r10;
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null || (awards = gameItem.getAwards()) == null) {
            list = null;
        } else {
            list = s0.a(awards);
        }
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public final long B0() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getHighBetNext();
        }
        return 0;
    }

    public final long B1() {
        TournamentProvider.StructureInfo structureInfo;
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider == null || (structureInfo = tournamentProvider.getStructureInfo()) == null) {
            return 0;
        }
        return structureInfo.getRebuyFppPrice();
    }

    public final boolean B2() {
        return 0 >= L();
    }

    public final VectorCurrencyBalance C() {
        BuyInProvider.Info info;
        VectorCurrencyBalance balances;
        TournamentProvider.BuyInInfo buyInInfo = f40482f;
        if (buyInInfo != null && (balances = buyInInfo.getBalances()) != null) {
            return balances;
        }
        BuyInProvider Q = Q();
        if (Q == null || (info = Q.getInfo()) == null) {
            return null;
        }
        return info.getBalances();
    }

    @NotNull
    public final String C0() {
        GameItem gameItem;
        String m10;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            String z10 = com.pokerstars.mf.w1.z(com.pokerstars.mf.w1.L(y7.e().h(t.f40507a.g(new v(n22), 2.0f))), "img");
            if (z10 == null) {
                return "";
            }
            return z10;
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null || (m10 = p0.m(p0.f40305a, gameItem, 0.0f, 2, (Object) null)) == null) {
            return "";
        }
        return m10;
    }

    public final long C1() {
        TournamentProvider.StructureInfo structureInfo;
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider == null || (structureInfo = tournamentProvider.getStructureInfo()) == null) {
            return 0;
        }
        return structureInfo.getRebuyMaxChips();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0038, code lost:
        if (0 != (r0.getTournVariantFlags() & ((long) com.pokerstars.mppoker.PKRTournVariants.PKRTV_Knockout.swigValue()))) goto L_0x001c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0018, code lost:
        if (0 != (r0.getTournVariantFlags() & ((long) com.pokerstars.mppoker.PKRTournVariants.PKRTV_Knockout.swigValue()))) goto L_0x001c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean C2() {
        /*
            r9 = this;
            com.pokerstars.mppoker.TournamentProvider$Info r0 = r9.n2()
            r1 = 1
            r2 = 0
            r4 = 0
            if (r0 == 0) goto L_0x001e
            long r5 = r0.getTournVariantFlags()
            com.pokerstars.mppoker.PKRTournVariants r0 = com.pokerstars.mppoker.PKRTournVariants.PKRTV_Knockout
            int r0 = r0.swigValue()
            long r7 = (long) r0
            long r5 = r5 & r7
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 == 0) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r1 = 0
        L_0x001c:
            r4 = r1
            goto L_0x003b
        L_0x001e:
            com.pokerstars.mppoker.BuyInProvider r0 = r9.Q()
            if (r0 == 0) goto L_0x003b
            com.pokerstars.mppoker.GameItem r0 = r0.getGameItem()
            if (r0 == 0) goto L_0x003b
            long r5 = r0.getTournVariantFlags()
            com.pokerstars.mppoker.PKRTournVariants r0 = com.pokerstars.mppoker.PKRTournVariants.PKRTV_Knockout
            int r0 = r0.swigValue()
            long r7 = (long) r0
            long r5 = r5 & r7
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 == 0) goto L_0x001b
            goto L_0x001c
        L_0x003b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.r0.C2():boolean");
    }

    @NotNull
    public final String D() {
        TournamentProvider tournamentProvider;
        TournamentProvider.StructureInfo structureInfo;
        PKRBubbleRuleIntervalType pKRBubbleRuleIntervalType;
        TournamentProvider.Info info;
        if (!s2() || (tournamentProvider = f40481e) == null || (structureInfo = tournamentProvider.getStructureInfo()) == null) {
            return "";
        }
        TournamentProvider.BubbleRule bubbleRule = structureInfo.getBubbleRules().get(0);
        long longValue = bubbleRule.getTimings().get(0).longValue() / 60;
        TournamentProvider tournamentProvider2 = f40481e;
        if (tournamentProvider2 == null || (info = tournamentProvider2.getInfo()) == null) {
            pKRBubbleRuleIntervalType = null;
        } else {
            pKRBubbleRuleIntervalType = info.getBubbleRuleIntervalType();
        }
        int i10 = b.f40494e[bubbleRule.getType().ordinal()];
        if (i10 == 1 || i10 == 2) {
            return "";
        }
        int i11 = -1;
        if (i10 == 3) {
            long threshold = bubbleRule.getThreshold();
            if (threshold == 0) {
                if (pKRBubbleRuleIntervalType != null) {
                    i11 = b.f40493d[pKRBubbleRuleIntervalType.ordinal()];
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        return "";
                    }
                    if (longValue == 1) {
                        return z2.r("TXTCLI_When_the_tournament_is_in_the__ELL_2", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                    }
                    return z2.r("TXTCLI_When_the_tournament_is_in_the__ELL_4", String.valueOf(longValue), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                } else if (longValue == 1) {
                    return z2.r("TXTCLI_When_the_tournament_is_in_the__ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                } else {
                    return z2.r("TXTCLI_When_the_tournament_is_in_the__ELL_3", String.valueOf(longValue), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                }
            } else if (threshold == 1) {
                if (pKRBubbleRuleIntervalType != null) {
                    i11 = b.f40493d[pKRBubbleRuleIntervalType.ordinal()];
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        return "";
                    }
                    if (longValue == 1) {
                        return z2.r("TXTCLI_1_player_before_the_moneyX_the_ELL_2", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                    }
                    return z2.r("TXTCLI_1_player_before_the_moneyX_the_ELL_4", String.valueOf(longValue), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                } else if (longValue == 1) {
                    return z2.r("TXTCLI_1_player_before_the_moneyX_the_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                } else {
                    return z2.r("TXTCLI_1_player_before_the_moneyX_the_ELL_3", String.valueOf(longValue), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                }
            } else {
                if (pKRBubbleRuleIntervalType != null) {
                    i11 = b.f40493d[pKRBubbleRuleIntervalType.ordinal()];
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        return "";
                    }
                    if (longValue == 1) {
                        return z2.r("TXTCLI_N0_players_before_the_moneyX_t_ELL_2", String.valueOf(bubbleRule.getThreshold()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                    }
                    return z2.r("TXTCLI_N0_players_before_the_moneyX_t_ELL_4", String.valueOf(bubbleRule.getThreshold()), String.valueOf(longValue), (String) null, (String) null, (String) null, 56, (Object) null);
                } else if (longValue == 1) {
                    return z2.r("TXTCLI_N0_players_before_the_moneyX_t_ELL_1", String.valueOf(bubbleRule.getThreshold()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                } else {
                    return z2.r("TXTCLI_N0_players_before_the_moneyX_t_ELL_3", String.valueOf(bubbleRule.getThreshold()), String.valueOf(longValue), (String) null, (String) null, (String) null, 56, (Object) null);
                }
            }
        } else if (i10 == 4) {
            if (pKRBubbleRuleIntervalType != null) {
                i11 = b.f40493d[pKRBubbleRuleIntervalType.ordinal()];
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    return "";
                }
                if (longValue == 1) {
                    return z2.r("TXTCLI_When_N0_players_remainX_the_le_ELL_2", String.valueOf(bubbleRule.getThreshold()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                }
                return z2.r("TXTCLI_When_N0_players_remainX_the_le_ELL_4", String.valueOf(bubbleRule.getThreshold()), String.valueOf(longValue), (String) null, (String) null, (String) null, 56, (Object) null);
            } else if (longValue == 1) {
                return z2.r("TXTCLI_When_N0_players_remainX_the_le_ELL_1", String.valueOf(bubbleRule.getThreshold()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
            } else {
                return z2.r("TXTCLI_When_N0_players_remainX_the_le_ELL_3", String.valueOf(bubbleRule.getThreshold()), String.valueOf(longValue), (String) null, (String) null, (String) null, 56, (Object) null);
            }
        } else if (i10 == 5) {
            if (pKRBubbleRuleIntervalType != null) {
                i11 = b.f40493d[pKRBubbleRuleIntervalType.ordinal()];
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    return "";
                }
                if (longValue == 1) {
                    return z2.r("TXTCLI_When_N0NN_of_players_remainX_t_ELL_1", String.valueOf(bubbleRule.getThreshold()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                }
                return z2.r("TXTCLI_When_N0NN_of_players_remainX_t_ELL_3", String.valueOf(bubbleRule.getThreshold()), String.valueOf(longValue), (String) null, (String) null, (String) null, 56, (Object) null);
            } else if (longValue == 1) {
                return z2.r("TXTCLI_When_N0NN_of_players_remainX_t_ELL", String.valueOf(bubbleRule.getThreshold()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
            } else {
                return z2.r("TXTCLI_When_N0NN_of_players_remainX_t_ELL_2", String.valueOf(bubbleRule.getThreshold()), String.valueOf(longValue), (String) null, (String) null, (String) null, 56, (Object) null);
            }
        } else {
            throw new r();
        }
    }

    @NotNull
    public final String D0() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return String.valueOf(((long) n22.getReentryDelta()) / 60);
        }
        return "";
    }

    @NotNull
    public final String D1() {
        return f1.l(C1(), e1.ALL, 0, 0, (q) null, false, 56, (Object) null);
    }

    public final boolean D2() {
        return v2() && I0() > a2() && I0() > Configuration.getServerTime();
    }

    @NotNull
    public final CharSequence E() {
        return f1.l(F(), O(), 2, 1, (q) null, false, 48, (Object) null);
    }

    @NotNull
    public final String E0() {
        if (F0() > 0) {
            return Translation.translate("TXTCLI_Late_Registration_available_fo_ELL", w1.L((long) F0(), false));
        }
        return "-";
    }

    @NotNull
    public final String E1() {
        return w1(true, true);
    }

    public final boolean E2() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getIsLateRegistrationOpen();
        }
        return false;
    }

    public final long F() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getBounty();
        }
        return 0;
    }

    public final int F0() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getLateRegDelta();
        }
        return 0;
    }

    @NotNull
    public final String F1() {
        return w1(true, false);
    }

    public final boolean F2() {
        return T2() || E2();
    }

    @NotNull
    public final CharSequence G() {
        return f1.l(H(), l1(), 2, 1, (q) null, false, 48, (Object) null);
    }

    @NotNull
    public final String G0() {
        long j10;
        if ((O1() & 128) != 0) {
            return z2.r("TXTCLI_Paused", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        if (!F2()) {
            return "";
        }
        if (J0()) {
            j10 = I0();
        } else {
            j10 = J1();
        }
        long j11 = j10;
        if (X2()) {
            return w1.Y(w1.f28803a, j11, true, false, 4, (Object) null);
        }
        return w1.N(j11 - a2(), false, 2, (Object) null);
    }

    @NotNull
    public final String G1() {
        boolean z10;
        String k12 = k1();
        if (k12.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return f1.l(H1(), e1.Companion.a(k12), 2, 1, (q) null, false, 48, (Object) null);
        }
        return "---";
    }

    public final boolean G2() {
        return (I0() != -1 || L2()) && (Y2() || H2());
    }

    public final long H() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getBountyPrizePool();
        }
        return 0;
    }

    @NotNull
    public final String H0() {
        String r10 = z2.r("TXTMOB_Late_Registration_ends_in", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String G0 = G0();
        return r10 + G0;
    }

    public final long H1() {
        TournamentProvider.StructureInfo structureInfo;
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider == null || (structureInfo = tournamentProvider.getStructureInfo()) == null) {
            return 0;
        }
        return structureInfo.getRebuyRake();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003e, code lost:
        if (r0.getType() == com.pokerstars.mppoker.PKRGameItemType.PKRIT_Tournament) goto L_0x002a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0026, code lost:
        if (0 == (r0.getTournVariantFlags() & ((long) ((com.pokerstars.mppoker.PKRTournVariants.PKRTV_SitAndGo.swigValue() | com.pokerstars.mppoker.PKRTournVariants.PKRTV_SpinAndGo.swigValue()) | com.pokerstars.mppoker.PKRTournVariants.PKRTV_SpinAndGoMax.swigValue())))) goto L_0x002a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean H2() {
        /*
            r9 = this;
            com.pokerstars.mppoker.TournamentProvider$Info r0 = r9.n2()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x002c
            long r3 = r0.getTournVariantFlags()
            r5 = 0
            com.pokerstars.mppoker.PKRTournVariants r0 = com.pokerstars.mppoker.PKRTournVariants.PKRTV_SitAndGo
            int r0 = r0.swigValue()
            com.pokerstars.mppoker.PKRTournVariants r7 = com.pokerstars.mppoker.PKRTournVariants.PKRTV_SpinAndGo
            int r7 = r7.swigValue()
            r0 = r0 | r7
            com.pokerstars.mppoker.PKRTournVariants r7 = com.pokerstars.mppoker.PKRTournVariants.PKRTV_SpinAndGoMax
            int r7 = r7.swigValue()
            r0 = r0 | r7
            long r7 = (long) r0
            long r3 = r3 & r7
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x0029
            goto L_0x002a
        L_0x0029:
            r1 = 0
        L_0x002a:
            r2 = r1
            goto L_0x0041
        L_0x002c:
            com.pokerstars.mppoker.BuyInProvider r0 = r9.Q()
            if (r0 == 0) goto L_0x0041
            com.pokerstars.mppoker.GameItem r0 = r0.getGameItem()
            if (r0 == 0) goto L_0x0041
            com.pokerstars.mppoker.PKRGameItemType r0 = r0.getType()
            com.pokerstars.mppoker.PKRGameItemType r3 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Tournament
            if (r0 != r3) goto L_0x0029
            goto L_0x002a
        L_0x0041:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.r0.H2():boolean");
    }

    @NotNull
    public final String I() {
        boolean z10;
        if (J() == PKRBreakType.PKRBT_Unknown.swigValue()) {
            return "---";
        }
        long p02 = p0();
        long n02 = n0();
        if (p02 <= 0) {
            if (n02 > 0) {
                p02 = n02;
            } else {
                p02 += 300;
            }
        }
        if (p02 < 3600) {
            z10 = true;
        } else {
            z10 = false;
        }
        return w1.L(p02, z10);
    }

    public final long I0() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getLateRegEnds();
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return 0;
        }
        return gameItem.getLateRegEnds();
    }

    @NotNull
    public final String I1() {
        String str;
        String str2;
        String valueOf = String.valueOf(z1() / 60);
        int c12 = c1();
        if (c12 == -1) {
            str = z2.r("TXTCLI_Unlimited_rebuys_XN0_chips_for_ELL", y1(), E1(), valueOf, (String) null, (String) null, 48, (Object) null);
        } else if (c12 == 0) {
            str = "---";
        } else if (c12 != 1) {
            str = z2.r("TXTCLI_Unlimited_rebuys_XN0_chips_for_ELL", y1(), E1(), valueOf, (String) null, (String) null, 48, (Object) null);
        } else {
            str = z2.r("TXTCLI_1_rebuy_XN0_chips_for_N1X_avai_ELL", y1(), E1(), valueOf, (String) null, (String) null, 48, (Object) null);
        }
        String r10 = z2.r("TXTCLI_Players_must_have_N0_chips_or__ELL", D1(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        if (B1() > 0) {
            str2 = z2.r("TXTCLI_N0_is_added_to_the_prize_poolX", F1(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        } else {
            str2 = z2.r("TXTCLI_N0_is_added_to_the_prize_poolX_ELL_1", F1(), G1(), (String) null, (String) null, (String) null, 56, (Object) null);
        }
        return str + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + r10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str2;
    }

    public final boolean I2() {
        Object obj;
        boolean z10;
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider != null) {
            if (!tournamentProvider.isInfoReady() || !tournamentProvider.isStructureInfoReady() || f40482f == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            obj = Boolean.valueOf(z10);
        } else {
            BuyInProvider Q = Q();
            if (Q != null) {
                obj = Q.getGameItem();
            } else {
                obj = null;
            }
        }
        if (obj != null) {
            return true;
        }
        return false;
    }

    public final int J() {
        PKRBreakType breakType;
        TournamentProvider.Info n22 = n2();
        if (n22 == null || (breakType = n22.getBreakType()) == null) {
            return PKRBreakType.PKRBT_Unknown.swigValue();
        }
        return breakType.swigValue();
    }

    public final boolean J0() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getIsLateRegistrationOpen();
        }
        return false;
    }

    public final long J1() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getReentryEnds();
        }
        return 0;
    }

    public final boolean J2() {
        return l0() > 1;
    }

    @NotNull
    public final String K() {
        long L = L() - u1();
        if (L == 0) {
            return z2.f31909a.d();
        }
        return f1.l(L, O(), 2, 1, (q) null, false, 48, (Object) null);
    }

    @NotNull
    public final String K0() {
        String str;
        if (T2() && !J0()) {
            str = "TXTMOB_Re_Entry_Period";
        } else if ((O1() & 128) != 0) {
            str = "TXTCLI_Late_RegX";
        } else {
            str = "TXTCLI_Late_Registration_ends";
        }
        return z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    @NotNull
    public final String K1() {
        String Y;
        if (!w2()) {
            return "";
        }
        long L1 = L1();
        if (0 >= L1 || n2() == null || (Y = w1.Y(w1.f28803a, L1, true, false, 4, (Object) null)) == null) {
            return "";
        }
        return Y;
    }

    public final boolean K2() {
        return p0() > 0;
    }

    public final long L() {
        GameItem gameItem;
        long rake;
        long minBuyIn;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            rake = n22.getRake();
            if (n22.getFppBuyIn() > 0) {
                minBuyIn = n22.getFppBuyIn();
            } else {
                minBuyIn = n22.getBuyIn();
            }
        } else {
            BuyInProvider Q = Q();
            if (Q == null || (gameItem = Q.getGameItem()) == null) {
                return 0;
            }
            rake = gameItem.getRake();
            if (gameItem.getFppBuyIn() > 0) {
                minBuyIn = gameItem.getFppBuyIn();
            } else {
                minBuyIn = gameItem.getMinBuyIn();
            }
        }
        return rake + minBuyIn;
    }

    @NotNull
    public final List<t0> L0() {
        return f40485i;
    }

    @NotNull
    public final CharSequence M(boolean z10, boolean z11, boolean z12) {
        boolean z13;
        Object obj;
        boolean z14;
        int i10;
        String str;
        boolean z15;
        long L = L();
        boolean c32 = c3();
        boolean z16 = true;
        int i11 = (L > 0 ? 1 : (L == 0 ? 0 : -1));
        if (i11 == 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        String str2 = null;
        if (c32) {
            if (!z13 && !d3()) {
                str2 = " + 🎟️";
            } else if (z13) {
                str2 = "🎟️";
            }
        }
        String str3 = str2;
        ArrayList arrayList = new ArrayList();
        if (z13) {
            if (str3 == null || str3.length() == 0) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (z15) {
                obj = z2.r("TXTCLI_Freeroll", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                arrayList.add(obj);
                if (!(str3 == null || str3.length() == 0)) {
                    z16 = false;
                }
                if (!z16 && !z13) {
                    arrayList.add(str3);
                }
                CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
                return TextUtils.concat((CharSequence[]) Arrays.copyOf(charSequenceArr, charSequenceArr.length));
            }
        }
        if (str3 == null || str3.length() == 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (z14 || !z13) {
            Integer c22 = c2();
            if (c22 != null) {
                i10 = c22.intValue();
            } else {
                i10 = 0;
            }
            if (c0() > 0) {
                if (z10) {
                    obj = c0() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + z2.r("TXTCLI_StarsCoin", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                } else {
                    obj = f1.p(f1.f31151a, f40477a.L(), (Set) null, false, 6, (Object) null);
                }
            } else if (!z12 || i10 <= 0 || i11 <= 0) {
                obj = f1.j(L, O(), 2, 1, q.f39874p0.c(), z11);
            } else {
                long j10 = (long) i10;
                long min = Math.min(L, j10);
                long max = Math.max(L - j10, 0);
                e1 O = O();
                q.a aVar = q.f39874p0;
                String j11 = f1.j(min, O, 2, 1, aVar.c(), z11);
                String j12 = f1.j(max, O(), 2, 1, aVar.c(), z11);
                if (max > 0) {
                    str = " + " + j12;
                } else {
                    str = "";
                }
                obj = z2.r("TXTINT_TN0", j11 + str, (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
            }
            arrayList.add(obj);
            z16 = false;
            arrayList.add(str3);
            CharSequence[] charSequenceArr2 = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            return TextUtils.concat((CharSequence[]) Arrays.copyOf(charSequenceArr2, charSequenceArr2.length));
        }
        obj = str3;
        arrayList.add(obj);
        z16 = false;
        arrayList.add(str3);
        CharSequence[] charSequenceArr22 = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        return TextUtils.concat((CharSequence[]) Arrays.copyOf(charSequenceArr22, charSequenceArr22.length));
    }

    public final boolean M0() {
        TournamentProvider.BuyInInfo buyInInfo = f40482f;
        if (buyInInfo != null) {
            return buyInInfo.getLimitImposed();
        }
        return false;
    }

    @NotNull
    public final h0 M1() {
        if (k2().containsKey(f40480d)) {
            return h0.DISABLED;
        }
        if (p2()) {
            return h0.TAKE_YOUR_SEAT;
        }
        if (f3() && r2()) {
            return h0.UNREGISTER;
        }
        if (f3() || e3() || (!S() && !Y2())) {
            return h0.DISABLED;
        }
        return h0.REGISTER;
    }

    public final boolean M2() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getIsPhaseFlightFinal();
        }
        return false;
    }

    public final long N0() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getLoBet();
        }
        return 0;
    }

    @NotNull
    public final List<TournamentProvider.Player> N1() {
        ArrayList arrayList = new ArrayList();
        long q02 = q0();
        for (long j10 = 0; j10 < q02; j10++) {
            TournamentProvider.Player h12 = h1(j10);
            if (h12 != null) {
                arrayList.add(h12);
            }
        }
        return arrayList;
    }

    public final boolean N2() {
        return 0 != (j2() & ((long) PKRTournVariants.PKRTV_Phase.swigValue()));
    }

    @NotNull
    public final e1 O() {
        if (c0() > 0) {
            return e1.FPP;
        }
        if (O2()) {
            return e1.PLAY;
        }
        return e1.Companion.a(V());
    }

    public final long O0() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getLowBetNext();
        }
        return 0;
    }

    public final boolean O2() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getIsPlayMoney();
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return false;
        }
        return gameItem.getIsPlayMoney();
    }

    @NotNull
    public final String P() {
        long L = L() - F();
        if (L == 0) {
            return z2.f31909a.d();
        }
        return f1.l(L, O(), 2, 1, (q) null, false, 48, (Object) null);
    }

    public final int P1() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getSatelliteCount();
        }
        return 0;
    }

    public final boolean P2() {
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider != null) {
            return tournamentProvider.isPlayerInfoReady();
        }
        return false;
    }

    @NotNull
    public final BigInteger Q1() {
        BigInteger bigInteger;
        GameItem gameItem;
        BigInteger satelliteTargetId;
        TournamentProvider.Info n22 = n2();
        if (n22 != null && (satelliteTargetId = n22.getSatelliteTargetId()) != null) {
            return satelliteTargetId;
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            bigInteger = null;
        } else {
            bigInteger = gameItem.getSatelliteTargetId();
        }
        if (bigInteger == null) {
            return BigInteger.ZERO;
        }
        return bigInteger;
    }

    public final boolean Q2() {
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider != null) {
            return tournamentProvider.isPlayerListReady();
        }
        return false;
    }

    @NotNull
    public final String R() {
        return M(true, true, true).toString();
    }

    public final short R0() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getMaxPerTable();
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return 0;
        }
        return gameItem.getMaxPerTable();
    }

    @NotNull
    public final String R1() {
        String str;
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 == null || (str = n22.getSatelliteTargetName()) == null) {
            BuyInProvider Q = Q();
            if (Q == null || (gameItem = Q.getGameItem()) == null) {
                str = null;
            } else {
                str = gameItem.getSatelliteTargetName();
            }
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final boolean R2() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getIsPwdProtected();
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return false;
        }
        return gameItem.getIsPwdProtected();
    }

    public final boolean S() {
        BuyInProvider.Info info;
        TournamentProvider.Info info2;
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider != null && (info2 = tournamentProvider.getInfo()) != null) {
            return info2.getCanRegister();
        }
        BuyInProvider Q = Q();
        if (Q == null || (info = Q.getInfo()) == null) {
            return true;
        }
        return info.getCanBuyIn();
    }

    public final long S0() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getMaxPlayers();
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return 0;
        }
        return gameItem.getMaxPlayers();
    }

    public final boolean S1() {
        return !B().isEmpty();
    }

    public final boolean S2() {
        if ((h2() > 0 || f2() > 0) && z1() > 0 && z1() + a2() > Configuration.getServerTime()) {
            return true;
        }
        return false;
    }

    public final short T() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getCurrBlindsLevel();
        }
        return 0;
    }

    public final long T0() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getMaxStack();
        }
        return 0;
    }

    public final boolean T1() {
        return B().size() > 3;
    }

    public final boolean T2() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getIsReentryOpen();
        }
        return false;
    }

    public final long U() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getCurrPlayers();
        }
        return 0;
    }

    public final long U0() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getMinPlayers();
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return 0;
        }
        return gameItem.getMinPlayers();
    }

    public final long U1() {
        int i10 = (S0() > 0 ? 1 : (S0() == 0 ? 0 : -1));
        long b02 = b0();
        return i10 != 0 ? b02 % S0() : b02;
    }

    public final boolean U2() {
        TournamentProvider.Info n22 = n2();
        if (n22 == null || n22.getReentryDelta() == 0 || n22.getReentryDelta() <= n22.getLateRegDelta()) {
            return false;
        }
        return true;
    }

    public final long V0() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getMinStack();
        }
        return 0;
    }

    @NotNull
    public final String V1(boolean z10) {
        return e0.g((PKRGameItemType) null, W1(), Z(), z10);
    }

    public final boolean V2() {
        return i2() == PKRTournStatus.PKRTS_Published;
    }

    public final long W() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getCurrPlayers();
        }
        return 0;
    }

    @NotNull
    public final String W0() {
        String str;
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 == null || (str = n22.getMobileName()) == null) {
            BuyInProvider Q = Q();
            if (Q == null || (gameItem = Q.getGameItem()) == null) {
                str = null;
            } else {
                str = gameItem.getMobileName();
            }
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final boolean W2() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getIsRestricted();
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return false;
        }
        return gameItem.getIsRestricted();
    }

    @NotNull
    public final String X() {
        for (u0 u0Var : q.E()) {
            List<String> list = f40484h;
            if (list != null) {
                for (String str : list) {
                    if (Intrinsics.a(u0Var.e(), str)) {
                        return str;
                    }
                }
                continue;
            }
        }
        return "";
    }

    @NotNull
    public final PKRMysteryBountyType X0() {
        TournamentProvider.Info n22 = n2();
        PKRMysteryBountyType mysteryBountyType = n22 != null ? n22.getMysteryBountyType() : null;
        return mysteryBountyType == null ? PKRMysteryBountyType.PKRMBT_None : mysteryBountyType;
    }

    public final int X1() {
        TournamentProvider.BuyInInfo buyInInfo = f40482f;
        if (buyInInfo != null) {
            return buyInInfo.getSpendAmount();
        }
        return 0;
    }

    public final boolean X2() {
        PKRTournStatus tournStatus;
        TournamentProvider.Info n22 = n2();
        if (n22 == null || (tournStatus = n22.getTournStatus()) == null || tournStatus != PKRTournStatus.PKRTS_Started) {
            return false;
        }
        return true;
    }

    public final TournamentProvider Y() {
        return f40481e;
    }

    @NotNull
    public final String Y0() {
        String str;
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 == null || (str = n22.getName()) == null) {
            BuyInProvider Q = Q();
            if (Q == null || (gameItem = Q.getGameItem()) == null) {
                str = null;
            } else {
                str = gameItem.getName();
            }
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final int Y1() {
        TournamentProvider.BuyInInfo buyInInfo = f40482f;
        if (buyInInfo != null) {
            return buyInInfo.getSpendLimit();
        }
        return 0;
    }

    public final boolean Y2() {
        return (j2() & ((long) PKRTournVariants.PKRTV_SitAndGo.swigValue())) != 0;
    }

    public final boolean Z0() {
        BuyInProvider.Info info;
        TournamentProvider.BuyInInfo buyInInfo = f40482f;
        if (buyInInfo != null) {
            return buyInInfo.getNeedTicket();
        }
        BuyInProvider Q = Q();
        if (Q == null || (info = Q.getInfo()) == null) {
            return false;
        }
        return info.getNeedTicket();
    }

    @NotNull
    public final String Z1() {
        if (((O1() | 2) & 64) != 0 || a2() == 0) {
            return "---";
        }
        return w1.Y(w1.f28803a, a2(), false, false, 6, (Object) null);
    }

    public final boolean Z2() {
        if (0 != (j2() & ((long) (PKRTournVariants.PKRTV_SitAndGo.swigValue() | PKRTournVariants.PKRTV_SpinAndGo.swigValue() | PKRTournVariants.PKRTV_SpinAndGoMax.swigValue())))) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String a0() {
        TournamentProvider.Info n22 = n2();
        String descrMessage = n22 != null ? n22.getDescrMessage() : null;
        return descrMessage == null ? "" : descrMessage;
    }

    public final long a1() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getNextLevelStart();
        }
        return 0;
    }

    public final long a2() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getStartTime();
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return 0;
        }
        return gameItem.getStartTime();
    }

    public final boolean a3() {
        return 0 != (j2() & ((long) PKRTournVariants.PKRTV_Satellite.swigValue()));
    }

    public final long b0() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getEntrants();
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return 0;
        }
        return gameItem.getEntrants();
    }

    public final int b1() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getNumAddons();
        }
        return 0;
    }

    @NotNull
    public final String b2() {
        String l10;
        TournamentProvider.Info n22 = n2();
        if (n22 == null || (l10 = f1.l(n22.getInitChips(), e1.ALL, 0, 0, (q) null, false, 56, (Object) null)) == null) {
            return "---";
        }
        return l10;
    }

    public final boolean b3() {
        return n2() != null;
    }

    public final long c0() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getFppBuyIn();
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return 0;
        }
        return gameItem.getFppBuyIn();
    }

    public final int c1() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getNumRebuys();
        }
        return 0;
    }

    public final Integer c2() {
        BuyInProvider.Info info;
        TournamentProvider.BuyInInfo buyInInfo = f40482f;
        if (buyInInfo != null) {
            return Integer.valueOf(buyInInfo.getTMoneyBalance());
        }
        BuyInProvider Q = Q();
        if (Q == null || (info = Q.getInfo()) == null) {
            return null;
        }
        return Integer.valueOf(info.getTMoneyBalance());
    }

    public final String d0() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return com.pokerstars.mf.w1.z(com.pokerstars.mf.w1.L(y7.e().h(t.f40507a.g(new v(n22), 2.0f))), "group");
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return null;
        }
        return p0.k(p0.f40305a, gameItem, 0.0f, 2, (Object) null);
    }

    @NotNull
    public final String d1() {
        int c12 = c1();
        if (c12 == -1) {
            return z2.r("TXTCLI_Unlimited_re_buys", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        if (c12 != 0) {
            return String.valueOf(c1());
        }
        return "---";
    }

    public final long d2() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getTimeBank();
        }
        return 0;
    }

    @NotNull
    public final String e0() {
        String str;
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 == null || (str = n22.getGameTypeName()) == null) {
            BuyInProvider Q = Q();
            if (Q == null || (gameItem = Q.getGameItem()) == null) {
                str = null;
            } else {
                str = gameItem.getGameTypeName();
            }
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    @NotNull
    public final String e2() {
        int O1 = O1() | 2;
        if (!A2()) {
            return g1.f31174a.b(O1);
        }
        String b10 = g1.f31174a.b(O1);
        return "⏱️ " + b10;
    }

    public final boolean e3() {
        return PKRTournStatus.PKRTS_Cancelled == i2();
    }

    public final int f0() {
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider != null) {
            return tournamentProvider.getCurrentPlayerIndex();
        }
        return -1;
    }

    public final long f1() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getFlightAlreadyPaid();
        }
        return 0;
    }

    public final long f2() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getTotalAddons();
        }
        return 0;
    }

    public final boolean f3() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getIsUserRegistered();
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return false;
        }
        return gameItem.getIsUserRegistered();
    }

    public final long g0() {
        int j02 = j0();
        VectorMultidayTourn m02 = m0();
        if (m02 == null || j02 < 0 || j02 >= m02.size()) {
            return 0;
        }
        return m02.get(j02).getDayOneStopValue() * ((long) 60);
    }

    public final int g1() {
        return B().size();
    }

    @NotNull
    public final CharSequence g2() {
        return f1.l(n1(), l1(), 2, 1, (q) null, false, 48, (Object) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0038, code lost:
        if (0 != (r0.getTournVariantFlags() & ((long) com.pokerstars.mppoker.PKRTournVariants.PKRTV_WinTheButton.swigValue()))) goto L_0x001c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0018, code lost:
        if (0 != (r0.getTournVariantFlags() & ((long) com.pokerstars.mppoker.PKRTournVariants.PKRTV_WinTheButton.swigValue()))) goto L_0x001c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean g3() {
        /*
            r9 = this;
            com.pokerstars.mppoker.TournamentProvider$Info r0 = r9.n2()
            r1 = 1
            r2 = 0
            r4 = 0
            if (r0 == 0) goto L_0x001e
            long r5 = r0.getTournVariantFlags()
            com.pokerstars.mppoker.PKRTournVariants r0 = com.pokerstars.mppoker.PKRTournVariants.PKRTV_WinTheButton
            int r0 = r0.swigValue()
            long r7 = (long) r0
            long r5 = r5 & r7
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 == 0) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r1 = 0
        L_0x001c:
            r4 = r1
            goto L_0x003b
        L_0x001e:
            com.pokerstars.mppoker.BuyInProvider r0 = r9.Q()
            if (r0 == 0) goto L_0x003b
            com.pokerstars.mppoker.GameItem r0 = r0.getGameItem()
            if (r0 == 0) goto L_0x003b
            long r5 = r0.getTournVariantFlags()
            com.pokerstars.mppoker.PKRTournVariants r0 = com.pokerstars.mppoker.PKRTournVariants.PKRTV_WinTheButton
            int r0 = r0.swigValue()
            long r7 = (long) r0
            long r5 = r5 & r7
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 == 0) goto L_0x001b
            goto L_0x001c
        L_0x003b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.r0.g3():boolean");
    }

    @NotNull
    public final String h0() {
        int j02 = j0();
        VectorMultidayTourn m02 = m0();
        if (m02 == null || j02 < 0 || j02 >= m02.size()) {
            return "";
        }
        return w1.N(m02.get(j02).getDayOneStopValue() * ((long) 60), false, 2, (Object) null);
    }

    public final TournamentProvider.Player h1(long j10) {
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider != null) {
            return tournamentProvider.getPlayer(j10);
        }
        return null;
    }

    public final long h2() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getTotalRebuys();
        }
        return 0;
    }

    public final boolean h3() {
        return !r.E(a0());
    }

    @NotNull
    public final String i0() {
        int i10;
        String str;
        StringBuilder sb2 = new StringBuilder("");
        VectorMultidayTourn m02 = m0();
        if (m02 != null && m02.size() > 0) {
            sb2.append(z2.r("TXTCLI_This_is_a_N0_day_eventX", String.valueOf(f40477a.l0()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
            int size = m02.size();
            int i11 = 0;
            while (i11 < size) {
                sb2.append("\n");
                int i12 = i11 + 1;
                sb2.append(z2.r("TXTCLI_Day_N0_breaks", String.valueOf(i12), (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
                sb2.append(": ");
                PKRMultidayTournProps props = m02.get(i11).getProps();
                if (props == null) {
                    i10 = -1;
                } else {
                    i10 = b.f40491b[props.ordinal()];
                }
                if (i10 == 1) {
                    str = z2.r("TXTCLI_After_N0_of_play", w1.N(m02.get(i11).getDayOneStopValue() * ((long) 60), false, 2, (Object) null), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                } else if (i10 == 2) {
                    str = z2.r("TXTCLI_When_N0_players_are_remaining", String.valueOf(m02.get(i11).getDayOneStopValue()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                } else if (i10 == 3) {
                    str = z2.r("TXTCLI_After_completing_Level_N0", String.valueOf(m02.get(i11).getDayOneStopValue()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                } else if (i10 != 4) {
                    str = "";
                } else {
                    str = z2.r("TXTCLI_When_in_the_money", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                }
                sb2.append(str);
                sb2.append("\n");
                sb2.append(z2.r("TXTCLI_Play_resumes", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                sb2.append(": ");
                sb2.append(w1.d(m02.get(i11).getDayTwoStart()));
                i11 = i12;
            }
        }
        return sb2.toString();
    }

    public final TournamentProvider.PlayerInfo i1() {
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider != null) {
            return tournamentProvider.getPlayerInfo();
        }
        return null;
    }

    public final boolean i3() {
        GameItem gameItem;
        VectorTournAward awards;
        VectorTournAward awards2;
        TournamentProvider.Info n22 = n2();
        if (n22 != null && (awards2 = n22.getAwards()) != null) {
            return awards2.isEmpty();
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null || (awards = gameItem.getAwards()) == null) {
            return false;
        }
        return awards.isEmpty();
    }

    public final int j0() {
        int i10;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            i10 = n22.getMultidayIndex();
        } else {
            i10 = 0;
        }
        return Math.max(0, i10);
    }

    public final String j1() {
        BuyInProvider.Info info;
        String preRegMessage;
        TournamentProvider.BuyInInfo buyInInfo = f40482f;
        if (buyInInfo != null && (preRegMessage = buyInInfo.getPreRegMessage()) != null) {
            return preRegMessage;
        }
        BuyInProvider Q = Q();
        if (Q == null || (info = Q.getInfo()) == null) {
            return null;
        }
        return info.getPreBuyInMessage();
    }

    public final long j2() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getTournVariantFlags();
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return 0;
        }
        return gameItem.getTournVariantFlags();
    }

    public final synchronized void j3(@NotNull String str, @NotNull a aVar) {
        ArrayDeque<d8> clone;
        ArrayDeque arrayDeque = e1().get(str);
        if (!(arrayDeque == null || (clone = arrayDeque.clone()) == null)) {
            for (d8 a10 : clone) {
                aVar.a(a10);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String k0() {
        /*
            r13 = this;
            int r0 = r13.j0()
            com.pokerstars.mppoker.VectorMultidayTourn r1 = r13.m0()
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x009d
            if (r0 < 0) goto L_0x0098
            int r3 = r1.size()
            if (r0 >= r3) goto L_0x0098
            com.pokerstars.mppoker.TournamentProvider$MultidayTourn r0 = r1.get((int) r0)
            long r3 = r0.getDayTwoStart()
            java.lang.String r7 = we.w1.a(r3)
            long r3 = r0.getDayTwoStart()
            java.lang.String r8 = we.w1.i(r3)
            com.pokerstars.mppoker.PKRMultidayTournProps r1 = r0.getProps()
            if (r1 != 0) goto L_0x0030
            r1 = -1
            goto L_0x0038
        L_0x0030:
            int[] r3 = vf.r0.b.f40491b
            int r1 = r1.ordinal()
            r1 = r3[r1]
        L_0x0038:
            r3 = 1
            r4 = 2
            if (r1 == r3) goto L_0x007d
            if (r1 == r4) goto L_0x0069
            r3 = 3
            if (r1 == r3) goto L_0x0055
            r0 = 4
            if (r1 == r0) goto L_0x0045
            goto L_0x0098
        L_0x0045:
            r0 = 0
            r9 = 0
            r10 = 0
            r11 = 56
            r12 = 0
            java.lang.String r5 = "TXTCLI_Tournament_breaks_when_in_the__ELL"
            r6 = r7
            r7 = r8
            r8 = r0
            java.lang.String r0 = com.pokerstars.mf.z2.r(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L_0x0099
        L_0x0055:
            long r0 = r0.getDayOneStopValue()
            java.lang.String r6 = java.lang.String.valueOf(r0)
            r9 = 0
            r10 = 0
            r11 = 48
            r12 = 0
            java.lang.String r5 = "TXTCLI_Tournament_breaks_after_level__ELL_2"
            java.lang.String r0 = com.pokerstars.mf.z2.r(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L_0x0099
        L_0x0069:
            long r0 = r0.getDayOneStopValue()
            java.lang.String r6 = java.lang.String.valueOf(r0)
            r9 = 0
            r10 = 0
            r11 = 48
            r12 = 0
            java.lang.String r5 = "TXTCLI_Tournament_breaks_when_N0_play_ELL_2"
            java.lang.String r0 = com.pokerstars.mf.z2.r(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L_0x0099
        L_0x007d:
            long r0 = r0.getDayOneStopValue()
            r3 = 60
            long r5 = (long) r3
            long r0 = r0 * r5
            r3 = 0
            r5 = 0
            java.lang.String r6 = we.w1.N(r0, r3, r4, r5)
            r9 = 0
            r10 = 0
            r11 = 48
            r12 = 0
            java.lang.String r5 = "TXTCLI_Tournament_breaks_after_N0_of__ELL_3"
            java.lang.String r0 = com.pokerstars.mf.z2.r(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L_0x0099
        L_0x0098:
            r0 = r2
        L_0x0099:
            if (r0 != 0) goto L_0x009c
            goto L_0x009d
        L_0x009c:
            r2 = r0
        L_0x009d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.r0.k0():java.lang.String");
    }

    @NotNull
    public final String k1() {
        String str;
        if (n2() != null) {
            r0 r0Var = f40477a;
            switch (b.f40492c[r0Var.o1().ordinal()]) {
                case 1:
                case 2:
                    str = e1.PLAY.getCode();
                    break;
                case 3:
                    str = e1.FPP.getCode();
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    str = r0Var.V();
                    break;
                default:
                    throw new r();
            }
            if (str != null) {
                return str;
            }
        }
        if (O2()) {
            return e1.PLAY.getCode();
        }
        return V();
    }

    @NotNull
    public final CharSequence k3(int i10) {
        if (B().size() <= i10) {
            return "";
        }
        q0 q0Var = B().get(i10);
        if (q0Var.c()) {
            return P0(g0.PRIZES, true, true, i10);
        }
        return f1.l(q0Var.a(), l1(), l1().isReal() ? 1 : 0, 1, (q) null, false, 48, (Object) null);
    }

    public final long l0() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getTotalDays();
        }
        return 0;
    }

    @NotNull
    public final e1 l1() {
        return e1.Companion.a(k1());
    }

    public final void l3(@NotNull String str) {
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider != null) {
            tournamentProvider.registerIn(str);
            return;
        }
        BuyInProvider Q = Q();
        if (Q != null) {
            Q.buyIn(L(), str);
        }
    }

    public final void m(@NotNull String str, @NotNull d8 d8Var) {
        t3(str);
        if (e1().containsKey(str)) {
            ArrayDeque arrayDeque = e1().get(str);
            if (arrayDeque != null) {
                arrayDeque.addLast(d8Var);
            }
        } else {
            HashMap<String, ArrayDeque<d8>> e12 = e1();
            ArrayDeque arrayDeque2 = new ArrayDeque(1);
            arrayDeque2.addLast(d8Var);
            e12.put(str, arrayDeque2);
        }
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider != null && tournamentProvider.isInfoReady()) {
            d8Var.d();
        }
    }

    public final VectorMultidayTourn m0() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getMultidayDayInfo();
        }
        return null;
    }

    @NotNull
    public final CharSequence m1() {
        return f1.l(n1() - H(), l1(), 2, 1, (q) null, false, 48, (Object) null);
    }

    @NotNull
    public final BigInteger m2() {
        TournamentProvider.Info n22 = n2();
        BigInteger tournamentId = n22 != null ? n22.getTournamentId() : null;
        return tournamentId == null ? BigInteger.ZERO : tournamentId;
    }

    public final long n0() {
        boolean z10;
        TournamentProvider.Info n22;
        int J = J();
        boolean z11 = false;
        if (J == PKRBreakType.PKRBT_EveryEvenHour.swigValue() || J == PKRBreakType.PKRBT_EveryHour.swigValue()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || J == PKRBreakType.PKRBT_EveryOddHour.swigValue()) {
            z11 = true;
        }
        if (!z11 || (n22 = n2()) == null) {
            return 0;
        }
        long nextBreak = n22.getNextBreak();
        g1 g1Var = g1.f31174a;
        return g1Var.a(nextBreak) - g1Var.a(Configuration.getServerTime());
    }

    public final long n1() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getPrizePool();
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return 0;
        }
        return gameItem.getPrizePool();
    }

    public final TournamentProvider.Info n2() {
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider == null || !tournamentProvider.isInfoReady()) {
            return null;
        }
        return tournamentProvider.getInfo();
    }

    public final void n3(@NotNull String str, @NotNull d8 d8Var) {
        if (e1().containsKey(str)) {
            ArrayDeque arrayDeque = e1().get(str);
            if (arrayDeque != null) {
                arrayDeque.remove(d8Var);
                if (arrayDeque.isEmpty()) {
                    r0 r0Var = f40477a;
                    r0Var.e1().remove(str);
                    r0Var.o3(str);
                    return;
                }
                return;
            }
            return;
        }
        o3(str);
    }

    @NotNull
    public final String o() {
        return w1.g(a2(), Configuration.getServerTime());
    }

    public final long o0() {
        int i10;
        int j02 = j0();
        VectorMultidayTourn m02 = m0();
        if (m02 == null || m02.size() <= 0 || j02 - 1 >= m02.size() || j02 <= 0) {
            return 0;
        }
        return m02.get(i10).getDayTwoStart();
    }

    public final long p() {
        TournamentProvider.StructureInfo structureInfo;
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider == null || (structureInfo = tournamentProvider.getStructureInfo()) == null) {
            return 0;
        }
        return structureInfo.getAddonChips();
    }

    public final long p0() {
        boolean z10;
        TournamentProvider.Info n22;
        int J = J();
        boolean z11 = false;
        if (J == PKRBreakType.PKRBT_EveryEvenHour.swigValue() || J == PKRBreakType.PKRBT_EveryHour.swigValue()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || J == PKRBreakType.PKRBT_EveryOddHour.swigValue()) {
            z11 = true;
        }
        if (!z11 || (n22 = n2()) == null) {
            return 0;
        }
        long currentBreakStop = n22.getCurrentBreakStop();
        if (currentBreakStop <= 0) {
            return 0;
        }
        g1 g1Var = g1.f31174a;
        return g1Var.a(currentBreakStop) - g1Var.a(Configuration.getServerTime());
    }

    @NotNull
    public final String p1(@NotNull g0 g0Var, boolean z10) {
        boolean z11;
        int i10 = b.f40492c[o1().ordinal()];
        if (i10 == 6 || i10 == 8 || i10 == 10) {
            z11 = true;
        } else {
            z11 = false;
        }
        String Q0 = Q0(this, g0Var, z10, false, 0, 12, (Object) null);
        if (!z11 || g0Var == g0.FIRST) {
            return Q0;
        }
        String r10 = z2.r("TXTCLI_Cash", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        return Q0 + " + " + r10;
    }

    public final boolean p2() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getUserCanSitAtTable();
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return false;
        }
        return gameItem.getIsUserRegistered();
    }

    public final long p3() {
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider != null) {
            return tournamentProvider.requestBuyInInfo();
        }
        return 0;
    }

    @NotNull
    public final String q() {
        return f1.l(p(), e1.ALL, 0, 0, (q) null, false, 56, (Object) null);
    }

    public final long q0() {
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider != null) {
            return tournamentProvider.getPlayerListSize();
        }
        return 0;
    }

    public final boolean q2(@NotNull String str) {
        TournamentProvider.Info info;
        TournamentProvider tournamentProvider = o2().get(str);
        if (tournamentProvider == null || (info = tournamentProvider.getInfo()) == null) {
            return false;
        }
        return info.getUserCanSitAtTable();
    }

    public final long q3() {
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider != null) {
            return tournamentProvider.requestBuyInInfoMultiEntry();
        }
        return 0;
    }

    public final long r() {
        TournamentProvider.StructureInfo structureInfo;
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider == null || (structureInfo = tournamentProvider.getStructureInfo()) == null) {
            return 0;
        }
        return structureInfo.getAddonMaxChips();
    }

    @NotNull
    public final List<Pair<CharSequence, CharSequence>> r0() {
        List<? extends Pair<? extends CharSequence, ? extends CharSequence>> list = f40483g;
        if (list == null) {
            return u2(B());
        }
        return list;
    }

    public final boolean r1() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null && n22.getProgressiveKnockout() > 0) {
            return true;
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return false;
        }
        return gameItem.getProgressiveKnockout();
    }

    public final boolean r2() {
        BuyInProvider.Info info;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getUserCanUnregister();
        }
        BuyInProvider Q = Q();
        if (Q == null || (info = Q.getInfo()) == null) {
            return false;
        }
        return info.getCanLeave();
    }

    @NotNull
    public final String s() {
        return f1.l(r(), e1.ALL, 0, 0, (q) null, false, 56, (Object) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0020, code lost:
        if (r2 == null) goto L_0x0022;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String s0() {
        /*
            r9 = this;
            long r0 = r9.t0()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x003c
            com.pokerstars.mppoker.TournamentProvider$Info r2 = r9.n2()
            if (r2 == 0) goto L_0x0022
            com.pokerstars.mppoker.PKRGameItemType r2 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Tournament
            vf.r0 r3 = f40477a
            java.lang.String r4 = r3.k1()
            com.pokerstars.mppoker.PKRPrizeUnit r3 = r3.o1()
            com.pokerstars.mf.e1 r2 = vf.a.a(r2, r4, r3)
            if (r2 != 0) goto L_0x0030
        L_0x0022:
            com.pokerstars.mppoker.PKRGameItemType r2 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SitAndGo
            java.lang.String r3 = r9.k1()
            com.pokerstars.mppoker.PKRPrizeUnit r4 = r9.o1()
            com.pokerstars.mf.e1 r2 = vf.a.a(r2, r3, r4)
        L_0x0030:
            r3 = 2
            r4 = 1
            r5 = 0
            r6 = 0
            r7 = 48
            r8 = 0
            java.lang.String r0 = com.pokerstars.mf.f1.l(r0, r2, r3, r4, r5, r6, r7, r8)
            goto L_0x003e
        L_0x003c:
            java.lang.String r0 = "---"
        L_0x003e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.r0.s0():java.lang.String");
    }

    public final boolean s2() {
        TournamentProvider.StructureInfo structureInfo;
        VectorTournamentProviderBubbleRule bubbleRules;
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider == null || (structureInfo = tournamentProvider.getStructureInfo()) == null || (bubbleRules = structureInfo.getBubbleRules()) == null) {
            return false;
        }
        return !bubbleRules.isEmpty();
    }

    public final void s3(@NotNull List<t0> list) {
        f40485i = list;
    }

    @NotNull
    public final String t() {
        return w1(false, true);
    }

    public final long t0() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getGuaranteedPrizePool();
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return 0;
        }
        return gameItem.getPrizePool();
    }

    @NotNull
    public final String t1() {
        boolean z10;
        if (k1().length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || (O2() && O() == e1.PLAY)) {
            return f1.l(u1(), O(), 2, 1, (q) null, false, 48, (Object) null);
        }
        return "---";
    }

    public final boolean t2() {
        return x() && (B().isEmpty() ^ true);
    }

    @NotNull
    public final String u() {
        String str;
        if (x2()) {
            str = z2.r("TXTCLI_1_add_on_XN0_chips_for_N1X_ava_ELL_1", q(), t(), (String) null, (String) null, (String) null, 56, (Object) null);
        } else {
            str = z2.r("TXTCLI_1_add_on_XN0_chips_for_N1X_ava_ELL", q(), t(), (String) null, (String) null, (String) null, 56, (Object) null);
        }
        if (r() <= 0) {
            return str;
        }
        String r10 = z2.r("TXTCLI_Players_must_have_N0_chips_or__ELL_1", s(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        return str + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + r10;
    }

    public final boolean u0() {
        return b1() > 0;
    }

    public final long u1() {
        GameItem gameItem;
        long rake;
        TournamentProvider.Info n22 = n2();
        if (n22 == null) {
            BuyInProvider Q = Q();
            if (Q == null || (gameItem = Q.getGameItem()) == null || gameItem.getFppBuyIn() > 0) {
                return 0;
            }
            rake = gameItem.getRake();
        } else if (n22.getFppBuyIn() > 0) {
            return 0;
        } else {
            rake = n22.getRake();
        }
        return rake;
    }

    public final void u3(String str) {
        Long l10;
        if (str != null) {
            TournamentProvider tournamentProvider = f40477a.o2().get(str);
            if (tournamentProvider != null) {
                l10 = Long.valueOf(tournamentProvider.sitAtTable());
            } else {
                l10 = null;
            }
            if (l10 != null) {
                return;
            }
        }
        TournamentProvider tournamentProvider2 = f40481e;
        if (tournamentProvider2 != null) {
            tournamentProvider2.sitAtTable();
        }
    }

    public final long v() {
        GameItem gameItem;
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getAnte();
        }
        BuyInProvider Q = Q();
        if (Q == null || (gameItem = Q.getGameItem()) == null) {
            return 0;
        }
        return gameItem.getAnte();
    }

    public final boolean v0() {
        PKRBuyInMoneyInfo pKRBuyInMoneyInfo = PKRBuyInMoneyInfo.PKRBMI_EnoughMoney;
        TournamentProvider.BuyInInfo buyInInfo = f40482f;
        return pKRBuyInMoneyInfo == (buyInInfo != null ? buyInInfo.getBuyInMoneyInfo() : null);
    }

    public final int v1() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getReEntryAllowed();
        }
        return 0;
    }

    public final boolean v2() {
        PKRTournStatus tournStatus;
        TournamentProvider.Info n22 = n2();
        if (n22 == null || (tournStatus = n22.getTournStatus()) == null || tournStatus.compareTo(PKRTournStatus.PKRTS_Started) > 0) {
            return false;
        }
        return true;
    }

    public final long w() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getAnteNext();
        }
        return 0;
    }

    public final boolean w0() {
        PKRBuyInMoneyInfo pKRBuyInMoneyInfo;
        BuyInProvider.Info info;
        PKRBuyInMoneyInfo buyInMoneyInfo;
        TournamentProvider.BuyInInfo buyInInfo = f40482f;
        if (buyInInfo == null || (buyInMoneyInfo = buyInInfo.getBuyInMoneyInfo()) == null) {
            BuyInProvider Q = Q();
            if (Q == null || (info = Q.getInfo()) == null) {
                pKRBuyInMoneyInfo = null;
            } else {
                pKRBuyInMoneyInfo = info.getBuyInMoneyInfo();
            }
            if (pKRBuyInMoneyInfo == PKRBuyInMoneyInfo.PKRBMI_EnoughMoneyInOtherCurrencies) {
                return true;
            }
            return false;
        } else if (buyInMoneyInfo == PKRBuyInMoneyInfo.PKRBMI_EnoughMoneyInOtherCurrencies) {
            return true;
        } else {
            return false;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0040, code lost:
        if (r0.getIsRegistrationOpen() == false) goto L_0x0026;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0022, code lost:
        if (r0.getRegStarts() > com.pokerstars.mpsrv.Configuration.getServerTime()) goto L_0x0026;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean w2() {
        /*
            r7 = this;
            com.pokerstars.mppoker.TournamentProvider$Info r0 = r7.n2()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0028
            vf.r0 r3 = f40477a
            boolean r4 = r3.H2()
            if (r4 == 0) goto L_0x0025
            com.pokerstars.mppoker.PKRTournStatus r3 = r3.i2()
            com.pokerstars.mppoker.PKRTournStatus r4 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Published
            if (r3 != r4) goto L_0x0025
            long r3 = r0.getRegStarts()
            long r5 = com.pokerstars.mpsrv.Configuration.getServerTime()
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r1 = 0
        L_0x0026:
            r2 = r1
            goto L_0x0043
        L_0x0028:
            com.pokerstars.mppoker.BuyInProvider r0 = r7.Q()
            if (r0 == 0) goto L_0x0043
            com.pokerstars.mppoker.GameItem r0 = r0.getGameItem()
            if (r0 == 0) goto L_0x0043
            com.pokerstars.mppoker.PKRTournStatus r3 = r0.getTournStatus()
            com.pokerstars.mppoker.PKRTournStatus r4 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Published
            if (r3 != r4) goto L_0x0025
            boolean r0 = r0.getIsRegistrationOpen()
            if (r0 != 0) goto L_0x0025
            goto L_0x0026
        L_0x0043:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.r0.w2():boolean");
    }

    public final void w3(long j10) {
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider != null) {
            tournamentProvider.subscribePlayerList(j10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0017, code lost:
        if ((r0 != null && r0.getAreAwardsFinal()) != false) goto L_0x0019;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean x() {
        /*
            r3 = this;
            com.pokerstars.mppoker.TournamentProvider$Info r0 = r3.n2()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0019
            com.pokerstars.mppoker.TournamentProvider$Info r0 = r3.n2()
            if (r0 == 0) goto L_0x0016
            boolean r0 = r0.getAreAwardsFinal()
            if (r0 != r1) goto L_0x0016
            r0 = 1
            goto L_0x0017
        L_0x0016:
            r0 = 0
        L_0x0017:
            if (r0 == 0) goto L_0x0020
        L_0x0019:
            boolean r0 = r3.i3()
            if (r0 != 0) goto L_0x0020
            goto L_0x0021
        L_0x0020:
            r1 = 0
        L_0x0021:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.r0.x():boolean");
    }

    public final boolean x0() {
        TournamentProvider.Info n22 = n2();
        if (n22 != null) {
            return n22.getHasNextBlindsLevel();
        }
        return false;
    }

    public final long x1() {
        TournamentProvider.StructureInfo structureInfo;
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider == null || (structureInfo = tournamentProvider.getStructureInfo()) == null) {
            return 0;
        }
        return structureInfo.getRebuyChips();
    }

    public final boolean x2() {
        PKRBreakType breakType;
        TournamentProvider.Info n22 = n2();
        if (n22 == null || (breakType = n22.getBreakType()) == null || breakType == PKRBreakType.PKRBT_Unknown) {
            return false;
        }
        return true;
    }

    public final void x3() {
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider != null) {
            tournamentProvider.unregister();
            return;
        }
        BuyInProvider Q = Q();
        if (Q != null) {
            Q.leave();
        }
    }

    public final Long y() {
        BuyInProvider.Info info;
        TournamentProvider.BuyInInfo buyInInfo = f40482f;
        if (buyInInfo != null) {
            return Long.valueOf(buyInInfo.getAvailChips());
        }
        BuyInProvider Q = Q();
        if (Q == null || (info = Q.getInfo()) == null) {
            return null;
        }
        return Long.valueOf(info.getAvailChips());
    }

    public final boolean y0() {
        return c1() != 0;
    }

    @NotNull
    public final String y1() {
        return f1.l(x1(), e1.ALL, 0, 0, (q) null, false, 56, (Object) null);
    }

    public final boolean y2() {
        PKRTournStatus tournStatus;
        TournamentProvider.Info n22 = n2();
        if (n22 == null || (tournStatus = n22.getTournStatus()) == null || tournStatus != PKRTournStatus.PKRTS_Closed) {
            return false;
        }
        return true;
    }

    public final void y3(@NotNull String str) {
        TournamentProvider tournamentProvider = o2().get(str);
        if (tournamentProvider != null) {
            tournamentProvider.unregister();
        }
    }

    public final boolean z() {
        return (f40482f == null && Q() == null) ? false : true;
    }

    public final boolean z0() {
        BuyInProvider.Info info;
        TournamentProvider.BuyInInfo buyInInfo = f40482f;
        if (buyInInfo != null) {
            return buyInInfo.getHasTicket();
        }
        BuyInProvider Q = Q();
        if (Q == null || (info = Q.getInfo()) == null) {
            return false;
        }
        return info.getHasTicket();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getStructureInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long z1() {
        /*
            r4 = this;
            com.pokerstars.mppoker.TournamentProvider r0 = f40481e
            if (r0 == 0) goto L_0x000f
            com.pokerstars.mppoker.TournamentProvider$StructureInfo r0 = r0.getStructureInfo()
            if (r0 == 0) goto L_0x000f
            long r0 = r0.getRebuyEnd()
            goto L_0x0011
        L_0x000f:
            r0 = 0
        L_0x0011:
            r2 = 60
            long r2 = r2 * r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vf.r0.z1():long");
    }

    public final boolean z2() {
        PKRTournStatus tournStatus;
        TournamentProvider.Info n22 = n2();
        if (n22 == null || (tournStatus = n22.getTournStatus()) == null || tournStatus != PKRTournStatus.PKRTS_Closed) {
            return false;
        }
        return true;
    }

    public final void z3() {
        TournamentProvider tournamentProvider = f40481e;
        if (tournamentProvider != null) {
            tournamentProvider.unsubscribePlayerList();
        }
    }
}
