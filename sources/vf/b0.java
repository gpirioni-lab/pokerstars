package vf;

import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f;
import com.pokerstars.mf.i3;
import com.pokerstars.mf.poker.MfPokerSettingsDelegate;
import com.pokerstars.mppoker.PKRBettingButtonPosition;
import com.pokerstars.mppoker.PKRBooleanPropertyType;
import com.pokerstars.mppoker.PKRInt64PropertyType;
import com.pokerstars.mppoker.PKRRunItTwice;
import com.pokerstars.mppoker.PKRTimeBankTriggerOption;
import com.pokerstars.mppoker.Settings;
import com.urbanairship.channel.AttributeMutation;
import com.urbanairship.util.PlatformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import sd.d;
import sk.y;

public final class b0 extends i3<MfPokerSettingsDelegate> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final b0 f40106c = new b0();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Settings.Listener f40107d = new e();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final Map<String, PKRBooleanPropertyType> f40108e = n0.l(y.a("playmoneylobby", PKRBooleanPropertyType.PKRBPT_PlayMoneyLobby), y.a("hidefromsearch", PKRBooleanPropertyType.PKRBPT_HideFromSearch), y.a("autounregistersng", PKRBooleanPropertyType.PKRBPT_AutoUnregisterSNG), y.a("showbetslidershortcuts", PKRBooleanPropertyType.PKRBPT_ShowBetSliderShortcuts), y.a("dealermessages", PKRBooleanPropertyType.PKRBPT_DealerMessages), y.a("playermessages", PKRBooleanPropertyType.PKRBPT_PlayerMessages), y.a("fourcolordeck", PKRBooleanPropertyType.PKRBPT_FourColorDeck), y.a("automuckhands", PKRBooleanPropertyType.PKRBPT_AutoMuckHands), y.a("asktowaitbbonpmtables", PKRBooleanPropertyType.PKRBPT_AskToWaitBBOnPMTables), y.a("tableambientsound", PKRBooleanPropertyType.PKRBPT_TableAmbientSound), y.a("tableambientanimation", PKRBooleanPropertyType.PKRBPT_TableAmbientAnimation), y.a("cardanimation", PKRBooleanPropertyType.PKRBPT_CardAnimation), y.a("tablearabbithunt", PKRBooleanPropertyType.PKRBPT_RabbitHunt), y.a("tableacardsorting", PKRBooleanPropertyType.PKRBPT_CardSorting), y.a("wincardanimation", PKRBooleanPropertyType.PKRBPT_WinHandAnimation), y.a("autorebuycashgames", PKRBooleanPropertyType.PKRBPT_AutoRebuyCashGames), y.a("allincashoutenabled", PKRBooleanPropertyType.PKRBPT_AllInCashOutEnabled), y.a("showstackinbbcashgames", PKRBooleanPropertyType.PKRBPT_ShowStackInBBCashGames), y.a("showstackinbbtournaments", PKRBooleanPropertyType.PKRBPT_ShowStackInBBTournaments), y.a("autoaddonintourn", PKRBooleanPropertyType.PKRBPT_AutoAddOnInTourn), y.a("autorebuyintourn", PKRBooleanPropertyType.PKRBPT_AutoRebuyInTourn), y.a("tablethrowables", PKRBooleanPropertyType.PKRBPT_ThrowablesEnabled), y.a("tableprestige", PKRBooleanPropertyType.PKRBPT_ShowPrestige), y.a("videochatenabled", PKRBooleanPropertyType.PKRBPT_VideoChatEnabled), y.a("showstackinbb", PKRBooleanPropertyType.PKRBPT_ShowStackInBB), y.a("autoswitchtables", PKRBooleanPropertyType.PKRBPT_AutoSwitchTables));

    public static final class a extends i3<MfPokerSettingsDelegate>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PKRBettingButtonPosition f40109b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(PKRBettingButtonPosition pKRBettingButtonPosition) {
            super();
            this.f40109b = pKRBettingButtonPosition;
        }

        /* renamed from: b */
        public void a(@NotNull MfPokerSettingsDelegate mfPokerSettingsDelegate) {
            mfPokerSettingsDelegate.c(this.f40109b);
        }
    }

    public static final class b extends i3<MfPokerSettingsDelegate>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PKRBooleanPropertyType f40110b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(PKRBooleanPropertyType pKRBooleanPropertyType) {
            super();
            this.f40110b = pKRBooleanPropertyType;
        }

        /* renamed from: b */
        public void a(@NotNull MfPokerSettingsDelegate mfPokerSettingsDelegate) {
            boolean z10 = Settings.getBoolean(this.f40110b);
            mfPokerSettingsDelegate.e(b0.f40106c.l(this.f40110b), z10);
            if (this.f40110b == PKRBooleanPropertyType.PKRBPT_PlayMoneyLobby) {
                mfPokerSettingsDelegate.d(z10);
            }
        }
    }

    public static final class c extends i3<MfPokerSettingsDelegate>.a {
        c() {
            super();
        }

        /* renamed from: b */
        public void a(@NotNull MfPokerSettingsDelegate mfPokerSettingsDelegate) {
            mfPokerSettingsDelegate.f();
        }
    }

    public static final class d extends i3<MfPokerSettingsDelegate>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PKRTimeBankTriggerOption f40111b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(PKRTimeBankTriggerOption pKRTimeBankTriggerOption) {
            super();
            this.f40111b = pKRTimeBankTriggerOption;
        }

        /* renamed from: b */
        public void a(@NotNull MfPokerSettingsDelegate mfPokerSettingsDelegate) {
            mfPokerSettingsDelegate.g(this.f40111b);
        }
    }

    public static final class e extends Settings.Listener {

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ PKRBooleanPropertyType f40112l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(PKRBooleanPropertyType pKRBooleanPropertyType) {
                super(0);
                this.f40112l = pKRBooleanPropertyType;
            }

            @NotNull
            public final String invoke() {
                String name = this.f40112l.name();
                return "MF - Poker Setting updated - " + name;
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ PKRInt64PropertyType f40113l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(PKRInt64PropertyType pKRInt64PropertyType) {
                super(0);
                this.f40113l = pKRInt64PropertyType;
            }

            @NotNull
            public final String invoke() {
                String name = this.f40113l.name();
                return "MF - Poker Setting updated - " + name;
            }
        }

        static final class c extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final c f40114l = new c();

            c() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MF - Poker Setting updated - RunItTwice";
            }
        }

        e() {
        }

        public void onBettingButtonUpdated(PKRBettingButtonPosition pKRBettingButtonPosition) {
            if (pKRBettingButtonPosition != null) {
                b0.f40106c.t(pKRBettingButtonPosition);
            }
        }

        public void onBooleanUpdated(@NotNull PKRBooleanPropertyType pKRBooleanPropertyType) {
            super.onBooleanUpdated(pKRBooleanPropertyType);
            a3.f(a3.f30956a, this, f.POKER, (com.pokerstars.mf.e) null, (f[]) null, new a(pKRBooleanPropertyType), 6, (Object) null);
            MfLobbyService.n1().P();
            b0.f40106c.v(pKRBooleanPropertyType);
        }

        public void onInt64Updated(@NotNull PKRInt64PropertyType pKRInt64PropertyType) {
            super.onInt64Updated(pKRInt64PropertyType);
            a3.f(a3.f30956a, this, f.POKER, (com.pokerstars.mf.e) null, (f[]) null, new b(pKRInt64PropertyType), 6, (Object) null);
        }

        public void onRunItTwiceUpdated() {
            super.onRunItTwiceUpdated();
            a3.f(a3.f30956a, this, f.POKER, (com.pokerstars.mf.e) null, (f[]) null, c.f40114l, 6, (Object) null);
            MfLobbyService.n1().P();
            b0.f40106c.x();
        }

        public void onSettingValueReported(@NotNull String str, @NotNull String str2, @NotNull String str3, long j10) {
            sd.a.f(str, str2, str3, j10);
        }

        public void onTimeBankTriggerOptionUpdated() {
            super.onTimeBankTriggerOptionUpdated();
            MfLobbyService.n1().P();
            b0 b0Var = b0.f40106c;
            b0Var.y(b0Var.r());
        }
    }

    private b0() {
    }

    /* access modifiers changed from: private */
    public static final void A(b0 b0Var, PKRTimeBankTriggerOption pKRTimeBankTriggerOption) {
        b0Var.b(new d(pKRTimeBankTriggerOption));
    }

    private final Boolean m(String str) {
        PKRBooleanPropertyType s10 = s(str);
        if (s10 == PKRBooleanPropertyType.PKRBPT_Unknown) {
            return null;
        }
        if (MfRAMService.R1().B3() || (s10 != PKRBooleanPropertyType.PKRBPT_HideFromSearch && s10 != PKRBooleanPropertyType.PKRBPT_AutoUnregisterSNG)) {
            return Boolean.valueOf(Settings.getBoolean(s10));
        }
        return null;
    }

    public static /* synthetic */ boolean p(b0 b0Var, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return b0Var.o(str, z10);
    }

    private final PKRBooleanPropertyType s(String str) {
        PKRBooleanPropertyType pKRBooleanPropertyType = f40108e.get(str);
        return pKRBooleanPropertyType == null ? PKRBooleanPropertyType.PKRBPT_Unknown : pKRBooleanPropertyType;
    }

    /* access modifiers changed from: private */
    public final void t(PKRBettingButtonPosition pKRBettingButtonPosition) {
        f0.M.post(new a0(this, pKRBettingButtonPosition));
    }

    /* access modifiers changed from: private */
    public static final void u(b0 b0Var, PKRBettingButtonPosition pKRBettingButtonPosition) {
        b0Var.b(new a(pKRBettingButtonPosition));
    }

    /* access modifiers changed from: private */
    public final void v(PKRBooleanPropertyType pKRBooleanPropertyType) {
        f0.M.post(new y(this, pKRBooleanPropertyType));
    }

    /* access modifiers changed from: private */
    public static final void w(b0 b0Var, PKRBooleanPropertyType pKRBooleanPropertyType) {
        b0Var.b(new b(pKRBooleanPropertyType));
    }

    /* access modifiers changed from: private */
    public final void x() {
        f0.M.post(new x(this));
    }

    /* access modifiers changed from: private */
    public final void y(PKRTimeBankTriggerOption pKRTimeBankTriggerOption) {
        f0.M.post(new z(this, pKRTimeBankTriggerOption));
    }

    /* access modifiers changed from: private */
    public static final void z(b0 b0Var) {
        b0Var.b(new c());
    }

    public final void B(@NotNull String str, boolean z10) {
        long j10;
        PKRBooleanPropertyType s10 = s(str);
        if (s10 == PKRBooleanPropertyType.PKRBPT_Unknown) {
            return;
        }
        if ((MfRAMService.R1().B3() || !(s10 == PKRBooleanPropertyType.PKRBPT_HideFromSearch || s10 == PKRBooleanPropertyType.PKRBPT_AutoUnregisterSNG)) && z10 != p(this, str, false, 2, (Object) null)) {
            Settings.setBoolean(s10, z10);
            sd.c.f28159a.x("poker-prefs-" + str, d.a.kBEInputType_switch, String.valueOf(z10));
            if (z10) {
                j10 = 1;
            } else {
                j10 = 0;
            }
            sd.a.f("preferences", AttributeMutation.ATTRIBUTE_ACTION_SET, str, j10);
        }
    }

    public final void C(@NotNull PKRRunItTwice pKRRunItTwice) {
        if (q.p() && MfRAMService.R1().B3() && pKRRunItTwice != q()) {
            sd.c.f28159a.x("poker-prefs-runittwice", d.a.kBEInputType_switch, pKRRunItTwice.toString());
            Settings.setRunItTwice(pKRRunItTwice);
        }
    }

    public final void D(@NotNull PKRTimeBankTriggerOption pKRTimeBankTriggerOption) {
        if (q.p() && MfRAMService.R1().B3() && pKRTimeBankTriggerOption != r()) {
            sd.c.f28159a.x("poker-prefs-timebanktrigger", d.a.kBEInputType_switch, pKRTimeBankTriggerOption.toString());
            Settings.setTimeBankTriggerOption(pKRTimeBankTriggerOption);
        }
    }

    @NotNull
    public final String l(@NotNull PKRBooleanPropertyType pKRBooleanPropertyType) {
        Map<String, PKRBooleanPropertyType> map = f40108e;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, PKRBooleanPropertyType>> it = map.entrySet().iterator();
        while (true) {
            boolean z10 = true;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry next = it.next();
            if (((PKRBooleanPropertyType) next.getValue()) != pKRBooleanPropertyType) {
                z10 = false;
            }
            if (z10) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        if (!linkedHashMap.isEmpty()) {
            return (String) ((Map.Entry) z.g0(linkedHashMap.entrySet())).getKey();
        }
        return PlatformUtils.UNKNOWN;
    }

    public final boolean n(@NotNull String str) {
        return p(this, str, false, 2, (Object) null);
    }

    public final boolean o(@NotNull String str, boolean z10) {
        if (q.p()) {
            Boolean m10 = m(str);
            if (m10 != null) {
                z10 = m10.booleanValue();
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final PKRRunItTwice q() {
        return (!q.p() || !MfRAMService.R1().B3()) ? PKRRunItTwice.PKRRIT_Never : Settings.getRunItTwice();
    }

    @NotNull
    public final PKRTimeBankTriggerOption r() {
        return (!q.p() || !MfRAMService.R1().B3()) ? PKRTimeBankTriggerOption.PKRTBT_WhenInvested : Settings.getTimeBankTriggerOption();
    }
}
