package cf;

import ae.q;
import android.app.Application;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import cf.h;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.AspectRatioImageView;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.z2;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.PKRGameItemType;
import com.pokerstars.mppoker.PKRHandType;
import com.pokerstars.mppoker.PKRPotStructure;
import com.pokerstars.mppoker.PKRTournVariants;
import com.pokerstars.mpsrv.Configuration;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import ld.j1;
import org.jetbrains.annotations.NotNull;
import we.i2;

public final class x0 extends h {
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    public static final a f30205z = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final String f30206r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final q f30207s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final JsonObject f30208t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final JsonObject f30209u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final JsonObject f30210v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final JsonObject f30211w;

    /* renamed from: x  reason: collision with root package name */
    private final boolean f30212x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f30213y;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f30214a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f30215b;

        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|(2:1|2)|3|5|6|7|8|9|10|11|12|13|14|15|17|18|19|20|21|23) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0022 */
        static {
            /*
                com.pokerstars.mppoker.PKRGameItemType[] r0 = com.pokerstars.mppoker.PKRGameItemType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.pokerstars.mppoker.PKRGameItemType r2 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SitAndGo     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.pokerstars.mppoker.PKRGameItemType r3 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SpinAndGo     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.pokerstars.mppoker.PKRGameItemType r3 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Tournament     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r4 = 3
                r0[r3] = r4     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.pokerstars.mppoker.PKRGameItemType r3 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_ProgressivePlus     // Catch:{ NoSuchFieldError -> 0x002b }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r4 = 4
                r0[r3] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.pokerstars.mppoker.PKRGameItemType r3 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Table     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r4 = 5
                r0[r3] = r4     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.pokerstars.mppoker.PKRGameItemType r3 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_RingGame     // Catch:{ NoSuchFieldError -> 0x003d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r4 = 6
                r0[r3] = r4     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                f30214a = r0
                com.pokerstars.mppoker.PKRTournStatus[] r0 = com.pokerstars.mppoker.PKRTournStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mppoker.PKRTournStatus r3 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Published     // Catch:{ NoSuchFieldError -> 0x004e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                com.pokerstars.mppoker.PKRTournStatus r1 = com.pokerstars.mppoker.PKRTournStatus.PKRTS_Started     // Catch:{ NoSuchFieldError -> 0x0056 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0056 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0056 }
            L_0x0056:
                f30215b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: cf.x0.b.<clinit>():void");
        }
    }

    public x0(@NotNull View view, @NotNull String str, @NotNull String str2, @NotNull String str3, int i10) {
        super(view, str, str2);
        this.f30206r = str3;
        q a10 = q.a(view);
        this.f30207s = a10;
        this.f30212x = vf.q.f40310c.K(s.a1(str, "poker-", (String) null, 2, (Object) null));
        view.getLayoutParams().height = i10;
        JsonObject u10 = w1.u(K(), "buyin");
        this.f30208t = u10;
        d.h(a10.f20061j, u10);
        JsonObject u11 = w1.u(K(), "title");
        this.f30209u = u11;
        d.h(a10.f20063l, u11);
        JsonObject u12 = w1.u(K(), "prize");
        this.f30210v = u12;
        d.h(a10.f20062k, u12);
        JsonObject u13 = w1.u(K(), "status");
        this.f30211w = u13;
        d.h(a10.f20054c, u13);
        d.h(a10.f20060i, u12);
    }

    private final int Z(GameItem gameItem) {
        int i10;
        if (gameItem.getType() != PKRGameItemType.PKRIT_ProgressivePlus || !f0(gameItem)) {
            int i11 = b.f30215b[gameItem.getTournStatus().ordinal()];
            boolean z10 = true;
            if (i11 == 1) {
                i10 = j1.starsGreen;
            } else if (i11 != 2) {
                i10 = j1.starsDark;
            } else {
                if (gameItem.getLateRegEnds() == 0 || gameItem.getStartTime() >= gameItem.getLateRegEnds() || Configuration.getServerTime() >= gameItem.getLateRegEnds()) {
                    z10 = false;
                }
                if (z10) {
                    i10 = j1.starsRed;
                } else {
                    i10 = j1.starsDark;
                }
            }
        } else {
            i10 = j1.starsGreen;
        }
        Application applicationInstance = f0.A0().getApplicationInstance();
        if (applicationInstance != null) {
            return i2.j(applicationInstance.getResources(), i10);
        }
        return j1.starsDark;
    }

    private final CharSequence a0(GameItem gameItem) {
        vf.f0 f0Var = vf.f0.f40194a;
        PKRGameItemType type = gameItem.getType();
        return f0Var.e(type, gameItem.getMinBuyIn(), gameItem.getMaxBuyIn(), gameItem.getAmountOnHead(), gameItem.getRake(), gameItem.getCurrency(), gameItem.getFppBuyIn(), gameItem.getTicketNames(), gameItem.getTournVariantFlags(), this.f30208t, 3);
    }

    private final CharSequence b0(GameItem gameItem) {
        int i10;
        if (gameItem.getType() == PKRGameItemType.PKRIT_SpinAndGo && h.f29656p.g(PKRTournVariants.PKRTV_SpinAndGoMax, gameItem.getTournVariantFlags())) {
            return vf.f0.f40194a.j("3 - 8", this.f30210v);
        }
        PKRGameItemType type = gameItem.getType();
        if (type == null) {
            i10 = -1;
        } else {
            i10 = b.f30214a[type.ordinal()];
        }
        if (i10 == 1 || i10 == 2) {
            return vf.f0.f40194a.h(gameItem.getMinPlayers(), gameItem.getMaxPlayers(), h.f29656p.g(PKRTournVariants.PKRTV_OnDemand, gameItem.getTournVariantFlags()), this.f30210v);
        }
        if (i10 == 3) {
            return vf.f0.f40194a.i(gameItem.getEntrants(), this.f30210v);
        }
        if (i10 != 4) {
            return vf.f0.f40194a.i(gameItem.getEntrants(), this.f30210v);
        }
        return vf.f0.f40194a.j("4", this.f30210v);
    }

    private final CharSequence c0(GameItem gameItem) {
        int i10;
        PKRGameItemType type = gameItem.getType();
        if (type == null) {
            i10 = -1;
        } else {
            i10 = b.f30214a[type.ordinal()];
        }
        switch (i10) {
            case 1:
            case 3:
                return h.f29656p.d(gameItem.getType(), gameItem.getPrizePool(), gameItem.getMaxPayout(), gameItem.getCurrency(), gameItem.getPrizeUnit(), this.f30210v);
            case 2:
                return h.f29656p.f(gameItem.getType(), gameItem.getPrizePool(), gameItem.getMaxPayout(), gameItem.getCurrency(), gameItem.getSagPromoPayoutAmount(), gameItem.getAwards(), this.f30210v);
            case 4:
                if (!f0(gameItem)) {
                    return h.f29656p.f(gameItem.getType(), gameItem.getPrizePool(), gameItem.getMaxWinToDisplay(), gameItem.getCurrency(), gameItem.getSagPromoPayoutAmount(), gameItem.getAwards(), this.f30210v);
                }
                return null;
            case 5:
            case 6:
                return vf.f0.f40194a.c(gameItem.getAnte(), gameItem.getVariableAntes(), gameItem.getCurrency(), this.f30210v);
            default:
                return null;
        }
    }

    private final CharSequence d0(GameItem gameItem) {
        int i10;
        if (this.f30212x && PKRGameItemType.PKRIT_Tournament != gameItem.getType()) {
            return gameItem.getName();
        }
        PKRGameItemType type = gameItem.getType();
        if (type == null) {
            i10 = -1;
        } else {
            i10 = b.f30214a[type.ordinal()];
        }
        if (i10 == 1) {
            h.a aVar = h.f29656p;
            if (aVar.h(gameItem.getTournStatus())) {
                return aVar.e(gameItem.getTournStatus(), gameItem.getStartTime(), gameItem.getLateRegEnds(), this.f30211w);
            }
            return null;
        } else if (i10 == 3) {
            return h.f29656p.e(gameItem.getTournStatus(), gameItem.getStartTime(), gameItem.getLateRegEnds(), this.f30211w);
        } else {
            if (i10 == 4 && f0(gameItem)) {
                return z2.r("TXTCLI_Continue", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            }
            return null;
        }
    }

    private final CharSequence e0(GameItem gameItem) {
        int i10;
        PKRGameItemType type = gameItem.getType();
        if (type == null) {
            i10 = -1;
        } else {
            i10 = b.f30214a[type.ordinal()];
        }
        if (i10 == 3) {
            String mobileName = gameItem.getMobileName();
            if (r.E(mobileName)) {
                return z2.r("TXTCLI_Tournament", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            }
            return mobileName;
        } else if (i10 != 5 && i10 != 6) {
            return h.f29656p.c(gameItem.getType(), gameItem.getIsZoom(), gameItem.getIsStealth(), gameItem.getTournVariantFlags(), this.f30209u);
        } else {
            if (gameItem.getHandType() == PKRHandType.PKRH_SixPlusHoldem) {
                return vf.f0.f40194a.d(gameItem.getHiBet(), gameItem.getCurrency(), this.f30209u);
            }
            if (PKRPotStructure.PKRPS_Limit == gameItem.getPotStructure()) {
                return vf.f0.f40194a.o(gameItem.getLoBet(), gameItem.getHiBet(), gameItem.getCurrency(), this.f30209u);
            }
            return vf.f0.m(vf.f0.f40194a, gameItem.getBlinds(), gameItem.getCurrency(), this.f30209u, false, 8, (Object) null);
        }
    }

    private final boolean f0(GameItem gameItem) {
        return gameItem.getAmountOnHead() > gameItem.getRake() + gameItem.getMinBuyIn();
    }

    /* access modifiers changed from: protected */
    public void I(@NotNull GameItem gameItem, @NotNull h.d dVar, boolean z10, boolean z11) {
        dVar.b().add(0, d0(gameItem));
        dVar.e(Z(gameItem));
        if (!z10) {
            dVar.b().add(1, c0(gameItem));
            dVar.b().add(2, a0(gameItem));
            dVar.b().add(3, b0(gameItem));
            dVar.b().add(4, e0(gameItem));
        }
    }

    public void O(@NotNull GameItem gameItem) {
        if (gameItem.getType() == PKRGameItemType.PKRIT_Tournament || gameItem.getType() == PKRGameItemType.PKRIT_SitAndGo) {
            V();
        }
    }

    /* access modifiers changed from: protected */
    public void U(@NotNull GameItem gameItem) {
        q qVar = this.f30207s;
        if (gameItem.getType() != PKRGameItemType.PKRIT_Tournament) {
            return;
        }
        if (gameItem.getIsUserRegistered()) {
            qVar.f20065n.setText(z2.r("TXTCLI_Registered", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            qVar.f20065n.setVisibility(0);
            AspectRatioImageView aspectRatioImageView = qVar.f20057f;
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            aspectRatioImageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            return;
        }
        qVar.f20065n.setVisibility(8);
        AspectRatioImageView aspectRatioImageView2 = qVar.f20057f;
        ColorMatrix colorMatrix2 = new ColorMatrix();
        colorMatrix2.setSaturation(1.0f);
        aspectRatioImageView2.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
    }

    /* access modifiers changed from: protected */
    public void Y(@NotNull h.d dVar, boolean z10, boolean z11) {
        boolean z12;
        int i10;
        Unit unit;
        Unit unit2;
        Unit unit3;
        CharSequence charSequence = dVar.b().get(0);
        q qVar = this.f30207s;
        AppCompatTextView appCompatTextView = qVar.f20054c;
        if (charSequence == null || charSequence.length() == 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!z12) {
            qVar.f20054c.setText(charSequence);
            qVar.f20054c.setBackgroundColor(dVar.c());
            i10 = 0;
        } else {
            i10 = 8;
        }
        appCompatTextView.setVisibility(i10);
        if (!z10) {
            CharSequence charSequence2 = dVar.b().get(4);
            Unit unit4 = null;
            if (charSequence2 != null) {
                qVar.f20063l.setText(charSequence2);
                qVar.f20063l.setVisibility(0);
                unit = Unit.f39065a;
            } else {
                unit = null;
            }
            if (unit == null) {
                qVar.f20063l.setVisibility(8);
            }
            CharSequence charSequence3 = dVar.b().get(1);
            if (charSequence3 != null) {
                qVar.f20062k.setText(charSequence3);
                qVar.f20062k.setVisibility(0);
                unit2 = Unit.f39065a;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                qVar.f20062k.setVisibility(8);
            }
            CharSequence charSequence4 = dVar.b().get(2);
            if (charSequence4 != null) {
                qVar.f20061j.setText(charSequence4);
                qVar.f20061j.setVisibility(0);
                unit3 = Unit.f39065a;
            } else {
                unit3 = null;
            }
            if (unit3 == null) {
                qVar.f20061j.setVisibility(8);
            }
            CharSequence charSequence5 = dVar.b().get(3);
            if (charSequence5 != null) {
                qVar.f20060i.setText(charSequence5);
                qVar.f20060i.setVisibility(0);
                unit4 = Unit.f39065a;
            }
            if (unit4 == null) {
                qVar.f20060i.setVisibility(8);
            }
            if (!this.f30213y) {
                this.f30213y = true;
                this.itemView.requestLayout();
            }
        }
        super.Y(dVar, z10, z11);
    }
}
