package com.pokerstars.casinog.fragments;

import ag.s;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.m;
import ce.r;
import ce.s0;
import ce.x;
import ce.z0;
import com.google.android.gms.tagmanager.DataLayer;
import com.google.android.material.snackbar.Snackbar;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.activities.ActivityExternalHolder;
import com.pokerstars.casinog.activities.AdaptiveDialogActivity;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.e3;
import com.pokerstars.mf.f;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.MessageBoxFragmentData;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.NavigatorScreenDescription;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.api.activities.DialogActivity;
import com.pokerstars.mpbba.api.activities.ModalActivity;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.api.components.MitIdWebFragment;
import com.pokerstars.mpbba.api.components.StarsWebFragment;
import com.pokerstars.mpbba.api.components.TwitchFragment;
import com.pokerstars.mpbba.api.components.WebBonusesFragment;
import com.pokerstars.mpbba.api.components.WebCashier2Fragment;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.api.components.WebNotificationFragment;
import com.pokerstars.mpbba.api.components.WebRamFragment;
import com.pokerstars.mpbba.api.components.WebVipStoreFragment;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.AsyncRequestHandlerImpl;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.components.WebRamFragmentImpl;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.utils.LogUtils;
import com.pokerstars.mpbba.impl.utils.NavigatorBundleUtils;
import com.pokerstars.mpbba.impl.utils.NavigatorUtils;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mppoker.Engine;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.PKRBuyInRegErrorCode;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.Cashier;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.MiniGameInfo;
import com.pokerstars.mpsrv.OfflineEvents;
import com.pokerstars.mpsrv.PYRAccountReinstateType;
import com.pokerstars.mpsrv.PYRAccountValidationEventType;
import com.pokerstars.mpsrv.PYRGeoLocationError;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRLicenseConfigFeature;
import com.pokerstars.mpsrv.PYRLocationPermissionMissing;
import com.pokerstars.mpsrv.PYRMiniGameType;
import com.pokerstars.mpsrv.PYRRequestTrigger;
import com.pokerstars.mpsrv.Regulator;
import com.pokerstars.mpsrv.SessionStatus;
import com.pokerstars.mpsrv.Subscription;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.VectorLimitInfo;
import com.pokerstars.mpsrv.VectorString;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.urbanairship.util.PlatformUtils;
import ge.e;
import gf.k;
import gf.o;
import hf.i;
import hf.u0;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import jf.l;
import kotlin.Unit;
import ld.f0;
import tf.q;
import vf.k0;
import we.g0;
import we.h;
import we.i2;
import we.j;
import we.p1;
import wf.b0;

public class i5 extends AsyncRequestHandlerImpl {

    /* renamed from: n  reason: collision with root package name */
    private static WeakReference<i5> f24120n;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public PYRGeoLocationError f24121a;

    /* renamed from: b  reason: collision with root package name */
    private int f24122b = -1;

    /* renamed from: c  reason: collision with root package name */
    private int f24123c = -1;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f24124d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public Authentication.Listener f24125e;

    /* renamed from: f  reason: collision with root package name */
    private int f24126f;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public Snackbar f24127g;

    /* renamed from: h  reason: collision with root package name */
    private Runnable f24128h;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public t6 f24129i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private String f24130j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private te.a f24131k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    private PYRAccountReinstateType f24132l;

    /* renamed from: m  reason: collision with root package name */
    private WeakReference<MessageBoxFragment> f24133m;

    class a extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f24134a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f24135b;

        a(String str, String str2) {
            this.f24134a = str;
            this.f24135b = str2;
        }

        public void J() {
            if (i5.this.f24129i != null) {
                i5.this.f24129i.b();
                i5.this.f24129i = null;
            }
            i5.this.y1(this.f24134a, this.f24135b);
        }
    }

    class b extends Authentication.Listener {
        b() {
        }

        public void onLogout(long j10) {
            if (i5.this.f24125e != null) {
                i5.this.f24125e.delete();
                i5.this.f24125e = null;
            }
            i5 i5Var = i5.this;
            i5Var.f24124d = i5Var.f24124d - 1;
        }
    }

    class c extends Navigator.TaskActivityRunnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f24138a;

        c(String str) {
            this.f24138a = str;
        }

        public void run() {
            Window window;
            i2.i(i5.this.f24127g);
            View view = null;
            i5.this.f24127g = null;
            if (!this.f24138a.isEmpty()) {
                Activity activity = getActivity();
                if (activity != null) {
                    window = activity.getWindow();
                } else {
                    window = null;
                }
                if (window != null) {
                    view = window.getDecorView().getRootView();
                }
                if (view != null) {
                    i5.this.f24127g = i2.u(view, this.f24138a, -2, true, true);
                }
            }
        }
    }

    static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f24140a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f24141b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f24142c;

        /* JADX WARNING: Can't wrap try/catch for region: R(35:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|25|26|27|28|29|30|31|33|34|35|36|37|38|39|40|41|42|44) */
        /* JADX WARNING: Can't wrap try/catch for region: R(36:0|1|2|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|25|26|27|28|29|30|31|33|34|35|36|37|38|39|40|41|42|44) */
        /* JADX WARNING: Can't wrap try/catch for region: R(37:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|25|26|27|28|29|30|31|33|34|35|36|37|38|39|40|41|42|44) */
        /* JADX WARNING: Code restructure failed: missing block: B:45:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0065 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x006f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x008a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x0094 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x009e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00a8 */
        static {
            /*
                com.pokerstars.mpsrv.PYRMiniGameType[] r0 = com.pokerstars.mpsrv.PYRMiniGameType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f24142c = r0
                r1 = 1
                com.pokerstars.mpsrv.PYRMiniGameType r2 = com.pokerstars.mpsrv.PYRMiniGameType.PYRMT_TheDeal     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f24142c     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpsrv.PYRMiniGameType r3 = com.pokerstars.mpsrv.PYRMiniGameType.PYRMT_TheDeal2     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f24142c     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.pokerstars.mpsrv.PYRMiniGameType r4 = com.pokerstars.mpsrv.PYRMiniGameType.PYRMT_SingleReel     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f24142c     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.pokerstars.mpsrv.PYRMiniGameType r5 = com.pokerstars.mpsrv.PYRMiniGameType.PYRMT_PickAnObject     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                r4 = 5
                int[] r5 = f24142c     // Catch:{ NoSuchFieldError -> 0x003e }
                com.pokerstars.mpsrv.PYRMiniGameType r6 = com.pokerstars.mpsrv.PYRMiniGameType.PYRMT_BonusWheel     // Catch:{ NoSuchFieldError -> 0x003e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5[r6] = r4     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r5 = f24142c     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.pokerstars.mpsrv.PYRMiniGameType r6 = com.pokerstars.mpsrv.PYRMiniGameType.PYRMT_MatchDayMillions     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r7 = 6
                r5[r6] = r7     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r5 = f24142c     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.pokerstars.mpsrv.PYRMiniGameType r6 = com.pokerstars.mpsrv.PYRMiniGameType.PYRMT_FixedPrize     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r7 = 7
                r5[r6] = r7     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebBonusesMode[] r5 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebBonusesMode.values()
                int r5 = r5.length
                int[] r5 = new int[r5]
                f24141b = r5
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebBonusesMode r6 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebBonusesMode.INSTANT_BONUSES     // Catch:{ NoSuchFieldError -> 0x0065 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0065 }
                r5[r6] = r1     // Catch:{ NoSuchFieldError -> 0x0065 }
            L_0x0065:
                int[] r5 = f24141b     // Catch:{ NoSuchFieldError -> 0x006f }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebBonusesMode r6 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebBonusesMode.MINI_GAMES_TICKETS     // Catch:{ NoSuchFieldError -> 0x006f }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x006f }
                r5[r6] = r0     // Catch:{ NoSuchFieldError -> 0x006f }
            L_0x006f:
                int[] r5 = f24141b     // Catch:{ NoSuchFieldError -> 0x0079 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebBonusesMode r6 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebBonusesMode.FREE_SPINS_BONUSES     // Catch:{ NoSuchFieldError -> 0x0079 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0079 }
                r5[r6] = r2     // Catch:{ NoSuchFieldError -> 0x0079 }
            L_0x0079:
                com.pokerstars.mpsrv.PYRGeoLocationError[] r5 = com.pokerstars.mpsrv.PYRGeoLocationError.values()
                int r5 = r5.length
                int[] r5 = new int[r5]
                f24140a = r5
                com.pokerstars.mpsrv.PYRGeoLocationError r6 = com.pokerstars.mpsrv.PYRGeoLocationError.PYRGLE_OutsideAllowedArea     // Catch:{ NoSuchFieldError -> 0x008a }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x008a }
                r5[r6] = r1     // Catch:{ NoSuchFieldError -> 0x008a }
            L_0x008a:
                int[] r1 = f24140a     // Catch:{ NoSuchFieldError -> 0x0094 }
                com.pokerstars.mpsrv.PYRGeoLocationError r5 = com.pokerstars.mpsrv.PYRGeoLocationError.PYRGLE_Proxy     // Catch:{ NoSuchFieldError -> 0x0094 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0094 }
                r1[r5] = r0     // Catch:{ NoSuchFieldError -> 0x0094 }
            L_0x0094:
                int[] r0 = f24140a     // Catch:{ NoSuchFieldError -> 0x009e }
                com.pokerstars.mpsrv.PYRGeoLocationError r1 = com.pokerstars.mpsrv.PYRGeoLocationError.PYRGLE_ForbiddenSoftware     // Catch:{ NoSuchFieldError -> 0x009e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009e }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009e }
            L_0x009e:
                int[] r0 = f24140a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.pokerstars.mpsrv.PYRGeoLocationError r1 = com.pokerstars.mpsrv.PYRGeoLocationError.PYRGLE_UnknownLocation     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f24140a     // Catch:{ NoSuchFieldError -> 0x00b2 }
                com.pokerstars.mpsrv.PYRGeoLocationError r1 = com.pokerstars.mpsrv.PYRGeoLocationError.PYRGLE_InExclusionBoundary     // Catch:{ NoSuchFieldError -> 0x00b2 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b2 }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x00b2 }
            L_0x00b2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.i5.d.<clinit>():void");
        }
    }

    public i5() {
        boolean z10 = false;
        this.f24124d = 0;
        this.f24128h = null;
        this.f24129i = null;
        this.f24130j = null;
        this.f24131k = null;
        this.f24132l = PYRAccountReinstateType.PYRART_SelfExclusion;
        this.f24133m = null;
        s1();
        if (j.f(f24120n == null ? true : z10)) {
            f24120n = new WeakReference<>(this);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String A0(String str, PYRGeoLocationError pYRGeoLocationError) {
        return "Mf - onGeoLocationError() '" + str + "' | (GEO) | Error : " + pYRGeoLocationError.name();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String B0(String str, boolean z10) {
        return "Mf - onGeoLocationPending() '" + str + "' | (GEO) | geoComplyToasts.on : " + a3.p(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F0(BigInteger bigInteger, long j10, long j11) {
        MiniGameInfo miniGameResolverTag = Subscription.getMiniGameResolverTag(String.valueOf(bigInteger), String.valueOf(j10), String.valueOf(j11));
        onOpenMiniGame(miniGameResolverTag.getTag(), miniGameResolverTag.getMiniGameType(), (Fragment) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G0(BigInteger bigInteger) {
        setMiniGamesRequestId(Cashier.acceptMiniGameTicket(bigInteger, true));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H0(BigInteger bigInteger) {
        setMiniGamesRequestId(Cashier.acceptMiniGameTicket(bigInteger, false));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I0(Fragment fragment) {
        o1(new WebCashier2Fragment().initCashout(), fragment);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J0() {
        onOpenCashierDeposit(PlatformApplicationImpl.navigator().getFragmentInFocus());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K0(Fragment fragment) {
        o1(new WebCashier2Fragment().initDeposit(), fragment);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L0(Fragment fragment) {
        o1(new WebCashier2Fragment().initDeposit(), fragment);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M0(Fragment fragment) {
        o1(new WebCashier2Fragment().initHistory(), fragment);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String P0(String str) {
        return "Could NOT open, linkToken = " + str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit Q0(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        f1(fragment);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S0(MessageBoxFragment messageBoxFragment) {
        j1(messageBoxFragment, (Fragment) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U0() {
        onContactSupport((String) null, true, (Fragment) null);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String V0() {
        return "ASYNC.onRealMoneyForm - skip for migration active";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit W0(Fragment fragment) {
        if (fragment != null) {
            Fragment m10 = g3.m();
            if (!(m10 instanceof e)) {
                m10 = null;
            }
            Navigator.PresentationRequest presentationRequest = new Navigator.PresentationRequest(ScreenType.DIALOG, fragment, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, AdaptiveDialogActivity.class);
            presentationRequest.setParentFragment(m10);
            g3.w(presentationRequest);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X0() {
        f0.M.postDelayed(new w4(this), 125);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y0(String str, Fragment fragment) {
        o1(new WebCashier2Fragment().initHome(str), fragment);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b1(WebComponentsEnums.WebBonusesMode webBonusesMode, BigInteger bigInteger) {
        k0(webBonusesMode, bigInteger, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c1(WebComponentsEnums.WebBonusesMode webBonusesMode, BigInteger bigInteger) {
        k0(webBonusesMode, bigInteger, false);
    }

    @NonNull
    private static MessageBoxFragment.AlertScreenButton e0(@Nullable WebComponentsEnums.WebBonusesMode webBonusesMode, @NonNull BigInteger bigInteger) {
        return new MessageBoxFragment.AlertScreenButton(z2.j(), "moreInfo", new l4(webBonusesMode, bigInteger));
    }

    private void f1(Fragment fragment) {
        if (MfRAMService.R1().B3()) {
            Authentication.requestLogout(true);
            f0.M.postDelayed(new v4(fragment), 500);
            return;
        }
        n1(fragment);
    }

    private void g0() {
        Fragment m10 = g3.m();
        if ((m10 instanceof x) || (m10 instanceof z0)) {
            g3.d(m10);
        }
    }

    protected static void g1(@NonNull WebComponentsEnums.WebBonusesMode webBonusesMode, @Nullable BigInteger bigInteger, @NonNull String str, @NonNull String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.n("TXTCLI_Close"), "close", (Runnable) null));
        if (bigInteger != null) {
            arrayList.add(e0(webBonusesMode, bigInteger));
        }
        g3.K(new b8().G0(str, str2, true, arrayList, Boolean.TRUE), (Fragment) null, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }

    @Nullable
    public static NavigatorScreenDescription h0(@NonNull String str) {
        Iterator<? extends NavigatorScreenDescription> it = PlatformApplicationImpl.navigator().getRootScreen().getChildren().iterator();
        while (it.hasNext()) {
            NavigatorScreenDescription navigatorScreenDescription = (NavigatorScreenDescription) it.next();
            if (!navigatorScreenDescription.getChildren().isEmpty()) {
                NavigatorScreenDescription navigatorScreenDescription2 = (NavigatorScreenDescription) navigatorScreenDescription.getChildren().get(navigatorScreenDescription.getCurrentChild());
                if (str.equalsIgnoreCase(navigatorScreenDescription2.getScreenName())) {
                    return navigatorScreenDescription2;
                }
            }
        }
        return null;
    }

    private void h1() {
        y6.m("sn.chest.opening.game", j0(true), "@wide-screen-dialog", g0.F());
    }

    @Nullable
    public static i5 i0() {
        WeakReference<i5> weakReference = f24120n;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @NonNull
    private static y6.b j0(boolean z10) {
        return g0.D() ? y6.b.MODAL : z10 ? y6.b.WIDE_DIALOG : y6.b.DIALOG;
    }

    private void k0(WebComponentsEnums.WebBonusesMode webBonusesMode, BigInteger bigInteger, boolean z10) {
        int i10 = d.f24141b[webBonusesMode.ordinal()];
        if (i10 == 1) {
            setInstantBonusRequestId(Cashier.acceptInstantBonus(bigInteger.intValue(), z10));
        } else if (i10 == 2) {
            setMiniGamesRequestId(Cashier.acceptMiniGameTicket(bigInteger, z10));
        } else if (i10 == 3) {
            setFreeSpinsRequestId(Cashier.acceptFreeSpins(bigInteger.intValue(), z10));
        }
        if (z10) {
            f0.M.postDelayed(new b5(), 250);
        }
    }

    public static void k1(int i10, @NonNull String str) {
        PYRGeoLocationError pYRGeoLocationError;
        try {
            pYRGeoLocationError = PYRGeoLocationError.swigToEnum(i10);
        } catch (RuntimeException unused) {
            pYRGeoLocationError = PYRGeoLocationError.PYRGLE_None;
        }
        r1(l0(pYRGeoLocationError), pYRGeoLocationError, str);
    }

    @Nullable
    static String l0(@NonNull PYRGeoLocationError pYRGeoLocationError) {
        int i10 = d.f24140a[pYRGeoLocationError.ordinal()];
        if (i10 == 1) {
            return TtmlNode.ANNOTATION_POSITION_OUTSIDE;
        }
        if (i10 == 2) {
            return "proxy";
        }
        if (i10 == 3) {
            return "forbidden";
        }
        if (i10 == 4) {
            return PlatformUtils.UNKNOWN;
        }
        if (i10 != 5) {
            return null;
        }
        return "inexclusionboundary";
    }

    public static void l1(@NonNull PKRBuyInRegErrorCode pKRBuyInRegErrorCode) {
        k1(Lobby.translateGeoIpError(pKRBuyInRegErrorCode), "");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(WebComponentsEnums.WebBonusesMode webBonusesMode, BigInteger bigInteger) {
        m1(new WebBonusesFragment().initWithMode(webBonusesMode, bigInteger));
    }

    /* access modifiers changed from: private */
    public static void n1(@NonNull Fragment fragment) {
        if (g0.D()) {
            g3.D(fragment, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
        } else {
            g3.O(new c5(fragment));
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void o0(WebComponentsEnums.WebBonusesMode webBonusesMode, BigInteger bigInteger) {
        JsonObject jsonObject;
        if (webBonusesMode != null) {
            int i10 = d.f24141b[webBonusesMode.ordinal()];
            if (i10 == 1) {
                jsonObject = u0.J("sn.instant.bonus", y6.b.DIALOG);
            } else if (i10 == 2) {
                jsonObject = u0.J("sn.instant.mgtickets", y6.b.DIALOG);
            } else if (i10 != 3) {
                jsonObject = null;
            } else {
                jsonObject = u0.J("sn.instant.spins", y6.b.DIALOG);
            }
            if (j.e(jsonObject) && jsonObject != null) {
                jsonObject.addProperty(i.f38600c, (Number) Long.valueOf(bigInteger.longValue()));
                i.j().g((Fragment) null, jsonObject);
            }
        }
    }

    private void p1(@Nullable Fragment fragment, @NonNull Bundle bundle, Navigator.DialogPriority dialogPriority) {
        WebRamFragment initRamScreen = new WebRamFragment().initRamScreen(bundle);
        if (initRamScreen != null) {
            i1(initRamScreen, fragment, dialogPriority);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String q0() {
        return "Mf - invoking App.requestValidationFlow(...)";
    }

    private void q1(@NonNull PYRGeoLocationError pYRGeoLocationError) {
        if (pYRGeoLocationError != this.f24121a) {
            int X1 = MfRAMService.R1().X1();
            if (PYRGeoLocationError.PYRGLE_InExclusionBoundary != pYRGeoLocationError) {
                this.f24126f = X1;
            } else if (this.f24126f != X1) {
                this.f24126f = X1;
            }
            this.f24121a = pYRGeoLocationError;
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void r0(boolean z10) {
        if (z10) {
            Authentication.requestLogout(true);
        }
    }

    static void r1(@Nullable String str, @NonNull PYRGeoLocationError pYRGeoLocationError, @NonNull String str2) {
        if (str != null) {
            g3.A(o1.Q1(str, pYRGeoLocationError, str2, 0, k1.LIVE_PERSON.on()), (Fragment) null, Navigator.DialogPriority.ELEVATED, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s0(boolean z10, boolean z11) {
        if (z10) {
            Authentication.resumeLogout();
        } else if (z11) {
            j1(new WebRamFragment().initAutomaticWithdrawLimit(), (Fragment) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t0() {
        this.f24125e = new b();
        Authentication.requestLogout(true);
    }

    private void t1(@NonNull WebComponentsEnums.WebBonusesMode webBonusesMode, BigInteger bigInteger, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.n("TXTCLI_Accept"), mpsrvConstants.PYRBEButtonNameAccept, new z4(this, webBonusesMode, bigInteger)));
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.n("TXTCLI_Decline"), mpsrvConstants.PYRBEButtonNameDecline, new a5(this, webBonusesMode, bigInteger)));
        arrayList.add(e0(webBonusesMode, bigInteger));
        if (f0.A0().w()) {
            u1(str, str2, arrayList);
            return;
        }
        g3.K(new b8().G0(str, str2, true, arrayList, Boolean.TRUE), (Fragment) null, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }

    private void u1(String str, String str2, List<MessageBoxFragment.AlertScreenButton> list) {
        ActivityExternalHolder.v(str, str2, true, ActivityExternalHolder.b.a(list));
        f0.A0().x(ActivityExternalHolder.d.DIALOG_PROPERTY);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v0() {
        onOpenAccountManagementScreen((Fragment) null, WebRamFragment.addModeToBundle((Bundle) null, WebComponentsEnums.WebRamMode.PASSWORD_SETTINGS), Navigator.DialogPriority.REGULAR);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w0(Navigator.ActionResult actionResult) {
        h1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x0() {
        onOpenSignUp((Fragment) null);
    }

    /* access modifiers changed from: private */
    public void y1(@NonNull String str, @NonNull String str2) {
        if (TextUtils.isEmpty(str)) {
            str = f0.A0().getAppName();
        }
        we.f0.f28664a.j(str2, true, str, false, false, "@info-dialog-style", (String) null, Navigator.DialogPriority.TOP);
    }

    /* access modifiers changed from: protected */
    public void a0(@NonNull String str, @NonNull List<MessageBoxFragment.AlertScreenButton> list, boolean z10) {
        String str2;
        if (Configuration.hasLicenseConfigFeature(PYRLicenseConfigFeature.PYRLCF_PopulationRegister)) {
            str2 = mpsrvConstants.PYRC2LSubmitDocumentsPath;
        } else {
            str2 = WebComponentsConstants.THE_SUBMIT_DOCUMENTS_VERIFICATIONS_TAG;
        }
        list.add(new MessageBoxFragment.AlertScreenButton(str, mpsrvConstants.PYRBEButtonNameSendDocuments, new y4(this, str2, z10)));
    }

    /* access modifiers changed from: protected */
    public void b0(@NonNull StringBuilder sb2, @NonNull VectorString vectorString) {
        Iterator it = vectorString.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            sb2.append("<br><br>");
        }
    }

    /* access modifiers changed from: protected */
    public void c0(@NonNull StringBuilder sb2, @NonNull String str) {
        if (str.length() > 0) {
            sb2.append("<b>");
            sb2.append(str);
            sb2.append("</b><br><br>");
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public MessageBoxFragment.AlertScreenButton d0(@NonNull WebComponentsEnums.WebBonusesMode webBonusesMode, @NonNull BigInteger bigInteger) {
        return new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_More_information"), mpsrvConstants.PYRBEButtonNameMoreInformation, new x4(this, webBonusesMode, bigInteger));
    }

    public void d1(@Nullable Error error) {
        if (b2.i("withReinstateAccountFlow", false)) {
            jf.a i02 = l.j0().i0();
            if (i02 instanceof s0) {
                if (error == null) {
                    ((s0) i02).g0();
                } else {
                    ((s0) i02).n0();
                }
            } else if (i02 != null) {
                i02.C(true, this.f24132l);
            }
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: e1 */
    public void m0(@NonNull String str, boolean z10) {
        if (Configuration.hasLicenseConfigFeature(PYRLicenseConfigFeature.PYRLCF_IDScanOnAccountValidation) || Configuration.getSiteId() == PYRLicense.PYRL_IT || (Configuration.getSiteId() == PYRLicense.PYRL_CZ && (Authorization.isFeatureVisible(mpsrvConstants.PYRHspCzVerifyAccountDialog) || k1.SUMSUB.on()))) {
            PlatformApplication.getInstance().openIdScanVerification(z10);
        } else {
            onContactSupport(str, z10, (Fragment) null);
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public MessageBoxFragment f0() {
        return new b8();
    }

    /* access modifiers changed from: protected */
    public void i1(@NonNull Fragment fragment, @Nullable Fragment fragment2, @NonNull Navigator.DialogPriority dialogPriority) {
        g3.A(fragment, fragment2, dialogPriority, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: protected */
    public void j1(@NonNull Fragment fragment, @Nullable Fragment fragment2) {
        i1(fragment, fragment2, Navigator.DialogPriority.ELEVATED);
    }

    /* access modifiers changed from: protected */
    public void m1(@NonNull Fragment fragment) {
        PlatformApplicationImpl.navigator().presentModal(fragment, (Class<? extends ModalActivity>) null, Navigator.AnimationType.DEFAULT, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: protected */
    public void o1(@NonNull Fragment fragment, @Nullable Fragment fragment2) {
        i1(fragment, fragment2, Navigator.DialogPriority.REGULAR);
    }

    /* access modifiers changed from: protected */
    public void onAccountSummaryMessage(@NonNull String str) {
        MessageBoxFragmentData fragmentData;
        MessageBoxFragment f02 = f0();
        f02.initPlain(str, mpbbaConstants.PYRScreenId_RGReminder);
        if (Regulator.isVerifyAccountCTAVisible() && (fragmentData = f02.getFragmentData()) != null) {
            fragmentData.setAutoDismissOnHrefClick(true);
        }
        j1(f02, (Fragment) null);
    }

    /* access modifiers changed from: protected */
    public void onAccountValidation(@NonNull String str, @NonNull String str2) {
        MfRAMService.R1().a6();
        a3.f30956a.u(this, new f4());
        f0.A0().B1(MfRAMService.R1().x2(), Configuration.getPassword());
    }

    /* access modifiers changed from: protected */
    public void onAccountValidationReminder(@NonNull String str, @NonNull String str2, @NonNull String str3, boolean z10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Close"), "close", new n3(z10)));
        if (!str3.isEmpty()) {
            a0(str3, arrayList, false);
        }
        j1(f0().init(str, str2, (List<MessageBoxFragment.AlertScreenButton>) arrayList, mpbbaConstants.PYRScreenId_AccountValidationReminder), (Fragment) null);
    }

    /* access modifiers changed from: protected */
    public void onAdminInfoMessage(@NonNull String str, @NonNull String str2) {
        if (TextUtils.isEmpty(str)) {
            str = f0.A0().getAppName();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.n("TXTCLI_Close"), "close", new j4()));
        g3.A(new b8().init(str, str2, (List<MessageBoxFragment.AlertScreenButton>) arrayList, mpbbaConstants.PYRScreenId_AdminInfoMessage), (Fragment) null, Navigator.DialogPriority.TOP, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: protected */
    public void onAvcReminder(long j10, boolean z10, @NonNull String str) {
        j1(new WebRamFragment().initAvcReminder(z10, str), (Fragment) null);
    }

    /* access modifiers changed from: protected */
    public void onAvcReminderSW(long j10, boolean z10, @NonNull String str) {
        onOpenAccountManagementScreen((Fragment) null, WebRamFragment.getGenericSWBundle(mpsrvConstants.PYRAVCPathSW, 0, true, z10), Navigator.DialogPriority.ELEVATED);
    }

    /* access modifiers changed from: protected */
    public void onAvcResult(boolean z10, boolean z11, boolean z12) {
        MessageBoxFragment messageBoxFragment;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Close"), "close", new y3(this, z12, z10)));
        if (z11) {
            messageBoxFragment = f0().init(Translation.translate("TXTCLI_AVC_code_validation"), Translation.translate("TXTCLI_AVC_code_will_be_mailed_to_you_ELL"), (List<MessageBoxFragment.AlertScreenButton>) arrayList, mpbbaConstants.PYRScreenId_AvcResult);
        } else {
            messageBoxFragment = f0().init(Translation.translate("TXTCLI_AVC_code_validated"), Translation.translate("TXTCLI_You_have_successfuly_validated_ELL_1"), (List<MessageBoxFragment.AlertScreenButton>) arrayList, mpbbaConstants.PYRScreenId_AvcResult);
        }
        j1(messageBoxFragment, (Fragment) null);
    }

    /* access modifiers changed from: protected */
    public void onBannedByRegualtor(@NonNull String str) {
        int i10 = this.f24124d;
        int i11 = i10 + 1;
        this.f24124d = i11;
        if (i10 == 0) {
            h.h(str, g3.m(), true, new u3(this));
        } else {
            this.f24124d = i11 - 1;
        }
    }

    /* access modifiers changed from: protected */
    public void onCasinoSessionReminderSettings() {
        if (MfRAMService.R1().O4()) {
            l.j0().U(u0.J("sn.casino.session.reminder.notification", y6.b.DIALOG));
        }
    }

    /* access modifiers changed from: protected */
    public void onChangePassword() {
        if (MfRAMService.R1().B3()) {
            l.j0().U(u0.J("sn.reset.pass", y6.b.DIALOG));
        }
    }

    /* access modifiers changed from: protected */
    public void onChangePasswordReminder(@NonNull String str, @NonNull String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Not_Now"), mpsrvConstants.PYRBEButtonNameNotNow, new g5()));
        arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Change_Password"), mpsrvConstants.PYRBEButtonNameChangePassword, new h5(this)));
        j1(f0().init(str, str2, (List<MessageBoxFragment.AlertScreenButton>) arrayList, mpbbaConstants.PYRScreenId_ChangePasswordReminder), (Fragment) null);
    }

    /* access modifiers changed from: protected */
    public void onChestAnimation() {
        Fragment m10 = g3.m();
        if (m10 instanceof o8) {
            g3.f(m10, Navigator.AnimationType.SYMMETRIC, new t4(this));
        } else {
            h1();
        }
    }

    /* access modifiers changed from: protected */
    public void onCompleteAccountVerification(@NonNull String str, @Nullable Fragment fragment) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("title", z2.n("TXTCLI_Verify_My_Account"));
        jsonObject.addProperty(WebRamFragmentImpl.PAYLOAD, str);
        jsonObject.addProperty(TtmlNode.TAG_STYLE, "@narrow-screen-dialog");
        Fragment l32 = MfLobbyService.n1().l3("sn.verify-account-complete", jsonObject);
        if (l32 == null) {
            l32 = new p9().initCompleteAccountVerification(str);
        }
        j1(l32, fragment);
    }

    /* access modifiers changed from: protected */
    public void onConfirmAccountDetails(@Nullable Fragment fragment) {
        JsonObject J = u0.J("sn.async-confirm-account-details", y6.b.DIALOG);
        J.addProperty(TtmlNode.TAG_STYLE, "@narrow-screen-dialog");
        i.j().g((Fragment) null, J);
    }

    /* access modifiers changed from: protected */
    public void onConfirmLimits(@NonNull String str) {
        i.j().g((Fragment) null, u0.K("sn.confirm-limits", str, j0(false)));
    }

    /* access modifiers changed from: protected */
    public void onContactSupport(@Nullable String str, boolean z10, @Nullable Fragment fragment) {
        String tagFromFragment = NavigatorUtils.getTagFromFragment(fragment);
        if (tagFromFragment == null || !g3.W(tagFromFragment)) {
            fragment = null;
        }
        JsonObject K = u0.K("sn.contact.support", str, y6.b.PUSHED);
        K.addProperty("resumeLogoutOnClose", Boolean.valueOf(z10));
        i.j().g(fragment, K);
    }

    /* access modifiers changed from: protected */
    public void onCvlNotification(@NonNull String str, @NonNull String str2) {
        if (new p002if.a().b("sn.tier-up-down")) {
            if (this.f24131k == null) {
                this.f24131k = new te.a();
            }
            this.f24131k.e(te.a.d(str2, str));
            return;
        }
        o1(new WebRamFragment().initCvlNotification(str, str2), (Fragment) null);
    }

    /* access modifiers changed from: protected */
    public void onDepositLimit() {
        i.j().g((Fragment) null, u0.J("sn.change.deposit.limits", y6.b.DIALOG));
    }

    /* access modifiers changed from: protected */
    public void onEmailValidation(@NonNull String str, @NonNull String str2) {
        w1(str, str2, mpbbaConstants.PYRScreenId_EmailValidation);
    }

    /* access modifiers changed from: protected */
    public void onEulaValidation(@NonNull String str) {
        JsonObject K = u0.K("sn.accept.eula", str, y6.b.DIALOG);
        K.addProperty(TtmlNode.TAG_STYLE, "@narrow-screen-dialog");
        l.j0().U(K);
    }

    /* access modifiers changed from: protected */
    public void onForceAccountCreation(@NonNull String str, @NonNull String str2, @Nullable Fragment fragment) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.n("TXTCLI_Open_a_New_Account"), "openNewAccount", new s3(this)));
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.n("TXTCLI_Close"), "close", new t3()));
        g3.K(new b8().G0(str, str2, false, arrayList, Boolean.FALSE), fragment, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: protected */
    public void onForceClientLogout(@NonNull String str, @NonNull String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Logout"), "logout", new g4()));
        MessageBoxFragment f02 = f0();
        f02.init(str, str2, (List<MessageBoxFragment.AlertScreenButton>) arrayList, mpbbaConstants.PYRScreenId_ForceClientLogout);
        if (f02.getFragmentData() != null) {
            f02.getFragmentData().setAutoDismissOnLogout(true);
        }
        i1(f02, (Fragment) null, Navigator.DialogPriority.TOP);
    }

    /* access modifiers changed from: protected */
    public void onFreeSpinsAcceptError(@NonNull String str, @NonNull String str2) {
        w1(str, str2, mpbbaConstants.PYRScreenId_FreeSpinsAcceptError);
    }

    /* access modifiers changed from: protected */
    public void onFreeSpinsAwarded(int i10, @NonNull String str, @NonNull String str2) {
        t1(WebComponentsEnums.WebBonusesMode.FREE_SPINS_BONUSES, BigInteger.valueOf((long) i10), str, str2);
        MfRAMService.R1().R5();
    }

    /* access modifiers changed from: protected */
    public void onFreeSpinsExpiring(int i10, @NonNull String str, @NonNull String str2) {
        g1(WebComponentsEnums.WebBonusesMode.FREE_SPINS_BONUSES, BigInteger.valueOf((long) i10), str, str2);
        MfRAMService.R1().R5();
    }

    public void onGeoLocationError(@NonNull PYRGeoLocationError pYRGeoLocationError, @NonNull String str) {
        a3.f30956a.u(this, new e5(str, pYRGeoLocationError));
        if (c7.J1()) {
            this.f24126f = MfRAMService.R1().X1();
        }
        q1(pYRGeoLocationError);
        i2.i(this.f24127g);
        this.f24127g = null;
    }

    /* access modifiers changed from: protected */
    public void onGeoLocationPending(@NonNull String str) {
        boolean i10 = b2.i("geoComplyToasts", false);
        a3.f30956a.u(this, new o3(str, i10));
        if (i10) {
            g3.O(new c(str));
        }
    }

    /* access modifiers changed from: protected */
    public void onHandleMigration(@Nullable Fragment fragment) {
        if (Authentication.useWebMigration()) {
            onWebMigration(fragment);
        } else {
            onMigrationWarning("", Translation.getMigrationWarning(), fragment);
        }
    }

    /* access modifiers changed from: protected */
    public void onHandleURL(@NonNull String str, @Nullable Fragment fragment) {
        if (!p1.u(str)) {
            return;
        }
        if (!Engine.handlePokerURL(str)) {
            if (!nf.d.f39372a.t(UrlUtils.safeParseUri("MfAsyncRequestHandler", str), fragment) && !PlatformApplication.getInstance().openExternalUrl(str)) {
                Logger.log(true, "onHandleURL() failed");
            }
        } else if (fragment instanceof m) {
            g3.d(fragment);
        }
    }

    /* access modifiers changed from: protected */
    public void onInstantBonuseAcceptError(@NonNull String str, @NonNull String str2) {
        w1(str, str2, mpbbaConstants.PYRScreenId_InstantBonusAcceptError);
    }

    /* access modifiers changed from: protected */
    public void onInstantBonuseAwarded(int i10, @NonNull String str, @NonNull String str2) {
        t1(WebComponentsEnums.WebBonusesMode.INSTANT_BONUSES, BigInteger.valueOf((long) i10), str, str2);
    }

    /* access modifiers changed from: protected */
    public void onInstantBonuseCleared(@NonNull String str, @NonNull String str2) {
        if (p1.u(str)) {
            str2 = str + "\n\n" + str2;
        }
        h.g(str2, g3.m(), true);
        MfRAMService.R1().R5();
    }

    /* access modifiers changed from: protected */
    public void onInstantBonuseExpiring(int i10, @NonNull String str, @NonNull String str2) {
        g1(WebComponentsEnums.WebBonusesMode.INSTANT_BONUSES, BigInteger.valueOf((long) i10), str, str2);
        MfRAMService.R1().R5();
    }

    /* access modifiers changed from: protected */
    public void onLastLogin(@Nullable String str, @NonNull String str2) {
        int X1;
        if (q.l().r0() && this.f24123c != (X1 = MfRAMService.R1().X1())) {
            this.f24123c = X1;
            if (p1.u(str)) {
                str2 = str + "\n\n" + str2;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.n("TXTCLI_Close"), "close", new e4()));
            g3.K(new b8().G0(str, str2, true, arrayList, Boolean.FALSE), (Fragment) null, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
        }
    }

    /* access modifiers changed from: protected */
    public void onLifeTimeDepositLimit(@NonNull String str) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("title", z2.n("TXTCLI_Initial_Acknowledgement_Reques_ELL"));
        jsonObject.addProperty(WebRamFragmentImpl.PAYLOAD, str);
        WebRamFragment l32 = MfLobbyService.n1().l3("sn.lifetime-deposit-limits", jsonObject);
        if (l32 == null) {
            l32 = new p9().initDepositThreshold(str);
        }
        j1(l32, (Fragment) null);
    }

    /* access modifiers changed from: protected */
    public void onLocationPermissionMissing(@NonNull PYRLocationPermissionMissing pYRLocationPermissionMissing) {
        g0();
        String str = this.f24130j;
        if (str == null || !g3.W(str)) {
            Navigator.PresentationRequest a10 = w1.Q.a();
            a10.setPriority(Navigator.DialogPriority.ELEVATED);
            this.f24130j = g3.w(a10);
        }
    }

    /* access modifiers changed from: protected */
    public void onLogout() {
        Runnable runnable = this.f24128h;
        if (runnable != null) {
            runnable.run();
            this.f24128h = null;
        }
    }

    /* access modifiers changed from: protected */
    public void onLogoutAndShowMessage(@NonNull String str, @NonNull String str2) {
        if (!MfRAMService.R1().B3()) {
            y1(str, str2);
        } else {
            Authentication.requestLogout(true);
        }
        this.f24129i = new a(str, str2);
    }

    /* access modifiers changed from: protected */
    public void onLogoutMessage(@NonNull String str, @NonNull String str2) {
        if (!TextUtils.isEmpty(str2)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Close"), "close", new f5()));
            j1(f0().init(new MessageBoxFragmentData().setTitle(str).setMessage(str2).setButtons(arrayList).setUseWebView(true).setStyleHyperLinkColor(true).setScreenName(mpbbaConstants.PYRScreenId_LogoutMessage)), (Fragment) null);
            return;
        }
        Authentication.resumeLogout();
    }

    /* access modifiers changed from: protected */
    public void onLogoutValidationReminder(long j10, @NonNull String str, @NonNull String str2, @NonNull String str3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Close"), "close", new f5()));
        if (!str3.isEmpty()) {
            a0(str3, arrayList, true);
        }
        MessageBoxFragment f02 = f0();
        f02.init(str, str2, (List<MessageBoxFragment.AlertScreenButton>) arrayList, mpbbaConstants.PYRScreenId_LogoutValidationReminder);
        j1(f02, (Fragment) null);
    }

    /* access modifiers changed from: protected */
    public void onMigrationWarning(@NonNull String str, @NonNull String str2, @Nullable Fragment fragment) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Close"), "close", (Runnable) null));
        arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Logout"), "logout", new r4()));
        j1(f0().init(str, str2, (List<MessageBoxFragment.AlertScreenButton>) arrayList, mpbbaConstants.PYRScreenId_MigrationWarning), fragment);
    }

    /* access modifiers changed from: protected */
    public void onMigrationWithAccountCreation(@NonNull String str, @Nullable Fragment fragment) {
        g3.D(new p9().initQuickAccountCreation(str), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: protected */
    public void onMilestoneCounterUpdated(@NonNull String str) {
        f0.N1(str, 1);
    }

    /* access modifiers changed from: protected */
    public void onMilestoneStatusUpdated(long j10, @NonNull String str, @NonNull String str2, @NonNull String str3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Close"), "close", (Runnable) null));
        if (str3.length() > 0) {
            arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_More_information"), mpsrvConstants.PYRBEButtonNameMoreInformation, new r3(str3)));
        }
        j1(f0().init(str2, str, (List<MessageBoxFragment.AlertScreenButton>) arrayList, mpbbaConstants.PYRScreenId_MilestoneStatusUpdated), (Fragment) null);
    }

    /* access modifiers changed from: protected */
    public void onMiniGameTicketAcceptError(@NonNull String str, @NonNull String str2) {
        w1(str, str2, mpbbaConstants.PYRScreenId_MiniGameTicketAcceptError);
    }

    /* access modifiers changed from: protected */
    public void onMiniGameTicketAwarded(@NonNull BigInteger bigInteger, long j10, long j11, boolean z10, @NonNull String str, @NonNull String str2, @NonNull String str3) {
        BigInteger bigInteger2 = bigInteger;
        if (k1.SINGLE_REEL_GAMES.on()) {
            ArrayList arrayList = new ArrayList();
            if (z10) {
                arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.n("TXTCLI_Play_Now"), "playNow", new h4(this, bigInteger, j11, j10)));
            } else {
                arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.n("TXTCLI_Accept"), mpsrvConstants.PYRBEButtonNameAccept, new i4(this, bigInteger)));
                arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.n("TXTCLI_Decline"), mpsrvConstants.PYRBEButtonNameDecline, new k4(this, bigInteger)));
            }
            arrayList.add(d0(WebComponentsEnums.WebBonusesMode.MINI_GAMES_TICKETS, bigInteger));
            if (z10) {
                arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.n("TXTCLI_Close"), "close", (Runnable) null));
            }
            g3.K(new b8().init(str, str2, (List<MessageBoxFragment.AlertScreenButton>) arrayList, mpbbaConstants.PYRScreenId_MiniGameTicketAwarded), (Fragment) null, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
        }
        MfRAMService.R1().R5();
    }

    /* access modifiers changed from: protected */
    public void onMiniGameTicketExpiring(@Nullable BigInteger bigInteger, @NonNull String str, @NonNull String str2) {
        if (k1.SINGLE_REEL_GAMES.on()) {
            g1(WebComponentsEnums.WebBonusesMode.MINI_GAMES_TICKETS, bigInteger, str, str2);
        }
        MfRAMService.R1().R5();
    }

    /* access modifiers changed from: protected */
    public void onMultiPurposeChestIssued() {
        i.j().g((Fragment) null, u0.J("sn.mpc-issued", j0(false)));
    }

    /* access modifiers changed from: protected */
    public void onOpenAccountManagementScreen(@Nullable Fragment fragment, @NonNull Bundle bundle, @NonNull Navigator.DialogPriority dialogPriority) {
        Serializable serializable = bundle.getSerializable(WebRamFragmentImpl.MODE);
        if (serializable == null || serializable == WebComponentsEnums.WebRamMode.GENERIC_SW) {
            p1(fragment, bundle, dialogPriority);
        } else {
            WebComponentsEnums.WebRamMode webRamMode = (WebComponentsEnums.WebRamMode) serializable;
            String a10 = s.a(webRamMode.getScreenName());
            JsonObject J = u0.J(a10, y6.b.DIALOG);
            J.addProperty("title", z2.n(webRamMode.getTitleTranslationTag()));
            Serializable serializable2 = bundle.getSerializable(DataLayer.EVENT_KEY);
            if (serializable2 != null) {
                J.addProperty(DataLayer.EVENT_KEY, serializable2.toString());
            }
            Serializable serializable3 = bundle.getSerializable("title");
            if (!(serializable2 == null || serializable3 == null)) {
                J.addProperty("title", serializable3.toString());
            }
            WebRamFragment l32 = MfLobbyService.n1().l3(a10, J);
            if (l32 != null) {
                i1(l32, fragment, dialogPriority);
            } else {
                p1(fragment, bundle, dialogPriority);
            }
        }
        MfRAMService.R1().r6("/embedded/modal/notifications/gamstop-exclusion".equals(bundle.getString(WebRamFragmentImpl.PATH)));
    }

    /* access modifiers changed from: protected */
    public void onOpenCashierCashout(@Nullable Fragment fragment) {
        z1(new v3(this, fragment));
    }

    /* access modifiers changed from: protected */
    public void onOpenCashierDeposit(@Nullable Fragment fragment) {
        if (fragment == null) {
            NavigatorScreenDescription h02 = h0("sn.account");
            if (h02 == null || h02.getType() != ScreenType.DIALOG) {
                z1(new b4(this, fragment));
            } else {
                PlatformApplicationImpl.navigator().scheduleTask(new a4(this), (Navigator.OnCompletedListener) null);
            }
        } else {
            z1(new c4(this, fragment));
        }
    }

    /* access modifiers changed from: protected */
    public void onOpenCashierHistory(@Nullable Fragment fragment) {
        z1(new d4(this, fragment));
    }

    /* access modifiers changed from: protected */
    public void onOpenChestAnimationWithChestId(@Nullable String str, @Nullable Fragment fragment) {
        JsonObject K = u0.K("sn.chest.opening.game", str, j0(true));
        if (g0.F()) {
            u0.E(K, "@wide-screen-dialog");
        }
        i.j().g((Fragment) null, K);
    }

    /* access modifiers changed from: protected */
    public void onOpenIce(@Nullable String str, @Nullable Fragment fragment) {
        nf.d.f39372a.t(UrlUtils.safeParseUri("MfAsyncRequestHandler.onOpenIce", "pokerstarscasinouk://" + str), fragment);
    }

    /* access modifiers changed from: protected */
    public void onOpenIdScanVerification(boolean z10) {
        if (k1.SUMSUB.on()) {
            o o10 = ff.a.c().o();
            if (o10 != null) {
                o10.a(z10);
                return;
            }
            return;
        }
        PlatformApplicationImpl.getInstance().openIdScanVerificationExternal(z10);
    }

    /* access modifiers changed from: protected */
    public void onOpenLivePerson(@Nullable String str, @Nullable Fragment fragment) {
        String str2;
        if (k1.LIVE_PERSON.on()) {
            i j10 = i.j();
            if (Authentication.isLoggedIn()) {
                str2 = "sn.live_person_auth";
            } else {
                str2 = "sn.live_person";
            }
            j10.g(fragment, u0.J(str2, y6.b.PUSHED));
        }
    }

    /* access modifiers changed from: protected */
    public void onOpenMigrationConfirmationPage(@Nullable PYRLicense pYRLicense, @Nullable Fragment fragment) {
        q f10 = q.f(pYRLicense);
        if (f10 == null) {
            return;
        }
        if (!MfRAMService.R1().B3()) {
            e3.c((Fragment) null, f10.o());
            return;
        }
        l.j0().v0();
        this.f24128h = new m4(f10);
        Authentication.requestLogout(true);
    }

    /* access modifiers changed from: protected */
    public void onOpenMigrationDownloadPage(@Nullable String str, @Nullable String str2, @Nullable PYRLicense pYRLicense, @Nullable Fragment fragment) {
        int X1 = MfRAMService.R1().X1();
        if (this.f24122b != X1) {
            this.f24122b = X1;
            q f10 = q.f(pYRLicense);
            if (f10 != null) {
                String x12 = MfLobbyService.n1().x1(f10);
                if (p1.u(x12)) {
                    if (TextUtils.isEmpty(str)) {
                        str = f0.A0().getAppName();
                    }
                    String str3 = str;
                    ArrayList arrayList = new ArrayList();
                    String n10 = z2.n("TXTCLI_Download");
                    String n11 = z2.n("TXTCLI_Close");
                    arrayList.add(new MessageBoxFragment.AlertScreenButton(n10, mpsrvConstants.PYRBEButtonNameDownload, new d5(x12)));
                    arrayList.add(new MessageBoxFragment.AlertScreenButton(n11, "close", (Runnable) null));
                    g3.K(new b8().G0(str3, str2, false, arrayList, Boolean.FALSE), fragment, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onOpenMiniGame(@Nullable String str, @Nullable PYRMiniGameType pYRMiniGameType, @Nullable Fragment fragment) {
        if (k1.SINGLE_REEL_GAMES.on() && pYRMiniGameType != null && !xf.d.n()) {
            switch (d.f24142c[pYRMiniGameType.ordinal()]) {
                case 1:
                case 2:
                    if (str != null) {
                        MiniGameInfo miniGameInfo = new MiniGameInfo();
                        miniGameInfo.setMiniGameType(pYRMiniGameType);
                        miniGameInfo.setTag(str);
                        k0.u(miniGameInfo);
                        return;
                    }
                    return;
                case 3:
                case 4:
                case 5:
                case 6:
                    n1(new m9().init(str, pYRMiniGameType));
                    return;
                default:
                    return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onOpenNewStarsWebScreen(@NonNull String str, @NonNull String str2, @Nullable Fragment fragment) {
        o1(new StarsWebFragment().initUrl(str, str2), fragment);
    }

    /* access modifiers changed from: protected */
    public void onOpenOneTimePin(@Nullable Fragment fragment) {
        o1(new WebRamFragment().initOneTimePin(), fragment);
    }

    /* access modifiers changed from: protected */
    public void onOpenPlaid(@Nullable String str, @Nullable Fragment fragment) {
        Fragment fragment2;
        androidx.fragment.app.s sVar;
        if (fragment == null) {
            fragment2 = g3.m();
        } else {
            fragment2 = fragment;
        }
        if (fragment != null) {
            sVar = fragment2.getActivity();
        } else {
            sVar = null;
        }
        if (str == null || !(sVar instanceof BaseActivityImpl)) {
            a3.f30956a.u(f.PLAID, new n4(str));
            return;
        }
        k l10 = ff.a.c().l();
        if (l10 != null) {
            l10.a(sVar, str);
        }
    }

    /* access modifiers changed from: protected */
    public void onOpenSignUp(@Nullable Fragment fragment) {
        if (q.l().F0()) {
            f1(new ee.j().init());
        } else if (j4.f31247a.V()) {
            b0.m(new s4(this));
        } else {
            f1(tc.C1());
        }
    }

    /* access modifiers changed from: protected */
    public void onOpenStarsPin(@Nullable Fragment fragment) {
        o1(new WebRamFragment().initSettingsStarPin(), fragment);
    }

    /* access modifiers changed from: protected */
    public void onOpenStarsRewardsChestsList(@Nullable Fragment fragment) {
        i.j().g(fragment, u0.J("sn.chests", j0(false)));
    }

    /* access modifiers changed from: protected */
    public void onOpenTierUpDown(@NonNull Bundle bundle) {
        if (MfRAMService.R1().B3()) {
            WebNotificationFragment init = new WebNotificationFragment().init();
            Bundle bundle2 = NavigatorBundleUtils.getBundle(init.getArguments());
            bundle2.putAll(bundle);
            init.setArguments(bundle2);
            j1(init, (Fragment) null);
        }
    }

    /* access modifiers changed from: protected */
    public void onOpenTwitch(@Nullable Fragment fragment) {
        o1(new TwitchFragment().init(), fragment);
    }

    /* access modifiers changed from: protected */
    public void onOpenVip(@Nullable String str, @Nullable Fragment fragment) {
        o1(new WebVipStoreFragment().init(), fragment);
    }

    /* access modifiers changed from: protected */
    public void onPendingFounds() {
        i.j().g((Fragment) null, u0.J("sn.pending.funds", y6.b.DIALOG));
    }

    /* access modifiers changed from: protected */
    public void onPeriodicSessionReminder(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
        MessageBoxFragment messageBoxFragment;
        WeakReference<MessageBoxFragment> weakReference = this.f24133m;
        if (!(weakReference == null || (messageBoxFragment = weakReference.get()) == null)) {
            PlatformApplicationImpl.navigator().dismiss((Fragment) messageBoxFragment, Navigator.AnimationType.DEFAULT, (Navigator.OnCompletedListener) null);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(str3, mpsrvConstants.PYRBEButtonNameKeepPlaying, (Runnable) null));
        if (!str4.isEmpty()) {
            arrayList.add(new MessageBoxFragment.AlertScreenButton(str4, mpsrvConstants.PYRBEButtonNameStopPlaying, new p3()));
        }
        MessageBoxFragment f02 = f0();
        f02.init(str, str2, (List<MessageBoxFragment.AlertScreenButton>) arrayList, mpbbaConstants.PYRScreenId_PeriodicSessionReminder);
        this.f24133m = new WeakReference<>(f02);
        i1(f02, (Fragment) null, Navigator.DialogPriority.HIGH);
    }

    /* access modifiers changed from: protected */
    public void onPlayerBlacklistedNotify(@NonNull Error error, @NonNull String str, @NonNull String str2, boolean z10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Close"), "close", (Runnable) null));
        MessageBoxFragment f02 = f0();
        f02.init(new MessageBoxFragmentData().setTitle(str).setMessage(str2).setButtons(arrayList).setScreenName(mpbbaConstants.PYRScreenId_PlayerBlacklistedNotify).setAutoDismissOnLogout(false));
        if (z10) {
            j1(f02, (Fragment) null);
        } else {
            PlatformApplication.getInstance().postDelayed(new o4(this, f02), 125);
        }
        MfRAMService.R1().q6(true);
    }

    /* access modifiers changed from: protected */
    public void onPlayerForceCashout() {
        Fragment m10 = g3.m();
        y6.b bVar = y6.b.PUSHED;
        if (m10 == null || !g3.u(m10)) {
            m10 = null;
            bVar = j0(false);
        }
        i.j().g(m10, u0.J("sn.cashout", bVar));
    }

    /* access modifiers changed from: protected */
    public void onPreventLogin(@NonNull String str, @NonNull String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Close"), "close", new x3()));
        arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Contact_Support"), "contact-support", new z3(this)));
        i1(f0().init(str, str2, (List<MessageBoxFragment.AlertScreenButton>) arrayList, mpbbaConstants.PYRScreenId_ForceClientLogout), (Fragment) null, Navigator.DialogPriority.TOP);
    }

    /* access modifiers changed from: protected */
    public void onPromoAfterRegistration(@Nullable Fragment fragment) {
        l.j0().x();
    }

    /* access modifiers changed from: protected */
    public void onRGReminder(@NonNull String str, @NonNull String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_OK"), mpsrvConstants.PYRBEButtonNameOk, (Runnable) null));
        MessageBoxFragment f02 = f0();
        f02.init(str, str2, (List<MessageBoxFragment.AlertScreenButton>) arrayList, mpbbaConstants.PYRScreenId_RGReminder);
        j1(f02, (Fragment) null);
    }

    /* access modifiers changed from: protected */
    public void onReactivateDormantAccountMessage(@NonNull String str, @NonNull String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Yes"), mpsrvConstants.PYRBEButtonNameYes, new q3()));
        arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_No"), mpsrvConstants.PYRBEButtonNameNo, (Runnable) null));
        MessageBoxFragment f02 = f0();
        f02.init(str, str2, (List<MessageBoxFragment.AlertScreenButton>) arrayList, mpbbaConstants.PYRScreenId_ReactivateDormantAccountMessage);
        j1(f02, (Fragment) null);
    }

    /* access modifiers changed from: protected */
    public void onRealMoneyForm(@Nullable String str, @Nullable Fragment fragment) {
        boolean z10;
        if (!Authorization.isPlayMoneyOnly()) {
            boolean z11 = false;
            if (str == null || !MfRAMService.R1().C3() || !b2.i("migrationSkipDataIntegrity", false)) {
                boolean U = j4.f31247a.U();
                if (MfRAMService.R1().F2() == null || !MfRAMService.R1().F2().getFirstDeposit()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (U && !z10) {
                    z11 = true;
                }
                if (z11) {
                    b0.j(new q4());
                } else {
                    g3.A(new o9().init(str), fragment, Navigator.DialogPriority.ELEVATED, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
                }
            } else {
                a3.f30956a.u(this, new p4());
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onReloginRequest() {
        Authentication.relogin();
    }

    /* access modifiers changed from: protected */
    public void onRequestLogin(@Nullable Fragment fragment) {
        l.j0().F();
    }

    /* access modifiers changed from: protected */
    public void onSelfExclude(@NonNull String str, @NonNull String str2) {
        i.j().g((Fragment) null, u0.J("sn.change.exclusion", y6.b.DIALOG));
    }

    /* access modifiers changed from: protected */
    public void onSelfExcludeCashout(@NonNull String str, @NonNull String str2) {
        g3.K(new b8().E0(str, str2, true, new MessageBoxFragment.AlertScreenButton(z2.n("TXTCLI_Cash_Out"), "cashOut", new u4(this))), (Fragment) null, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: protected */
    public void onServerMessage(@NonNull String str, @NonNull String str2) {
        y1(str, str2);
    }

    /* access modifiers changed from: protected */
    public void onSessionStatus(long j10, @NonNull PYRRequestTrigger pYRRequestTrigger, @NonNull SessionStatus sessionStatus) {
    }

    /* access modifiers changed from: protected */
    public void onShowLugasDialog() {
        g3.K(new r(), (Fragment) null, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: protected */
    public void onShowMitId(@Nullable Fragment fragment) {
        if (b2.i("withMitidV2", false)) {
            f0.A0().openMitId();
        } else {
            i1(new MitIdWebFragment(), fragment, Navigator.DialogPriority.ELEVATED);
        }
    }

    /* access modifiers changed from: protected */
    public void onShowOfflineEvents(@NonNull OfflineEvents offlineEvents) {
        StringBuilder sb2 = new StringBuilder();
        c0(sb2, offlineEvents.getSubTitle());
        b0(sb2, offlineEvents.getTransactions());
        b0(sb2, offlineEvents.getAccountUpdates());
        o1(f0().init(offlineEvents.getTitle(), sb2.toString(), mpbbaConstants.PYRScreenId_ShowOfflineEvents), (Fragment) null);
    }

    /* access modifiers changed from: protected */
    public void onShowRAMViaGenericMode(@NonNull String str, @Nullable Fragment fragment) {
        try {
            j1(new WebRamFragment().initGenericScreen(Integer.parseInt(str), false), fragment);
        } catch (NumberFormatException e10) {
            LogUtils.logExceptionWithMessage(false, "Generic dialog id payload wrong format", e10);
        }
    }

    /* access modifiers changed from: protected */
    public void onShowReinstateDialog(@NonNull PYRAccountReinstateType pYRAccountReinstateType, @Nullable Fragment fragment) {
        jf.a i02;
        if (b2.i("withReinstateAccountFlow", false) && (i02 = l.j0().i0()) != null) {
            this.f24132l = pYRAccountReinstateType;
            i02.C(false, pYRAccountReinstateType);
        }
    }

    /* access modifiers changed from: protected */
    public void onShowSimpleMessage(@NonNull Notifications.MessageBoxNotificationData messageBoxNotificationData, @Nullable Fragment fragment) {
        MessageBoxFragmentData messageBoxFragmentData = new MessageBoxFragmentData();
        messageBoxFragmentData.setTitle(messageBoxNotificationData.getTitle());
        messageBoxFragmentData.setMessage(messageBoxNotificationData.getMessage());
        messageBoxFragmentData.setAutoDismissOnHrefClick(messageBoxNotificationData.isDismissParentOnAck());
        messageBoxFragmentData.setScreenName(messageBoxNotificationData.getScreenId());
        messageBoxFragmentData.addCloseButton();
        v1(messageBoxFragmentData);
    }

    public void onShowUkaYoungUserDialog(@NonNull String str, @NonNull String str2, @Nullable VectorLimitInfo vectorLimitInfo, @Nullable Fragment fragment) {
        l.j0().M(str, str2, vectorLimitInfo);
    }

    /* access modifiers changed from: protected */
    public void onShowWebCashier(@Nullable String str, @Nullable Fragment fragment) {
        z1(new w3(this, str, fragment));
    }

    /* access modifiers changed from: protected */
    public void onSmsValidation() {
        i.j().g((Fragment) null, u0.J("sn.sms-validation", y6.b.DIALOG));
    }

    /* access modifiers changed from: protected */
    public void onStarsRewardsInfo() {
        y6.l("sn.starsrewards.info", y6.b.OVERLAY, StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE);
    }

    /* access modifiers changed from: protected */
    public void onStarsRewardsOptIn() {
        y6.l("sn.starsrewards.optin", y6.b.DIALOG, StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE);
    }

    /* access modifiers changed from: protected */
    public void onUnsolicitedNotification() {
        j1(new WebNotificationFragment().init(), (Fragment) null);
    }

    /* access modifiers changed from: protected */
    public void onValueProposition(@NonNull String str, @Nullable Fragment fragment) {
        j1(new WebRamFragment().initValueProposition(str), fragment);
    }

    public void onVerifyEmail(@Nullable Fragment fragment) {
        i.j().g(g3.m(), u0.J("sn.verify-email", y6.b.ADAPT));
    }

    /* access modifiers changed from: protected */
    public void onVerifyWithdrawalMethod(@Nullable Fragment fragment) {
        l.j0().c0();
    }

    /* access modifiers changed from: protected */
    public void onWeakPassword() {
        l.j0().U(u0.J("sn.weak-password", y6.b.OVERLAY));
    }

    /* access modifiers changed from: protected */
    public void onWebMigration(@Nullable Fragment fragment) {
        l.j0().d0();
    }

    public void s1() {
        this.f24121a = PYRGeoLocationError.PYRGLE_None;
        this.f24126f = 0;
    }

    /* access modifiers changed from: protected */
    public void v1(@NonNull MessageBoxFragmentData messageBoxFragmentData) {
        PlatformApplicationImpl.navigator().presentDialog(f0().init(messageBoxFragmentData), (Class<? extends DialogActivity>) null, (Fragment) null, Navigator.DialogPriority.TOP, Navigator.AnimationType.DEFAULT, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: protected */
    public void w1(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        x1(str, str2, false, str3);
    }

    /* access modifiers changed from: protected */
    public void x1(@Nullable String str, @NonNull String str2, boolean z10, @Nullable String str3) {
        if (str3 == null) {
            str3 = mpbbaConstants.PYRScreenId_Unknown;
        }
        v1(new MessageBoxFragmentData().setTitle(str).setMessage(str2).setAutoDismissOnHrefClick(z10).setScreenName(str3).addCloseButton());
    }

    public void z1(@NonNull Runnable runnable) {
        if (Regulator.showEmailVerificationBeforeCashier()) {
            onVerifyEmail((Fragment) null);
        } else {
            runnable.run();
        }
    }

    /* access modifiers changed from: protected */
    public void onAvcReminder(long j10, boolean z10, @NonNull String str, @NonNull PYRAccountValidationEventType pYRAccountValidationEventType) {
        if (z10 || !b0.f40588a.d()) {
            String name = pYRAccountValidationEventType.name();
            if (name != null && name.startsWith("PYRAVE_")) {
                name = name.substring(7).toLowerCase(Locale.ROOT);
            }
            Bundle addModeToBundle = WebRamFragment.addModeToBundle((Bundle) null, z10 ? WebComponentsEnums.WebRamMode.AVC_REMINDER_ON_LOGOUT : WebComponentsEnums.WebRamMode.AVC_REMINDER_ON_LOGIN);
            addModeToBundle.putString(DataLayer.EVENT_KEY, name);
            addModeToBundle.putString("title", str);
            onOpenAccountManagementScreen((Fragment) null, addModeToBundle, Navigator.DialogPriority.ELEVATED);
        }
    }

    /* access modifiers changed from: protected */
    public void onPeriodicSessionReminder(@NonNull String str) {
        p9 p9Var = new p9();
        Bundle a10 = p9.P.a(mpsrvConstants.PYREsRealityCheckPath, 0, true, false, "sn.web-reality-check");
        a10.putString(WebRamFragmentImpl.PAYLOAD, str);
        p9Var.initRamScreen(a10);
        i1(p9Var, (Fragment) null, Navigator.DialogPriority.ELEVATED);
    }
}
