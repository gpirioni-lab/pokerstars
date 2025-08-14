package cf;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.c8;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.t9;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.PKRGameItemType;
import com.pokerstars.mppoker.PKRPotStructure;
import com.pokerstars.mppoker.PKRPrizeUnit;
import com.pokerstars.mppoker.PKRTournStatus;
import com.pokerstars.mppoker.PKRTournVariants;
import com.pokerstars.mppoker.VectorTournAward;
import com.pokerstars.mpsrv.Translation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.k1;
import ld.m1;
import le.u0;
import ln.c1;
import ln.i;
import ln.k2;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;
import vf.e0;
import vf.f0;
import vf.q;
import we.p1;
import we.r;

public abstract class h extends RecyclerView.f0 implements t9 {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final a f29656p = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final PKRTournStatus[] f29657q = {PKRTournStatus.PKRTS_SeatsAvail, PKRTournStatus.PKRTS_Started, PKRTournStatus.PKRTS_Closed, PKRTournStatus.PKRTS_Cancelled, PKRTournStatus.PKRTS_RegistrationPaused};
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f29658d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f29659e;

    /* renamed from: f  reason: collision with root package name */
    private final ImageView f29660f;

    /* renamed from: g  reason: collision with root package name */
    private WeakReference<b> f29661g;

    /* renamed from: h  reason: collision with root package name */
    private GameItem f29662h;

    /* renamed from: i  reason: collision with root package name */
    private JsonObject f29663i;

    /* renamed from: j  reason: collision with root package name */
    private m0 f29664j;

    /* renamed from: k  reason: collision with root package name */
    private final ImageView f29665k;

    /* renamed from: l  reason: collision with root package name */
    private final View f29666l;

    /* renamed from: m  reason: collision with root package name */
    private final TextView f29667m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f29668n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f29669o;

    public static final class a {

        /* renamed from: cf.h$a$a  reason: collision with other inner class name */
        public /* synthetic */ class C0469a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f29670a;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ int[] f29671b;

            /* renamed from: c  reason: collision with root package name */
            public static final /* synthetic */ int[] f29672c;

            /* JADX WARNING: Can't wrap try/catch for region: R(39:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|25|26|27|28|29|30|31|32|33|34|(2:35|36)|37|39|40|41|42|43|44|45|46|47|48|49|50|51|53) */
            /* JADX WARNING: Can't wrap try/catch for region: R(40:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|25|26|27|28|29|30|31|32|33|34|(2:35|36)|37|39|40|41|42|43|44|45|46|47|48|49|50|51|53) */
            /* JADX WARNING: Can't wrap try/catch for region: R(42:0|(2:1|2)|3|5|6|7|9|10|11|(2:13|14)|15|(2:17|18)|19|21|22|23|25|26|27|28|29|30|31|32|33|34|(2:35|36)|37|39|40|41|42|43|44|45|46|47|48|49|50|51|53) */
            /* JADX WARNING: Can't wrap try/catch for region: R(43:0|(2:1|2)|3|5|6|7|9|10|11|(2:13|14)|15|(2:17|18)|19|21|22|23|25|26|27|28|29|30|31|32|33|34|35|36|37|39|40|41|42|43|44|45|46|47|48|49|50|51|53) */
            /* JADX WARNING: Can't wrap try/catch for region: R(45:0|1|2|3|5|6|7|9|10|11|(2:13|14)|15|17|18|19|21|22|23|25|26|27|28|29|30|31|32|33|34|35|36|37|39|40|41|42|43|44|45|46|47|48|49|50|51|53) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x004e */
            /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0056 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x005e */
            /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0066 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x006e */
            /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x0087 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x008f */
            /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x0097 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x009f */
            /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x00a7 */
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
                    com.pokerstars.mppoker.PKRPrizeUnit r3 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_SeatPlus     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    r3 = 3
                    com.pokerstars.mppoker.PKRPrizeUnit r4 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Ticket     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    r4 = 4
                    com.pokerstars.mppoker.PKRPrizeUnit r5 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_TicketPlus     // Catch:{ NoSuchFieldError -> 0x002b }
                    int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                    r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
                L_0x002b:
                    r5 = 5
                    com.pokerstars.mppoker.PKRPrizeUnit r6 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_Package     // Catch:{ NoSuchFieldError -> 0x0034 }
                    int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                    r0[r6] = r5     // Catch:{ NoSuchFieldError -> 0x0034 }
                L_0x0034:
                    r6 = 6
                    com.pokerstars.mppoker.PKRPrizeUnit r7 = com.pokerstars.mppoker.PKRPrizeUnit.PKRPU_PackagePlus     // Catch:{ NoSuchFieldError -> 0x003d }
                    int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                    r0[r7] = r6     // Catch:{ NoSuchFieldError -> 0x003d }
                L_0x003d:
                    f29670a = r0
                    com.pokerstars.mppoker.PKRTournStatus[] r0 = com.pokerstars.mppoker.PKRTournStatus.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.pokerstars.mppoker.PKRTournStatus r7 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Published     // Catch:{ NoSuchFieldError -> 0x004e }
                    int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                    r0[r7] = r1     // Catch:{ NoSuchFieldError -> 0x004e }
                L_0x004e:
                    com.pokerstars.mppoker.PKRTournStatus r7 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_SeatsAvail     // Catch:{ NoSuchFieldError -> 0x0056 }
                    int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x0056 }
                    r0[r7] = r2     // Catch:{ NoSuchFieldError -> 0x0056 }
                L_0x0056:
                    com.pokerstars.mppoker.PKRTournStatus r7 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Started     // Catch:{ NoSuchFieldError -> 0x005e }
                    int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x005e }
                    r0[r7] = r3     // Catch:{ NoSuchFieldError -> 0x005e }
                L_0x005e:
                    com.pokerstars.mppoker.PKRTournStatus r7 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Closed     // Catch:{ NoSuchFieldError -> 0x0066 }
                    int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x0066 }
                    r0[r7] = r4     // Catch:{ NoSuchFieldError -> 0x0066 }
                L_0x0066:
                    com.pokerstars.mppoker.PKRTournStatus r7 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Cancelled     // Catch:{ NoSuchFieldError -> 0x006e }
                    int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                    r0[r7] = r5     // Catch:{ NoSuchFieldError -> 0x006e }
                L_0x006e:
                    com.pokerstars.mppoker.PKRTournStatus r7 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_RegistrationPaused     // Catch:{ NoSuchFieldError -> 0x0076 }
                    int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x0076 }
                    r0[r7] = r6     // Catch:{ NoSuchFieldError -> 0x0076 }
                L_0x0076:
                    f29671b = r0
                    com.pokerstars.mppoker.PKRGameItemType[] r0 = com.pokerstars.mppoker.PKRGameItemType.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.pokerstars.mppoker.PKRGameItemType r7 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Table     // Catch:{ NoSuchFieldError -> 0x0087 }
                    int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x0087 }
                    r0[r7] = r1     // Catch:{ NoSuchFieldError -> 0x0087 }
                L_0x0087:
                    com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_RingGame     // Catch:{ NoSuchFieldError -> 0x008f }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008f }
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x008f }
                L_0x008f:
                    com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SitAndGo     // Catch:{ NoSuchFieldError -> 0x0097 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0097 }
                    r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0097 }
                L_0x0097:
                    com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Tournament     // Catch:{ NoSuchFieldError -> 0x009f }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009f }
                    r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x009f }
                L_0x009f:
                    com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SpinAndGo     // Catch:{ NoSuchFieldError -> 0x00a7 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a7 }
                    r0[r1] = r5     // Catch:{ NoSuchFieldError -> 0x00a7 }
                L_0x00a7:
                    com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_ProgressivePlus     // Catch:{ NoSuchFieldError -> 0x00af }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00af }
                    r0[r1] = r6     // Catch:{ NoSuchFieldError -> 0x00af }
                L_0x00af:
                    f29672c = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: cf.h.a.C0469a.<clinit>():void");
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final CharSequence a(String str, CharSequence charSequence, JsonObject jsonObject) {
            String str2;
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(charSequence)) {
                return null;
            }
            Set<CharacterStyle> b02 = com.pokerstars.casinog.views.d.f30691a.b0(w1.u(jsonObject, "label"));
            if (w1.I(jsonObject.get("twoLines"), false)) {
                str2 = "\n";
            } else {
                str2 = StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
            }
            return TextUtils.concat(new CharSequence[]{p1.d(str + str2, b02), charSequence});
        }

        private final long b(PKRGameItemType pKRGameItemType, long j10, long j11) {
            int i10 = C0469a.f29672c[pKRGameItemType.ordinal()];
            return (i10 == 5 || i10 == 6) ? j11 : j10;
        }

        public final CharSequence c(@NotNull PKRGameItemType pKRGameItemType, boolean z10, boolean z11, long j10, @NotNull JsonObject jsonObject) {
            String str;
            Set<CharacterStyle> b02 = com.pokerstars.casinog.views.d.f30691a.b0(w1.u(jsonObject, "integers"));
            switch (C0469a.f29672c[pKRGameItemType.ordinal()]) {
                case 1:
                case 2:
                    str = "TXTMOB_Cash_Game";
                    break;
                case 3:
                    str = "TXTCLI_Sit_X_Go";
                    break;
                case 4:
                    str = "TXTCLI_Tournament";
                    break;
                case 5:
                    if (!g(PKRTournVariants.PKRTV_SpinAndGoMax, j10)) {
                        if (!g(PKRTournVariants.PKRTV_SpinAndGoFlash, j10)) {
                            str = "TXTCLI_Spin_X_Go";
                            break;
                        } else {
                            str = "TXTMOB_Spin_X_Go_Flash";
                            break;
                        }
                    } else {
                        str = "TXTMOB_Spin_X_Go_Max";
                        break;
                    }
                case 6:
                    str = f0.f40194a.g();
                    break;
                default:
                    str = "";
                    break;
            }
            return p1.d(z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), b02);
        }

        public final CharSequence d(@NotNull PKRGameItemType pKRGameItemType, long j10, long j11, @NotNull String str, @NotNull PKRPrizeUnit pKRPrizeUnit, @NotNull JsonObject jsonObject) {
            CharSequence charSequence;
            String str2;
            String str3;
            JsonObject jsonObject2 = jsonObject;
            long b10 = b(pKRGameItemType, j10, j11);
            Set<CharacterStyle> b02 = com.pokerstars.casinog.views.d.f30691a.b0(w1.u(jsonObject2, "integers"));
            String r10 = z2.r("TXTCLI_Prize_Pool", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            boolean z10 = true;
            if (pKRPrizeUnit != PKRPrizeUnit.PKRPU_Unknown && !e0.E(pKRPrizeUnit)) {
                if (b10 != 1) {
                    z10 = false;
                }
                int[] iArr = C0469a.f29670a;
                switch (iArr[pKRPrizeUnit.ordinal()]) {
                    case 1:
                    case 2:
                        if (!z10) {
                            str2 = "TXTCLI_N0_Seats";
                            break;
                        } else {
                            str2 = "TXTCLI_1_Seat";
                            break;
                        }
                    case 3:
                    case 4:
                        if (!z10) {
                            str2 = "TXTCLI_N0_Tickets";
                            break;
                        } else {
                            str2 = "TXTCLI_1_Ticket";
                            break;
                        }
                    case 5:
                    case 6:
                        if (!z10) {
                            str2 = "TXTCLI_N0_Packages";
                            break;
                        } else {
                            str2 = "TXTCLI_1_Package";
                            break;
                        }
                    default:
                        str2 = null;
                        break;
                }
                String str4 = str2;
                String str5 = "";
                if (str4 == null) {
                    str3 = str5;
                } else if (z10) {
                    str3 = z2.r(str4, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                } else {
                    str3 = z2.r(str4, String.valueOf(b10), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                }
                int i10 = iArr[pKRPrizeUnit.ordinal()];
                if (i10 == 2 || i10 == 4 || i10 == 6) {
                    str5 = " + 💵";
                }
                charSequence = p1.d(str3 + str5, b02);
            } else if (0 < b10) {
                e1 a10 = e1.Companion.a(str);
                charSequence = f0.f40194a.b(b10, a10, a10.isReal() ^ true ? 1 : 0, jsonObject);
            } else {
                charSequence = p1.d("TBD", b02);
            }
            return a(r10, charSequence, jsonObject2);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:18:0x004e, code lost:
            r11 = r0;
            r13 = r7;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0050, code lost:
            r5 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0051, code lost:
            r7 = com.pokerstars.mf.z2.r(r13, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 62, (java.lang.Object) null);
            r10 = we.w1.f28803a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0067, code lost:
            if (r10.x(r0) != false) goto L_0x0071;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x006d, code lost:
            if (r22 != com.pokerstars.mppoker.PKRTournStatus.PKRTS_Published) goto L_0x0073;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x006f, code lost:
            r0 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0071, code lost:
            r1 = r22;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0073, code lost:
            r0 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0078, code lost:
            if (r7.length() != 0) goto L_0x007b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x007b, code lost:
            r8 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x007c, code lost:
            if (r8 != false) goto L_0x0080;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x007e, code lost:
            if (r0 == false) goto L_0x0098;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x0080, code lost:
            if (r0 == false) goto L_0x0085;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x0082, code lost:
            r0 = "TXTCLI_Start_Time";
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x0085, code lost:
            r0 = "TXTCLI_Time";
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x0087, code lost:
            r7 = com.pokerstars.mf.z2.r(r0, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 62, (java.lang.Object) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x009e, code lost:
            switch(r4[r22.ordinal()]) {
                case 1: goto L_0x00c4;
                case 2: goto L_0x00c4;
                case 3: goto L_0x00c4;
                case 4: goto L_0x00b5;
                case 5: goto L_0x00b5;
                case 6: goto L_0x00a2;
                default: goto L_0x00a1;
            };
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x00a2, code lost:
            r6 = com.pokerstars.mf.z2.r("TXTCLI_Paused", (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 62, (java.lang.Object) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:39:0x00b5, code lost:
            r6 = com.pokerstars.mf.z2.r("TXTCLI_Completed", (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 62, (java.lang.Object) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x00c4, code lost:
            r6 = we.w1.Y(r10, r11, r5, false, 4, (java.lang.Object) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x00d7, code lost:
            return a(r7, we.p1.d(r6, r3), r2);
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.CharSequence e(@org.jetbrains.annotations.NotNull com.pokerstars.mppoker.PKRTournStatus r22, long r23, long r25, @org.jetbrains.annotations.NotNull com.google.gson.JsonObject r27) {
            /*
                r21 = this;
                r0 = r23
                r2 = r27
                com.pokerstars.casinog.views.d r3 = com.pokerstars.casinog.views.d.f30691a
                java.lang.String r4 = "integers"
                com.google.gson.JsonObject r4 = com.pokerstars.mf.w1.u(r2, r4)
                java.util.Set r3 = r3.b0(r4)
                int[] r4 = cf.h.a.C0469a.f29671b
                int r5 = r22.ordinal()
                r5 = r4[r5]
                java.lang.String r6 = ""
                java.lang.String r7 = "TXTCLI_Late_RegX"
                r8 = 1
                r9 = 0
                switch(r5) {
                    case 1: goto L_0x004c;
                    case 2: goto L_0x0049;
                    case 3: goto L_0x002a;
                    case 4: goto L_0x0027;
                    case 5: goto L_0x0024;
                    case 6: goto L_0x004e;
                    default: goto L_0x0021;
                }
            L_0x0021:
                r11 = r0
                r13 = r6
                goto L_0x0050
            L_0x0024:
                java.lang.String r7 = "TXTCLI_Cancelled"
                goto L_0x004e
            L_0x0027:
                java.lang.String r7 = "TXTCLI_Status"
                goto L_0x004e
            L_0x002a:
                r10 = 0
                int r5 = (r25 > r10 ? 1 : (r25 == r10 ? 0 : -1))
                if (r5 == 0) goto L_0x003e
                int r5 = (r0 > r25 ? 1 : (r0 == r25 ? 0 : -1))
                if (r5 >= 0) goto L_0x003e
                long r10 = com.pokerstars.mpsrv.Configuration.getServerTime()
                int r5 = (r10 > r25 ? 1 : (r10 == r25 ? 0 : -1))
                if (r5 >= 0) goto L_0x003e
                r5 = 1
                goto L_0x003f
            L_0x003e:
                r5 = 0
            L_0x003f:
                if (r5 == 0) goto L_0x0046
                r11 = r25
                r13 = r7
                r5 = 1
                goto L_0x0051
            L_0x0046:
                java.lang.String r7 = "TXTCLI_Running"
                goto L_0x004e
            L_0x0049:
                java.lang.String r7 = "TXTCLI_Seating"
                goto L_0x004e
            L_0x004c:
                java.lang.String r7 = "TXTCLI_Starts_in"
            L_0x004e:
                r11 = r0
                r13 = r7
            L_0x0050:
                r5 = 0
            L_0x0051:
                r14 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 62
                r20 = 0
                java.lang.String r7 = com.pokerstars.mf.z2.r(r13, r14, r15, r16, r17, r18, r19, r20)
                we.w1 r10 = we.w1.f28803a
                boolean r0 = r10.x(r0)
                if (r0 != 0) goto L_0x0071
                com.pokerstars.mppoker.PKRTournStatus r0 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Published
                r1 = r22
                if (r1 != r0) goto L_0x0073
                r0 = 1
                goto L_0x0074
            L_0x0071:
                r1 = r22
            L_0x0073:
                r0 = 0
            L_0x0074:
                int r13 = r7.length()
                if (r13 != 0) goto L_0x007b
                goto L_0x007c
            L_0x007b:
                r8 = 0
            L_0x007c:
                if (r8 != 0) goto L_0x0080
                if (r0 == 0) goto L_0x0098
            L_0x0080:
                if (r0 == 0) goto L_0x0085
                java.lang.String r0 = "TXTCLI_Start_Time"
                goto L_0x0087
            L_0x0085:
                java.lang.String r0 = "TXTCLI_Time"
            L_0x0087:
                r13 = r0
                r14 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 62
                r20 = 0
                java.lang.String r7 = com.pokerstars.mf.z2.r(r13, r14, r15, r16, r17, r18, r19, r20)
            L_0x0098:
                int r0 = r22.ordinal()
                r0 = r4[r0]
                switch(r0) {
                    case 1: goto L_0x00c4;
                    case 2: goto L_0x00c4;
                    case 3: goto L_0x00c4;
                    case 4: goto L_0x00b5;
                    case 5: goto L_0x00b5;
                    case 6: goto L_0x00a2;
                    default: goto L_0x00a1;
                }
            L_0x00a1:
                goto L_0x00cd
            L_0x00a2:
                r14 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 62
                r20 = 0
                java.lang.String r13 = "TXTCLI_Paused"
                java.lang.String r6 = com.pokerstars.mf.z2.r(r13, r14, r15, r16, r17, r18, r19, r20)
                goto L_0x00cd
            L_0x00b5:
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 62
                r15 = 0
                java.lang.String r8 = "TXTCLI_Completed"
                java.lang.String r6 = com.pokerstars.mf.z2.r(r8, r9, r10, r11, r12, r13, r14, r15)
                goto L_0x00cd
            L_0x00c4:
                r14 = 0
                r15 = 4
                r16 = 0
                r13 = r5
                java.lang.String r6 = we.w1.Y(r10, r11, r13, r14, r15, r16)
            L_0x00cd:
                android.text.SpannableString r0 = we.p1.d(r6, r3)
                r1 = r21
                java.lang.CharSequence r0 = r1.a(r7, r0, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: cf.h.a.e(com.pokerstars.mppoker.PKRTournStatus, long, long, com.google.gson.JsonObject):java.lang.CharSequence");
        }

        public final CharSequence f(@NotNull PKRGameItemType pKRGameItemType, long j10, long j11, @NotNull String str, @NotNull String str2, @NotNull VectorTournAward vectorTournAward, @NotNull JsonObject jsonObject) {
            String str3;
            CharSequence d10;
            JsonObject jsonObject2 = jsonObject;
            long b10 = b(pKRGameItemType, j10, j11);
            e1 a10 = e1.Companion.a(str);
            Set<CharacterStyle> b02 = com.pokerstars.casinog.views.d.f30691a.b0(w1.u(jsonObject2, "integers"));
            String f10 = p1.f(z2.r("TXTCLI_win_up_to", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            boolean z10 = true;
            boolean z11 = !a10.isReal();
            if (!vectorTournAward.isEmpty()) {
                str3 = vectorTournAward.get(0).toString();
            } else {
                str3 = str2;
            }
            if (str3.length() <= 0) {
                z10 = false;
            }
            if (z10) {
                d10 = p1.d(str3, b02);
            } else if (0 < b10) {
                d10 = f0.f40194a.b(b10, a10, z11 ? 1 : 0, jsonObject);
            } else {
                d10 = p1.d("TBD", b02);
            }
            return a(f10, d10, jsonObject2);
        }

        public final boolean g(@NotNull PKRTournVariants pKRTournVariants, long j10) {
            return (j10 & ((long) pKRTournVariants.swigValue())) != 0;
        }

        public final boolean h(@NotNull PKRTournStatus pKRTournStatus) {
            return m.z(h.f29657q, pKRTournStatus);
        }
    }

    public interface b {
        void a(@NotNull GameItem gameItem);
    }

    public static final class c extends h.b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final List<GameItem> f29673a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<GameItem> f29674b;

        public c(@NotNull List<? extends GameItem> list, @NotNull List<? extends GameItem> list2) {
            this.f29673a = list;
            this.f29674b = list2;
        }

        public boolean areContentsTheSame(int i10, int i11) {
            return this.f29674b.get(i10).areContentsTheSame(this.f29673a.get(i11));
        }

        public boolean areItemsTheSame(int i10, int i11) {
            return this.f29674b.get(i10).areItemsTheSame(this.f29673a.get(i11));
        }

        public int getNewListSize() {
            return this.f29673a.size();
        }

        public int getOldListSize() {
            return this.f29674b.size();
        }
    }

    protected static final class d {

        /* renamed from: a  reason: collision with root package name */
        private xe.b f29675a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<CharSequence> f29676b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private int f29677c;

        public final xe.b a() {
            return this.f29675a;
        }

        @NotNull
        public final List<CharSequence> b() {
            return this.f29676b;
        }

        public final int c() {
            return this.f29677c;
        }

        public final void d(xe.b bVar) {
            this.f29675a = bVar;
        }

        public final void e(int i10) {
            this.f29677c = i10;
        }
    }

    public /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f29678a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.pokerstars.mppoker.PKRGameItemType[] r0 = com.pokerstars.mppoker.PKRGameItemType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Table     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_RingGame     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f29678a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: cf.h.e.<clinit>():void");
        }
    }

    static final class f extends t implements Function1<String, String> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f29679l = new f();

        f() {
            super(1);
        }

        @NotNull
        public final String invoke(@NotNull String str) {
            return r.B(str, "nl tempest hold'em", true) ? "NL Tempest" : str;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.views.viewholders.AbstractPokerItemViewHolder$updateViewFromBackground$1", f = "AbstractPokerItemViewHolder.kt", l = {328}, m = "invokeSuspend")
    static final class g extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f29680q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ h f29681r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ boolean f29682s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ boolean f29683t;

        @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.views.viewholders.AbstractPokerItemViewHolder$updateViewFromBackground$1$viewLabels$1", f = "AbstractPokerItemViewHolder.kt", l = {}, m = "invokeSuspend")
        static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super d>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f29684q;

            /* renamed from: r  reason: collision with root package name */
            private /* synthetic */ Object f29685r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ h f29686s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ boolean f29687t;

            /* renamed from: u  reason: collision with root package name */
            final /* synthetic */ boolean f29688u;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(h hVar, boolean z10, boolean z11, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f29686s = hVar;
                this.f29687t = z10;
                this.f29688u = z11;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                a aVar = new a(this.f29686s, this.f29687t, this.f29688u, dVar);
                aVar.f29685r = obj;
                return aVar;
            }

            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super d> dVar) {
                return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f29684q == 0) {
                    u.b(obj);
                    return this.f29686s.H((m0) this.f29685r, this.f29687t, this.f29688u);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(h hVar, boolean z10, boolean z11, kotlin.coroutines.d<? super g> dVar) {
            super(2, dVar);
            this.f29681r = hVar;
            this.f29682s = z10;
            this.f29683t = z11;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new g(this.f29681r, this.f29682s, this.f29683t, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((g) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f29680q;
            if (i10 == 0) {
                u.b(obj);
                k2 c10 = c1.c();
                a aVar = new a(this.f29681r, this.f29682s, this.f29683t, (kotlin.coroutines.d<? super a>) null);
                this.f29680q = 1;
                obj = i.g(c10, aVar, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.f29681r.Y((d) obj, this.f29682s, this.f29683t);
            this.f29681r.S((m0) null);
            return Unit.f39065a;
        }
    }

    public h(@NotNull View view, @NotNull String str, @NotNull String str2) {
        super(view);
        this.f29658d = str;
        this.f29659e = str2;
        this.f29660f = (ImageView) view.findViewById(m1.f26671f6);
        this.f29665k = (ImageView) view.findViewById(m1.overlay_image);
        this.f29666l = view.findViewById(m1.tickets_image);
        this.f29667m = (TextView) view.findViewById(m1.badge_container);
        JsonObject L = w1.L(y7.e().h(str2));
        this.f29663i = L;
        if (L != null) {
            com.pokerstars.casinog.views.d.K(view, L);
        }
    }

    private final void A(JsonObject jsonObject, GameItem gameItem, String[] strArr, xe.b bVar) {
        boolean z10;
        String h10 = e0.h(gameItem.getType(), gameItem.getSpeed(), gameItem.getCustomSpeedName(), false, 8, (Object) null);
        if (h10.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (!m.z(strArr, h10.toLowerCase(Locale.ROOT))) {
                JsonObject jsonObject2 = jsonObject;
                r(this, h10, w1.u(jsonObject, "speed"), bVar, (String) null, 8, (Object) null);
            }
        }
    }

    private final void B(GameItem gameItem) {
        int i10;
        List<u0> E = q.E();
        ArrayList arrayList = new ArrayList(s.u(E, 10));
        for (u0 e10 : E) {
            arrayList.add(e10.e());
        }
        boolean z10 = !z.n0(gameItem.getTicketNames(), arrayList).isEmpty();
        View view = this.f29666l;
        if (view != null) {
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            view.setVisibility(i10);
        }
    }

    private final void C(JsonObject jsonObject, long j10, xe.b bVar) {
        if (f29656p.g(PKRTournVariants.PKRTV_WinTheButton, j10)) {
            r(this, Translation.translate("TXTCLI_Win_the_Button"), w1.u(jsonObject, "flags"), bVar, (String) null, 8, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void E(h hVar, GameItem gameItem, View view) {
        b bVar;
        WeakReference<b> weakReference = hVar.f29661g;
        if (weakReference != null && (bVar = weakReference.get()) != null) {
            bVar.a(gameItem);
        }
    }

    private final void G() {
        if (!this.f29668n || !this.f29669o) {
            c8.f31045a.d(this);
        } else {
            c8.f31045a.b(this);
        }
    }

    /* access modifiers changed from: private */
    public final d H(m0 m0Var, boolean z10, boolean z11) {
        GameItem gameItem;
        JsonElement jsonElement;
        d dVar = new d();
        if (n0.h(m0Var) && (gameItem = this.f29662h) != null) {
            I(gameItem, dVar, z10, z11);
            if (n0.h(m0Var) && !z10 && !z11) {
                dVar.d(new xe.b(ld.f0.y0()));
                JsonObject u10 = w1.u(this.f29663i, "tile");
                JsonObject jsonObject = this.f29663i;
                if (jsonObject != null) {
                    jsonElement = jsonObject.get("badges-filter");
                } else {
                    jsonElement = null;
                }
                String[] F = p1.F(w1.O(jsonElement, ""), "|");
                xe.b a10 = dVar.a();
                if (a10 != null) {
                    if (!n0.h(m0Var)) {
                        return dVar;
                    }
                    C(u10, gameItem.getTournVariantFlags(), a10);
                    if (!n0.h(m0Var)) {
                        return dVar;
                    }
                    v(u10, gameItem.getTournVariantFlags(), F, a10, gameItem.getProgressiveKnockout());
                    if (!n0.h(m0Var)) {
                        return dVar;
                    }
                    A(u10, gameItem, F, a10);
                    if (!n0.h(m0Var)) {
                        return dVar;
                    }
                    p(u10, gameItem.getAnte(), gameItem.getType(), a10);
                }
                xe.b a11 = dVar.a();
                if (a11 == null || !n0.h(m0Var)) {
                    return dVar;
                }
                u(u10, gameItem.getHiBet(), gameItem.getMaxBuyIn(), gameItem.getPotStructure(), a11);
                if (!n0.h(m0Var)) {
                    return dVar;
                }
                t(u10, gameItem.getClubId(), a11);
                if (!n0.h(m0Var)) {
                    return dVar;
                }
                s(u10, gameItem.getCap(), a11);
                if (!n0.h(m0Var)) {
                    return dVar;
                }
                z(u10, gameItem.getMaxPerTable(), a11);
                if (!n0.h(m0Var)) {
                    return dVar;
                }
                y(u10, gameItem.getNumReentries(), a11);
                if (!n0.h(m0Var)) {
                    return dVar;
                }
                w(u10, gameItem.getGameTypeName(), F, a11);
            }
        }
        return dVar;
    }

    private final int J(boolean z10, boolean z11) {
        return z10 ? k1.ic_no_entry : z11 ? k1.ic_announced : k1.ic_password_protected;
    }

    private final boolean L(PKRGameItemType pKRGameItemType) {
        int i10 = e.f29678a[pKRGameItemType.ordinal()];
        return i10 == 1 || i10 == 2;
    }

    private final void W(boolean z10, boolean z11) {
        m0 m0Var = this.f29664j;
        if (m0Var != null) {
            n0.e(m0Var, (CancellationException) null, 1, (Object) null);
        }
        m0 b10 = n0.b();
        this.f29664j = b10;
        if (b10 != null) {
            y1 unused = k.d(b10, (CoroutineContext) null, (o0) null, new g(this, z10, z11, (kotlin.coroutines.d<? super g>) null), 3, (Object) null);
        }
    }

    static /* synthetic */ void X(h hVar, boolean z10, boolean z11, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            if ((i10 & 2) != 0) {
                z11 = false;
            }
            hVar.W(z10, z11);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateViewFromBackground");
    }

    private final void p(JsonObject jsonObject, long j10, PKRGameItemType pKRGameItemType, xe.b bVar) {
        if (L(pKRGameItemType) && 0 < j10) {
            r(this, "Ante", w1.u(jsonObject, "flags"), bVar, (String) null, 8, (Object) null);
        }
    }

    private final void q(String str, JsonObject jsonObject, xe.b bVar, String str2) {
        Context context;
        Context context2;
        boolean z10;
        int i10;
        JsonObject jsonObject2 = jsonObject;
        String str3 = str2;
        f fVar = f.f29679l;
        float J = w1.J(jsonObject2.get("fontSize"), 10.0f);
        com.pokerstars.casinog.views.d dVar = com.pokerstars.casinog.views.d.f30691a;
        String O = w1.O(jsonObject2.get(StyleConstants.PropertyNames.FONT), "poker");
        TextView textView = this.f29667m;
        if (textView == null || (context = textView.getContext()) == null) {
            context = ld.f0.y0();
        }
        Typeface i02 = dVar.i0(O, context);
        TextView textView2 = this.f29667m;
        if (textView2 == null || (context2 = textView2.getContext()) == null) {
            context2 = ld.f0.y0();
        }
        xe.a aVar = new xe.a(context2, (String) fVar.invoke(str), true, (int) J, i02, false, 32, (DefaultConstructorMarker) null);
        boolean z11 = true;
        if (str3 == null || str2.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            int d02 = dVar.d0(str3);
            aVar.b(d02);
            if (r.f28771a.d(d02)) {
                i10 = -16777216;
            } else {
                i10 = -1;
            }
            aVar.d(i10);
        } else {
            String N = w1.N(jsonObject2.get("bgnd"));
            if (N == null || !r.R(N, StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX, false, 2, (Object) null)) {
                z11 = false;
            }
            if (z11) {
                aVar.b(dVar.d0(N));
            }
            if (jsonObject2.has("color")) {
                aVar.d(dVar.c0(jsonObject2.get("color")));
            }
        }
        bVar.b(aVar);
    }

    static /* synthetic */ void r(h hVar, String str, JsonObject jsonObject, xe.b bVar, String str2, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 8) != 0) {
                str2 = null;
            }
            hVar.q(str, jsonObject, bVar, str2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addBadge");
    }

    private final void s(JsonObject jsonObject, long j10, xe.b bVar) {
        if (0 < j10) {
            r(this, "Cap", w1.u(jsonObject, "flags"), bVar, (String) null, 8, (Object) null);
        }
    }

    private final void t(JsonObject jsonObject, long j10, xe.b bVar) {
        boolean z10;
        q qVar = q.f40310c;
        if (qVar.K(s.a1(this.f29658d, "poker-", (String) null, 2, (Object) null)) || qVar.I(s.a1(this.f29658d, "poker-", (String) null, 2, (Object) null))) {
            vf.e eVar = vf.e.f40132a;
            String b10 = eVar.b(j10);
            String c10 = eVar.c(j10);
            JsonObject u10 = w1.u(jsonObject, "flags");
            if (b10.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                q(b10, u10, bVar, c10);
            }
        }
    }

    private final void u(JsonObject jsonObject, long j10, long j11, PKRPotStructure pKRPotStructure, xe.b bVar) {
        if (e0.C(pKRPotStructure, j10, j11)) {
            r(this, "Deep", w1.u(jsonObject, "flags"), bVar, (String) null, 8, (Object) null);
        }
    }

    private final void v(JsonObject jsonObject, long j10, String[] strArr, xe.b bVar, boolean z10) {
        String[] strArr2 = strArr;
        JsonObject jsonObject2 = jsonObject;
        JsonObject u10 = w1.u(jsonObject, "flags");
        for (Map.Entry next : e0.f40137a.c().entrySet()) {
            long longValue = ((Number) next.getKey()).longValue();
            String str = (String) next.getValue();
            if ((j10 & longValue) != 0 && !m.z(strArr2, str.toLowerCase(Locale.ROOT))) {
                JsonObject F = w1.F(u10, w1.u(u10, str));
                if (longValue != 4 || !z10) {
                    r(this, str, F, bVar, (String) null, 8, (Object) null);
                }
            }
        }
        if (z10 && !m.z(strArr2, "pko")) {
            r(this, "pko", u10, bVar, (String) null, 8, (Object) null);
        }
    }

    private final void w(JsonObject jsonObject, String str, String[] strArr, xe.b bVar) {
        if (!m.z(strArr, str.toLowerCase(Locale.ROOT))) {
            r(this, str, w1.u(jsonObject, WebComponentsConstants.GAME), bVar, (String) null, 8, (Object) null);
        }
    }

    private final void x(GameItem gameItem) {
        boolean z10;
        int i10 = 0;
        if (gameItem.getTournStatus() != PKRTournStatus.PKRTS_Published || gameItem.getIsRegistrationOpen()) {
            z10 = false;
        } else {
            z10 = true;
        }
        boolean M = q.f40310c.M(gameItem.getBuyInType());
        ImageView imageView = this.f29665k;
        if (imageView != null) {
            if (z10 || gameItem.getIsPwdProtected() || M) {
                ImageView imageView2 = this.f29665k;
                if (imageView2 != null) {
                    imageView2.setImageResource(J(M, z10));
                }
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
        }
    }

    private final void y(JsonObject jsonObject, int i10, xe.b bVar) {
        if (i10 > 0) {
            r(this, "Re-entry", w1.u(jsonObject, "flags"), bVar, (String) null, 8, (Object) null);
        }
    }

    private final void z(JsonObject jsonObject, int i10, xe.b bVar) {
        String str;
        if (i10 == 2) {
            str = "Heads up";
        } else {
            str = i10 + "-max";
        }
        r(this, str, w1.u(jsonObject, "seats"), bVar, (String) null, 8, (Object) null);
    }

    public void D(@NotNull GameItem gameItem, @NotNull b bVar) {
        this.f29662h = gameItem;
        this.f29661g = new WeakReference<>(bVar);
        JsonObject jsonObject = this.f29663i;
        if (jsonObject != null) {
            M(gameItem, jsonObject);
        }
        this.itemView.setOnClickListener(new g(this, gameItem));
    }

    public void F() {
        GameItem gameItem = this.f29662h;
        if (gameItem != null) {
            O(gameItem);
        }
    }

    /* access modifiers changed from: protected */
    public abstract void I(@NotNull GameItem gameItem, @NotNull d dVar, boolean z10, boolean z11);

    /* access modifiers changed from: protected */
    public final JsonObject K() {
        return this.f29663i;
    }

    public void M(@NotNull GameItem gameItem, @NotNull JsonObject jsonObject) {
        N(jsonObject);
        x(gameItem);
        B(gameItem);
        X(this, false, false, 3, (Object) null);
        U(gameItem);
    }

    /* access modifiers changed from: protected */
    public final void N(@NotNull JsonObject jsonObject) {
        we.o0.s(we.o0.f28741a, this.f29660f, w1.z(jsonObject, "img"), we.o0.c(0L), (Function1) null, 0, false, false, 120, (Object) null);
    }

    public abstract void O(@NotNull GameItem gameItem);

    public void P() {
        this.f29668n = true;
        G();
    }

    public void Q() {
        this.f29668n = false;
        G();
    }

    public void R() {
    }

    /* access modifiers changed from: protected */
    public final void S(m0 m0Var) {
        this.f29664j = m0Var;
    }

    public void T(boolean z10) {
        this.f29669o = z10;
        G();
    }

    /* access modifiers changed from: protected */
    public abstract void U(@NotNull GameItem gameItem);

    /* access modifiers changed from: protected */
    public final void V() {
        if (this.f29664j == null) {
            W(true, true);
        }
    }

    /* access modifiers changed from: protected */
    public void Y(@NotNull d dVar, boolean z10, boolean z11) {
        TextView textView;
        if (!z10 && !z11 && (textView = this.f29667m) != null) {
            CharSequence a10 = dVar.a();
            if (a10 == null) {
                a10 = "";
            }
            textView.setText(a10);
        }
    }
}
