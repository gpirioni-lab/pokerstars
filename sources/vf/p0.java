package vf;

import com.google.gson.JsonElement;
import com.pokerstars.casinog.fragments.j7;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.GameManager;
import com.pokerstars.mppoker.PKRGameItemType;
import com.pokerstars.mppoker.PKRMessageActionType;
import com.pokerstars.mppoker.PKRMessageType;
import com.pokerstars.mppoker.PKRTableBuyInType;
import com.pokerstars.mppoker.PKRTournGroupTypes;
import com.pokerstars.mppoker.PKRTournVariants;
import com.pokerstars.mppoker.VectorMessageAction;
import com.pokerstars.mppoker.VectorString;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class p0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final p0 f40305a = new p0();

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f40306a;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.pokerstars.mppoker.PKRMessageType[] r0 = com.pokerstars.mppoker.PKRMessageType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRMessageType r1 = com.pokerstars.mppoker.PKRMessageType.PKRM_Warning     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mppoker.PKRMessageType r1 = com.pokerstars.mppoker.PKRMessageType.PKRM_Error     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.pokerstars.mppoker.PKRMessageType r1 = com.pokerstars.mppoker.PKRMessageType.PKRM_Info     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.pokerstars.mppoker.PKRMessageType r1 = com.pokerstars.mppoker.PKRMessageType.PKRM_AMLSuspended     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.pokerstars.mppoker.PKRMessageType r1 = com.pokerstars.mppoker.PKRMessageType.PKRM_GeoComply     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f40306a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vf.p0.a.<clinit>():void");
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ GameManager.Message f40307l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ long f40308m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(GameManager.Message message, long j10) {
            super(0);
            this.f40307l = message;
            this.f40308m = j10;
        }

        @NotNull
        public final String invoke() {
            long messageId = this.f40307l.getMessageId();
            long j10 = this.f40308m;
            return "Ignore message " + messageId + " for " + j10 + " as it's already presented or pending";
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f40309l = new c();

        c() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "PKR - Invalid code path should be taken";
        }
    }

    private p0() {
    }

    @NotNull
    public static final String d(long j10, long j11) {
        return "MfInGameDialog-Game" + j10 + "-Message" + j11;
    }

    @NotNull
    public static final Pair<ArrayList<MessageBoxFragment.AlertScreenButton>, ArrayList<GameManager.MessageAction>> e(long j10, @NotNull GameManager.Message message) {
        boolean z10;
        int size = message.getActions().size();
        ArrayList arrayList = new ArrayList(size);
        ArrayList arrayList2 = new ArrayList(size);
        if (message.getType() == PKRMessageType.PKRM_TournKick) {
            z10 = true;
        } else {
            z10 = false;
        }
        for (int i10 = 0; i10 < size; i10++) {
            GameManager.MessageAction messageAction = message.getActions().get(i10);
            arrayList2.add(i10, new MessageBoxFragment.AlertScreenButton(messageAction.getTitle(), new o0(j10, message, messageAction, z10)));
            arrayList.add(i10, messageAction);
        }
        return new Pair<>(arrayList2, arrayList);
    }

    /* access modifiers changed from: private */
    public static final void f(long j10, GameManager.Message message, GameManager.MessageAction messageAction, boolean z10) {
        k0.o(j10, message.getMessageId(), messageAction.getActionId(), z10);
    }

    public static /* synthetic */ String k(p0 p0Var, GameItem gameItem, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 2.0f;
        }
        return p0Var.j(gameItem, f10);
    }

    public static /* synthetic */ String m(p0 p0Var, GameItem gameItem, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 2.0f;
        }
        return p0Var.l(gameItem, f10);
    }

    public static final void n(long j10, long j11) {
        g3.i(d(j10, j11), (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
    }

    private final void o(long j10, GameManager.Message message) {
        boolean z10;
        String str;
        String str2;
        GameItem gameItem;
        PKRGameItemType pKRGameItemType;
        boolean z11;
        boolean z12;
        String str3;
        String str4;
        boolean z13;
        long j11 = j10;
        GameManager.Message message2 = message;
        String d10 = d(j11, message.getMessageId());
        if (g3.W(d10)) {
            a3.v(a3.f30956a, this, f.POKER, (e) null, (f[]) null, new b(message2, j11), 6, (Object) null);
            return;
        }
        Pair<ArrayList<MessageBoxFragment.AlertScreenButton>, ArrayList<GameManager.MessageAction>> e10 = e(j10, message);
        ArrayList c10 = e10.c();
        ArrayList d11 = e10.d();
        m0 m0Var = new m0(j11, message2);
        if (message.getType() == PKRMessageType.PKRM_TournKick) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i10 = 3;
        if (z10) {
            int z14 = k0.z(String.valueOf(j10), 1);
            if (z14 >= 0) {
                gameItem = k0.A().get(z14).j();
            } else {
                gameItem = null;
            }
            if (gameItem != null) {
                pKRGameItemType = gameItem.getType();
            } else {
                pKRGameItemType = null;
            }
            if (pKRGameItemType == PKRGameItemType.PKRIT_SpinAndGo && 0 == (gameItem.getTournVariantFlags() & ((long) PKRTournVariants.PKRTV_SpinAndGoMax.swigValue())) && MfRAMService.R1().y3()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (gameItem != null) {
                p0 p0Var = f40305a;
                if (z11) {
                    str4 = p0Var.h();
                } else {
                    str4 = m(p0Var, gameItem, 0.0f, 2, (Object) null);
                }
                if (gameItem.getType() == PKRGameItemType.PKRIT_ProgressivePlus) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                str3 = str4;
                z12 = z13;
            } else {
                str3 = null;
                z12 = false;
            }
            str2 = GameManager.getExternalMiniGameUrlTag(j10);
            if (!z12) {
                str = str3;
                if (z11) {
                    i10 = 4;
                }
            } else if (message.getTournPlace() == 1) {
                str = str3;
                i10 = 2;
            } else {
                str = str3;
            }
            g3.F(new j7().f1(f40305a.g(message2), c10, d10, i10, m0Var, d11, message.getExpiresAt(), (PKRTableBuyInType) null, str2, str), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
        }
        int i11 = a.f40306a[message.getType().ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) {
            str2 = null;
            str = null;
        } else if (i11 != 5) {
            str2 = null;
            str = null;
            i10 = 0;
            g3.F(new j7().f1(f40305a.g(message2), c10, d10, i10, m0Var, d11, message.getExpiresAt(), (PKRTableBuyInType) null, str2, str), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
        } else {
            a3.v(a3.f30956a, message, f.POKER, e.WARNING, (f[]) null, c.f40309l, 4, (Object) null);
            return;
        }
        i10 = 1;
        g3.F(new j7().f1(f40305a.g(message2), c10, d10, i10, m0Var, d11, message.getExpiresAt(), (PKRTableBuyInType) null, str2, str), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: private */
    public static final void p(long j10, GameManager.Message message) {
        k0.f40255a.V(j10);
        GameManager.dismissGameMessage(j10, message.getMessageId(), PKRMessageActionType.PKRMA_Dismiss.swigValue());
    }

    private final void q(long j10, GameManager.Message message) {
        m0 m0Var = new m0();
        m0Var.f39149a = PKRMessageActionType.PKRMA_Dismiss;
        VectorMessageAction actions = message.getActions();
        if (actions != null && actions.size() > 0) {
            m0Var.f39149a = actions.get(0).getActionId();
        }
        VectorString texts = message.getTexts();
        if (texts != null) {
            f0.N1(texts.get(0), 1);
        }
        f0.M.postDelayed(new n0(j10, message, m0Var), 3500);
    }

    /* access modifiers changed from: private */
    public static final void r(long j10, GameManager.Message message, m0 m0Var) {
        k0.p(j10, message.getMessageId(), (PKRMessageActionType) m0Var.f39149a, false, 8, (Object) null);
    }

    public static final void s(long j10, @NotNull GameManager.Message message) {
        boolean z10;
        if (message.getActions().size() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            f40305a.o(j10, message);
        } else {
            f40305a.q(j10, message);
        }
    }

    @NotNull
    public final ArrayList<String> g(@NotNull GameManager.Message message) {
        int size = message.getTexts().size();
        ArrayList<String> arrayList = new ArrayList<>(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(i10, message.getTexts().get(i10));
        }
        return arrayList;
    }

    @NotNull
    public final String h() {
        String z10 = w1.z(w1.L(y7.e().h("level_up_with_lex_style_2x1")), "img");
        if (z10 == null) {
            return "";
        }
        return z10;
    }

    @NotNull
    public final JsonElement i(@NotNull GameItem gameItem, float f10) {
        PKRTournGroupTypes pKRTournGroupTypes;
        boolean z10;
        try {
            pKRTournGroupTypes = gameItem.getTournGroup();
        } catch (Exception unused) {
            pKRTournGroupTypes = PKRTournGroupTypes.PKRTGT_None;
        }
        t tVar = t.f40507a;
        if (PKRTournGroupTypes.PKRTGT_None != pKRTournGroupTypes) {
            z10 = true;
        } else {
            z10 = false;
        }
        return w1.L(y7.e().h(tVar.g(new v(gameItem, z10), f10)));
    }

    @NotNull
    public final String j(@NotNull GameItem gameItem, float f10) {
        String z10 = w1.z(i(gameItem, f10), "group");
        if (z10 == null) {
            return "";
        }
        return z10;
    }

    @NotNull
    public final String l(@NotNull GameItem gameItem, float f10) {
        String z10 = w1.z(i(gameItem, f10), "img");
        if (z10 == null) {
            return "";
        }
        return z10;
    }
}
