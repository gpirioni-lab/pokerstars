package vf;

import com.pokerstars.mppoker.BuyInProvider;
import com.pokerstars.mppoker.PKRBuyInMoneyInfo;
import org.jetbrains.annotations.NotNull;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    private final long f40273a;

    /* renamed from: b  reason: collision with root package name */
    private final long f40274b;

    /* renamed from: c  reason: collision with root package name */
    private final long f40275c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f40276d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f40277e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f40278f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f40279g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f40280h;

    /* renamed from: i  reason: collision with root package name */
    private final long f40281i;

    /* renamed from: j  reason: collision with root package name */
    private final int f40282j;

    /* renamed from: k  reason: collision with root package name */
    private final boolean f40283k;

    /* renamed from: l  reason: collision with root package name */
    private final long f40284l;

    /* renamed from: m  reason: collision with root package name */
    private final String f40285m;

    /* renamed from: n  reason: collision with root package name */
    private final PKRBuyInMoneyInfo f40286n;

    /* renamed from: o  reason: collision with root package name */
    private final int f40287o;

    public m(@NotNull BuyInProvider.Info info) {
        boolean z10;
        this.f40273a = info.getDefaultBuyIn();
        this.f40274b = info.getMinBuyIn();
        this.f40275c = info.getMaxBuyIn();
        this.f40276d = info.getIsFPP();
        this.f40277e = info.getCanBuyIn();
        this.f40278f = info.getCanLeave();
        if (info.getBuyInMoneyInfo() == PKRBuyInMoneyInfo.PKRBMI_EnoughMoneyInOtherCurrencies) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f40279g = z10;
        this.f40280h = info.getNeedTicket();
        this.f40281i = info.getAvailChips();
        this.f40282j = info.getChipsQuantum();
        this.f40283k = info.getHasTicket();
        this.f40284l = info.getPlaceInList();
        this.f40285m = info.getPreBuyInMessage();
        this.f40286n = info.getBuyInMoneyInfo();
        this.f40287o = info.getTMoneyBalance();
    }

    public final long a() {
        return this.f40281i;
    }

    public final PKRBuyInMoneyInfo b() {
        return this.f40286n;
    }

    public final boolean c() {
        return this.f40277e;
    }

    public final boolean d() {
        return this.f40278f;
    }

    public final int e() {
        return this.f40282j;
    }

    public final long f() {
        return this.f40273a;
    }

    public final boolean g() {
        return this.f40283k;
    }

    public final long h() {
        return this.f40275c;
    }

    public final long i() {
        return this.f40274b;
    }

    public final boolean j() {
        return this.f40280h;
    }

    public final long k() {
        return this.f40284l;
    }

    public final String l() {
        return this.f40285m;
    }

    public final int m() {
        return this.f40287o;
    }

    public final boolean n() {
        return this.f40276d;
    }
}
