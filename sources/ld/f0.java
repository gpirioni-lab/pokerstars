package ld;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.c;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.e0;
import ce.x;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.activities.ActivityExternalHolder;
import com.pokerstars.casinog.activities.GameRootActivity;
import com.pokerstars.casinog.activities.MainActivity;
import com.pokerstars.casinog.activities.MainActivityBase;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.casinog.fragments.j8;
import com.pokerstars.casinog.fragments.kb;
import com.pokerstars.casinog.fragments.x7;
import com.pokerstars.mf.MfAuthorizationServiceDelegate;
import com.pokerstars.mf.MfConfigServiceDelegate;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfPokerDelegate;
import com.pokerstars.mf.MfPreferencesDelegate;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.MfStarsCRM;
import com.pokerstars.mf.MfStarsCRMModelDelegate;
import com.pokerstars.mf.MfTableServiceDelegate;
import com.pokerstars.mf.a2;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.b0;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.b7;
import com.pokerstars.mf.c7;
import com.pokerstars.mf.casinoraces.MfCasinoRacesProvider;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.d8;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.h0;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.poker.MfPokerSettingsDelegate;
import com.pokerstars.mf.t;
import com.pokerstars.mf.t1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.api.components.starsweb.BalanceModule;
import com.pokerstars.mpbba.api.utils.CashierServiceAdapter;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.utils.LogUtils;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.PKRGameItemType;
import com.pokerstars.mppoker.Settings;
import com.pokerstars.mpsrv.ActionRequest;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.IError;
import com.pokerstars.mpsrv.PYREnvironment;
import com.pokerstars.mpsrv.PYRLimitedLoginMode;
import com.pokerstars.mpsrv.PYRLoginAction;
import com.pokerstars.mpsrv.RevalidationOptions;
import com.pokerstars.mpsrv.SrvAppDelegate;
import com.pokerstars.mpsrv.SrvDelegate;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.UserInfo;
import com.pokerstars.mpsrv.VectorString;
import com.pokerstars.mpsrv.impl.SrvAppDelegateImpl;
import com.pokerstars.mpsrv.impl.SrvApplicationImpl;
import com.squareup.picasso.u;
import g2.a;
import hf.u0;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.Pair;
import le.c0;
import okhttp3.OkHttpClient;
import se.r0;
import vf.k0;
import vf.q;
import vf.w;
import we.c2;
import we.g0;
import we.k2;
import we.o0;
import we.o1;
import we.p1;
import we.s;
import we.x0;
import we.z0;

public class f0 extends d1 {
    public static final Handler M = new Handler(Looper.getMainLooper());
    @Nullable
    protected static f0 N;
    private static UUID O;
    private static boolean P;
    private static final HashSet<String> Q = new HashSet<>();
    @Nullable
    public Map<String, String> A = null;
    private String B;
    /* access modifiers changed from: private */
    public boolean C = false;
    /* access modifiers changed from: private */
    public long D = 0;
    /* access modifiers changed from: private */
    @Nullable
    public sd.e E;
    private boolean F = false;
    @NonNull
    private List<ud.a> G = new ArrayList();
    /* access modifiers changed from: private */
    public boolean H = false;
    @Nullable
    private MfTableServiceDelegate I = null;
    private s J = null;
    private e0<Boolean> K = new c(this);
    private final c7 L = new c7();

    /* renamed from: c  reason: collision with root package name */
    private final long f26602c = SystemClock.elapsedRealtime();

    /* renamed from: d  reason: collision with root package name */
    private final MfPreferencesDelegate f26603d = new f();

    /* renamed from: e  reason: collision with root package name */
    private HashSet<String> f26604e = new HashSet<>();

    /* renamed from: f  reason: collision with root package name */
    private boolean f26605f = false;

    /* renamed from: g  reason: collision with root package name */
    private final short f26606g = 3901;

    /* renamed from: h  reason: collision with root package name */
    private final short f26607h = 3905;

    /* renamed from: i  reason: collision with root package name */
    private boolean f26608i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private MfPokerSettingsDelegate f26609j;

    /* renamed from: k  reason: collision with root package name */
    private Authentication.Listener f26610k;

    /* renamed from: l  reason: collision with root package name */
    private Authentication.Listener f26611l;

    /* renamed from: m  reason: collision with root package name */
    private gf.a f26612m;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    public c0 f26613n;

    /* renamed from: o  reason: collision with root package name */
    private t6 f26614o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public long f26615p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public long f26616q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private MfConfigServiceDelegate f26617r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private MfAuthorizationServiceDelegate f26618s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private MfPokerDelegate f26619t;

    /* renamed from: u  reason: collision with root package name */
    private ConnectivityManager f26620u;

    /* renamed from: v  reason: collision with root package name */
    private int f26621v = 1;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    public String f26622w;

    /* renamed from: x  reason: collision with root package name */
    private Uri f26623x = null;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    private WeakReference<Fragment> f26624y = new WeakReference<>((Object) null);

    /* renamed from: z  reason: collision with root package name */
    private MfStarsCRMModelDelegate f26625z;

    class a extends MfPokerSettingsDelegate {
        a() {
        }

        public void d(boolean z10) {
            if (z10) {
                w.c();
            }
            if (f0.this.E != null) {
                f0.this.E.remove("snow-plow-app-entity");
                f0.this.E.add("snow-plow-app-entity");
            }
            MfAppHealthClient.r(new e0(z10));
            MfLobbyService.n1().t2(false);
        }
    }

    class b extends MfTableServiceDelegate {
        b() {
        }

        public void d0(@NonNull vf.b bVar, int i10) {
            if (!com.pokerstars.casinog.fragments.c7.J1()) {
                g3.E(com.pokerstars.casinog.fragments.c7.M1(), GameRootActivity.class, Navigator.AnimationType.DEFAULT, (Navigator.OnCompletedListener) null);
            }
        }
    }

    class c extends Authentication.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26628a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f26629b;

        c(String str, String str2) {
            this.f26628a = str;
            this.f26629b = str2;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String c() {
            return "Mf - onActionRequested -> IGNORED";
        }

        /* access modifiers changed from: private */
        public /* synthetic */ String d(long j10) {
            return "Mf - onRevalidationOptions: mismatch with requestId " + f0.this.f26615p + " v. " + j10;
        }

        public void onActionRequested(@NonNull ActionRequest actionRequest) {
            a3.f30956a.u(this, new g0());
        }

        public void onRevalidation(long j10) {
            MfRAMService.R1().T5(this.f26628a, this.f26629b);
        }

        public void onRevalidationError(@NonNull Error error) {
            String errStr = error.getErrStr();
            if (!p1.u(errStr)) {
                errStr = p1.C(Translation.translate("TXTCLI_Internal_Error_XN0_N1XX_Please_ELL", String.valueOf(-1), "REVALIDATION?"));
            }
            f0.N1(errStr, 1);
        }

        public void onRevalidationOptions(long j10, @NonNull RevalidationOptions revalidationOptions) {
            if (f0.this.f26615p == j10) {
                f0.this.L0(revalidationOptions);
            } else {
                a3.f30956a.Q(this, new h0(this, j10));
            }
        }
    }

    class d extends Authentication.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26631a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f26632b;

        d(String str, String str2) {
            this.f26631a = str;
            this.f26632b = str2;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String b() {
            return "Mf - onStrongAuthSecurityQuestionsError";
        }

        public void onStrongAuthSecurityQuestions(long j10, VectorString vectorString) {
            String str;
            if (j10 == f0.this.f26616q) {
                if (f0.this.f26613n != null) {
                    str = f0.this.f26613n.b();
                } else {
                    str = null;
                }
                jf.l.j0().a0(this.f26631a, this.f26632b, str, new ArrayList(vectorString));
            }
        }

        public void onStrongAuthSecurityQuestionsError(@NonNull Error error) {
            a3.f30956a.Q(this, new i0());
        }
    }

    static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f26634a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f26635b;

        /* JADX WARNING: Can't wrap try/catch for region: R(43:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|(2:37|38)|39|41|42|43|44|45|46|47|48|50) */
        /* JADX WARNING: Can't wrap try/catch for region: R(44:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|41|42|43|44|45|46|47|48|50) */
        /* JADX WARNING: Can't wrap try/catch for region: R(45:0|(2:1|2)|3|5|6|7|9|10|11|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|41|42|43|44|45|46|47|48|50) */
        /* JADX WARNING: Can't wrap try/catch for region: R(46:0|1|2|3|5|6|7|9|10|11|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|41|42|43|44|45|46|47|48|50) */
        /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0033 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00d1 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x00db */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x00e5 */
        static {
            /*
                com.pokerstars.mpsrv.PYRLoginAction[] r0 = com.pokerstars.mpsrv.PYRLoginAction.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f26635b = r0
                r1 = 1
                com.pokerstars.mpsrv.PYRLoginAction r2 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_RequestRevalidation     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f26635b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpsrv.PYRLoginAction r3 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_ForceCashout     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f26635b     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.pokerstars.mpsrv.PYRLoginAction r4 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_RequestPin     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f26635b     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.pokerstars.mpsrv.PYRLoginAction r5 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_RequestPinTemp     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r4 = f26635b     // Catch:{ NoSuchFieldError -> 0x003e }
                com.pokerstars.mpsrv.PYRLoginAction r5 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_RequestPinTempSMS     // Catch:{ NoSuchFieldError -> 0x003e }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r6 = 5
                r4[r5] = r6     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r4 = f26635b     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.pokerstars.mpsrv.PYRLoginAction r5 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_RequestDateOfBirth     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r6 = 6
                r4[r5] = r6     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r4 = f26635b     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.pokerstars.mpsrv.PYRLoginAction r5 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_RequestRSA     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r6 = 7
                r4[r5] = r6     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r4 = f26635b     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.pokerstars.mpsrv.PYRLoginAction r5 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_RequestExternalAuth     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r6 = 8
                r4[r5] = r6     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r4 = f26635b     // Catch:{ NoSuchFieldError -> 0x006c }
                com.pokerstars.mpsrv.PYRLoginAction r5 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_SessionTransferRequired     // Catch:{ NoSuchFieldError -> 0x006c }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r6 = 9
                r4[r5] = r6     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r4 = f26635b     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.pokerstars.mpsrv.PYRLoginAction r5 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_InvalidDateOfBirth     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r6 = 10
                r4[r5] = r6     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r4 = f26635b     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.pokerstars.mpsrv.PYRLoginAction r5 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_ShowAlertErrorMessage     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r6 = 11
                r4[r5] = r6     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r4 = f26635b     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.pokerstars.mpsrv.PYRLoginAction r5 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_RequestStrongAuth     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r6 = 12
                r4[r5] = r6     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r4 = f26635b     // Catch:{ NoSuchFieldError -> 0x009c }
                com.pokerstars.mpsrv.PYRLoginAction r5 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_LicenseMismatch     // Catch:{ NoSuchFieldError -> 0x009c }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r6 = 13
                r4[r5] = r6     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r4 = f26635b     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.pokerstars.mpsrv.PYRLoginAction r5 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_BlockSelfExclusion     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r6 = 14
                r4[r5] = r6     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r4 = f26635b     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.pokerstars.mpsrv.PYRLoginAction r5 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_MitId     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r6 = 15
                r4[r5] = r6     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r4 = f26635b     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.pokerstars.mpsrv.PYRLoginAction r5 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_None     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r6 = 16
                r4[r5] = r6     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                com.pokerstars.mppoker.PKRGameItemType[] r4 = com.pokerstars.mppoker.PKRGameItemType.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f26634a = r4
                com.pokerstars.mppoker.PKRGameItemType r5 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SitAndGo     // Catch:{ NoSuchFieldError -> 0x00d1 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d1 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x00d1 }
            L_0x00d1:
                int[] r1 = f26634a     // Catch:{ NoSuchFieldError -> 0x00db }
                com.pokerstars.mppoker.PKRGameItemType r4 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_RingGame     // Catch:{ NoSuchFieldError -> 0x00db }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x00db }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x00db }
            L_0x00db:
                int[] r0 = f26634a     // Catch:{ NoSuchFieldError -> 0x00e5 }
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_Table     // Catch:{ NoSuchFieldError -> 0x00e5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e5 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e5 }
            L_0x00e5:
                int[] r0 = f26634a     // Catch:{ NoSuchFieldError -> 0x00ef }
                com.pokerstars.mppoker.PKRGameItemType r1 = com.pokerstars.mppoker.PKRGameItemType.PKRIT_SpinAndGo     // Catch:{ NoSuchFieldError -> 0x00ef }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ef }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x00ef }
            L_0x00ef:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ld.f0.e.<clinit>():void");
        }
    }

    class f extends MfPreferencesDelegate {
        f() {
        }

        public void c(@NonNull String str) {
            if ("mfprefs_touchid_on".equals(str)) {
                if (!f4.l().i(str)) {
                    t.u().n();
                } else if (t.D(f0.y0())) {
                    if (t.B(f0.y0())) {
                        jf.l.j0().y();
                    } else {
                        hf.i.j().I(g3.m(), "sn.fingerprint.enrollment");
                    }
                }
            }
            if ("POKERSTARSCASINONGWHATSNEW".equals(str) && k1.WHATS_NEW.on() && !hf.i.j().O("sn.whatsnew")) {
                if (x0.a() >= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) {
                    long j10 = 4500;
                    if (f4.l().n("mfprefs_app_launch_counter") > 1) {
                        j10 = 2250;
                    }
                    f0.M.postDelayed(new d0("sn.whatsnew"), j10);
                    return;
                }
                hf.i.j().u("sn.whatsnew");
            }
        }
    }

    class g extends Navigator.TaskActivityRunnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f26637a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f26638b;

        g(String str, int i10) {
            this.f26637a = str;
            this.f26638b = i10;
        }

        public void run() {
            Toast.makeText(f0.y0(), p1.n(this.f26637a), this.f26638b).show();
        }
    }

    class h extends a.d {
        h() {
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String d(String str) {
            return str;
        }

        public void a(@Nullable Throwable th2) {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("EmojiCompat initialization failed: ");
            if (th2 == null || th2.getMessage() == null) {
                str = "";
            } else {
                str = th2.getMessage();
            }
            sb2.append(str);
            a3.f30956a.I(this, new j0(sb2.toString()));
        }
    }

    class i extends MessageBoxFragment.MessageBoxHtmlCompatCustomURLSpanFactory {

        class a extends MessageBoxFragment.BaseUrlSpan {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f26641a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(String str, Fragment fragment, String str2) {
                super(str, fragment);
                this.f26641a = str2;
            }

            /* access modifiers changed from: protected */
            public boolean performClick() {
                super.performClick();
                Uri safeParseUri = UrlUtils.safeParseUri("App.PerformClick()", this.f26641a);
                String scheme = safeParseUri.getScheme();
                if (scheme == null || !Configuration.isApplicationScheme(scheme.toLowerCase(Locale.ROOT))) {
                    return false;
                }
                f0.A0().F1(safeParseUri, this.parent.get());
                return true;
            }
        }

        i() {
        }

        public MessageBoxFragment.BaseUrlSpan createSpan(@Nullable Fragment fragment, String str) {
            return new a(str, fragment, str);
        }
    }

    class j extends t6 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f26643a = false;

        j() {
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String e0() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("APP - User logged in isNormalLoginMode: ");
            sb2.append(a3.p(Boolean.valueOf(MfRAMService.R1().W1() == PYRLimitedLoginMode.PYRLLM_Normal)));
            return sb2.toString();
        }

        public void H(@NonNull String str) {
            a3.f30956a.I(this, new k0());
            f0.this.f26613n = null;
            f0.this.H = true;
            this.f26643a = true;
        }

        public void J() {
            f0.this.H = false;
            r0.V();
            MfLobbyService.n1().t2(false);
            if (f0.this.E != null) {
                f0.this.E.a("");
            }
        }

        public void Z() {
            String str;
            String str2;
            if (this.f26643a) {
                MfLobbyService.n1().r3();
                this.f26643a = false;
            } else {
                MfLobbyService.n1().t2(false);
            }
            if (f0.this.H) {
                f0.this.H = false;
                w.c();
            }
            UserInfo F2 = MfRAMService.R1().F2();
            if (F2 != null) {
                str = F2.getWebId();
            } else {
                str = null;
            }
            if (f0.this.E != null) {
                str2 = f0.this.E.d();
            } else {
                str2 = "";
            }
            if (p1.u(str) && !str2.equalsIgnoreCase(str) && f0.this.E != null) {
                f0.this.E.a(str);
                le.p.h();
            }
        }

        public void b0(@NonNull Error error, @NonNull PYRLoginAction pYRLoginAction, @NonNull String str) {
            String str2;
            String str3;
            if (pYRLoginAction == PYRLoginAction.PYRLA_RequestDateOfBirth) {
                String str4 = null;
                if (f0.this.f26613n != null) {
                    str2 = f0.this.f26613n.c();
                } else {
                    str2 = null;
                }
                if (f0.this.f26613n != null) {
                    str3 = f0.this.f26613n.a();
                } else {
                    str3 = null;
                }
                if (f0.this.f26613n != null) {
                    str4 = f0.this.f26613n.b();
                }
                jf.l.j0().D(str2, str3, str4);
            }
        }

        public void p() {
            if (MfRAMService.R1().O4()) {
                t1.f31678a.j();
                h0.m();
            }
            if (MfRAMService.R1().e3()) {
                MfCasinoRacesProvider.X();
            }
            if (MfRAMService.R1().S6()) {
                a2.e();
            }
        }

        public void z() {
            MfRAMService.R1().Q0();
        }
    }

    class k extends MfStarsCRMModelDelegate {
        k() {
        }

        public void b(@NonNull String str) {
            if (MfRAMService.R1().O4()) {
                t1.f31678a.j();
            }
        }
    }

    class l extends MfConfigServiceDelegate {
        l() {
        }

        public void e() {
            f0.this.M0(2, (String) null);
            MfAppHealthClient.r(new m0());
        }

        public void f() {
            boolean unused = f0.this.N0();
            MfAppHealthClient.r(new n0());
        }

        public void g() {
            f0.this.O0();
            if (f0.this.C) {
                MfAppHealthClient.r(new l0());
            }
        }

        public void i(@NonNull Error error) {
            String errStr = error.getErrStr();
            f0.this.f26622w = errStr;
            f0.this.M0(3, errStr);
            MfRAMService.R1().m1(errStr);
            MfAppHealthClient.r(new o0());
        }
    }

    class m extends MfAuthorizationServiceDelegate {
        m() {
        }

        public void c() {
            f0.this.R0();
        }
    }

    class n extends MfPokerDelegate {

        /* renamed from: a  reason: collision with root package name */
        private String f26648a;

        class a extends d8 {

            /* renamed from: b  reason: collision with root package name */
            boolean f26650b = false;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f26651c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ long f26652d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(String str, String str2, long j10) {
                super(str);
                this.f26651c = str2;
                this.f26652d = j10;
            }

            private void r() {
                f0.M.post(new a1(this));
            }

            /* access modifiers changed from: private */
            public /* synthetic */ void s() {
                a();
            }

            /* access modifiers changed from: private */
            public static /* synthetic */ String t(long j10) {
                return "APP_PKR - onOpenTournament - Sit, requestId: " + j10;
            }

            /* access modifiers changed from: private */
            public static /* synthetic */ String u(long j10) {
                return "APP_PKR - onOpenTournament - Open Detail, requestId: " + j10;
            }

            public void d() {
                Fragment fragment;
                y6.b bVar;
                if (!this.f26650b) {
                    this.f26650b = true;
                    vf.r0 r0Var = vf.r0.f40477a;
                    if (r0Var.q2(this.f26651c)) {
                        r0Var.u3(this.f26651c);
                        a3.f30956a.H(this, com.pokerstars.mf.f.POKER, new y0(this.f26652d));
                        return;
                    }
                    Fragment r10 = g3.r();
                    boolean W = g3.W("GamesControlCenter");
                    if (!(r10 instanceof x) && !W) {
                        if (r10 instanceof com.pokerstars.casinog.fragments.e) {
                            fragment = r10;
                        } else {
                            fragment = null;
                        }
                        if (!g0.D()) {
                            bVar = y6.b.DIALOG;
                        } else if ((r10 instanceof x7) || (r10 instanceof ie.e)) {
                            bVar = y6.b.MODAL;
                        } else {
                            bVar = y6.b.PUSHED;
                        }
                        JsonObject J = u0.J("sn.tournament.detail", bVar);
                        a3.f30956a.H(this, com.pokerstars.mf.f.POKER, new z0(this.f26652d));
                        if (fragment == null) {
                            hf.i.j().g(r10, J);
                        } else {
                            hf.i.j().g(fragment, J);
                        }
                    }
                    r();
                }
            }

            public void i(long j10) {
                r();
            }

            public void j(@NonNull com.pokerstars.mppoker.Error error) {
                r();
            }
        }

        n() {
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String d0(long j10, String str, boolean z10) {
            return "APP_PKR - onGameTableBuyIn() gameId: " + j10 + " tableBuyInDesc: " + str + " show: " + a3.p(Boolean.valueOf(z10));
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String e0(String str) {
            return "APP_PKR - onInfoUpdated() gameId: " + str;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String f0(long j10, Lobby.BrandedLobbyData brandedLobbyData) {
            return "APP_PKR - onGameTableBuyIn() requestId: " + j10 + " brandedLobbyData: " + brandedLobbyData;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String g0(long j10, String str) {
            return "APP_PKR - onOpenTable() requestId: " + j10 + " tableDesc: " + str;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String i0(long j10, String str) {
            return "APP_PKR - onOpenTableBuyIn() requestId: " + j10 + " tableBuyInDesc: " + str;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String j0(long j10, String str) {
            return "APP_PKR - onOpenTournament() requestId: " + j10 + " tournamentDesc: " + str;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String k0(com.pokerstars.mppoker.Error error) {
            return "APP_PKR - onOpenTournamentError() error: " + error.getErrStr();
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String l0(com.pokerstars.mppoker.Error error) {
            return "APP_PKR - onWizardError() errorMessage: " + error.getErrStr();
        }

        public void C(long j10, @NonNull Lobby.BrandedLobbyData brandedLobbyData) {
            a3.f30956a.H(this, com.pokerstars.mf.f.POKER, new v0(j10, brandedLobbyData));
            d1.f(new Throwable("onOpenBrandedLobby - " + brandedLobbyData.getTitle()));
        }

        public void D(long j10, @NonNull String str) {
            boolean z10;
            a3 a3Var = a3.f30956a;
            com.pokerstars.mf.f fVar = com.pokerstars.mf.f.POKER;
            a3Var.H(this, fVar, new w0(j10, str));
            if (Authentication.getLimitedLoginMode() == PYRLimitedLoginMode.PYRLLM_Normal || MfLobbyService.n1().U2()) {
                boolean z11 = true;
                if (androidx.core.content.a.checkSelfPermission(f0.y0(), "android.permission.RECORD_AUDIO") == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                Settings.setMicrophonePermission(z10);
                if (androidx.core.content.a.checkSelfPermission(f0.y0(), "android.permission.CAMERA") != 0) {
                    z11 = false;
                }
                Settings.setCameraPermission(z11);
                if (k0.v(str) && !com.pokerstars.casinog.fragments.c7.J1()) {
                    g3.E(com.pokerstars.casinog.fragments.c7.M1(), GameRootActivity.class, Navigator.AnimationType.DEFAULT, (Navigator.OnCompletedListener) null);
                    return;
                }
                return;
            }
            String str2 = "APP_PKR - LM onOpenTable() skipped: " + str;
            a3Var.H(this, fVar, new x0(str2));
            d1.f(new Throwable(str2));
        }

        public void E(long j10, @NonNull String str) {
            String str2;
            boolean z10;
            this.f26648a = str;
            a3.f30956a.H(this, com.pokerstars.mf.f.POKER, new u0(j10, str));
            boolean W = g3.W("GamesControlCenter");
            boolean J1 = com.pokerstars.casinog.fragments.c7.J1();
            if (!J1) {
                vf.f D = q.D(j10);
                if (D != null) {
                    PKRGameItemType m10 = D.m();
                    String o10 = D.o();
                    if (o10 != null) {
                        sd.c cVar = sd.c.f28159a;
                        cVar.s(vf.e0.j(D.n()), cVar.e(D.G().intValue()));
                    }
                    if (m10 == null || !p1.u(m10.name()) || m10 == PKRGameItemType.PKRIT_SitAndGo) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    String str3 = o10;
                    J1 = z10;
                    str2 = str3;
                } else {
                    str2 = null;
                    J1 = true;
                }
            } else {
                str2 = null;
            }
            if (J1 && !W) {
                JsonObject J = u0.J("sn.buyin", y6.b.DIALOG);
                J.addProperty("game_type_name", str2);
                hf.i.j().g((Fragment) null, J);
            }
        }

        public void F(long j10, @NonNull String str) {
            a3.f30956a.H(this, com.pokerstars.mf.f.POKER, new t0(j10, str));
            new a(str, str, j10);
        }

        public void G(@NonNull com.pokerstars.mppoker.Error error) {
            a3.f30956a.H(this, com.pokerstars.mf.f.POKER, new p0(error));
            d1.f(new Throwable("onOpenTournamentError - " + error.getRequestId() + ": " + error.getErrStr()));
            z0.d(error.getErrStr());
        }

        public void T(@NonNull com.pokerstars.mppoker.Error error) {
            a3.f30956a.H(this, com.pokerstars.mf.f.POKER, new r0(error));
            d1.f(new Throwable("onWizardError - " + error.getRequestId() + ": " + error.getErrStr()));
            z0.d(error.getErrStr());
        }

        public void h(@NonNull IError iError) {
            z0.d(iError.getErrStr());
        }

        public void v(long j10, @Nullable String str, boolean z10) {
            a3.f30956a.H(this, com.pokerstars.mf.f.POKER, new s0(j10, str, z10));
            if (z10) {
                hf.i.j().g((Fragment) null, u0.K("sn.buyin", "ingame", y6.b.DIALOG));
            }
        }

        public void x(com.pokerstars.mppoker.Error error) {
            PKRGameItemType pKRGameItemType;
            String str;
            y6.b bVar;
            vf.f B = q.B();
            if (B != null) {
                pKRGameItemType = B.m();
            } else {
                pKRGameItemType = null;
            }
            if (B == null) {
                str = "null";
            } else {
                str = String.valueOf(B.r());
            }
            a3.f30956a.H(this, com.pokerstars.mf.f.POKER, new q0(str));
            if (pKRGameItemType != null) {
                int i10 = e.f26634a[pKRGameItemType.ordinal()];
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3 || i10 == 4) {
                        long currentTimeMillis = System.currentTimeMillis();
                        if (f0.this.D > 1000 + currentTimeMillis) {
                            JsonObject J = u0.J("sn.buyin", y6.b.DIALOG);
                            if (B != null) {
                                J.addProperty("game_type_name", B.o());
                            }
                            hf.i.j().g((Fragment) null, J);
                            this.f26648a = null;
                            f0.this.D = currentTimeMillis;
                        }
                    }
                } else if (com.pokerstars.casinog.fragments.c7.J1()) {
                } else {
                    if (error != null) {
                        z0.j(error);
                    } else if (this.f26648a != null) {
                        if (g0.D()) {
                            bVar = y6.b.PUSHED;
                        } else {
                            bVar = y6.b.DIALOG;
                        }
                        hf.i.j().g((Fragment) null, u0.J("sn.tournament.detail", bVar));
                    }
                }
            }
        }
    }

    private static class o implements X509TrustManager {
        private o() {
        }

        @SuppressLint({"TrustAllX509TrustManager"})
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @SuppressLint({"TrustAllX509TrustManager"})
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        public X509Certificate[] getAcceptedIssuers() {
            return null;
        }
    }

    private static class p extends SrvAppDelegateImpl {
        public p(@NonNull SrvApplicationImpl srvApplicationImpl) {
            super(srvApplicationImpl);
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String b(String str, String str2) {
            return str + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str2;
        }

        public void logEvent(@NonNull String str, @NonNull String str2) {
            super.logEvent(str, str2);
            a3.f30956a.I(this, new c1(str, str2));
        }
    }

    static {
        try {
            System.loadLibrary("agora-core");
            System.loadLibrary("agora-rtc-sdk");
            System.loadLibrary("platform");
        } catch (UnsatisfiedLinkError unused) {
            a3.f30956a.u(f0.class, new w());
        }
    }

    public f0() {
        N = this;
    }

    @NonNull
    public static f0 A0() {
        if (N == null) {
            N = new f0();
        }
        return N;
    }

    @NonNull
    public static String D0() {
        String str;
        if (PlatformApplication.getInstance().isStarted()) {
            return Configuration.getLocaleCode();
        }
        if (y0().getResources().getBoolean(i1.useEs419)) {
            str = "es-419";
        } else {
            str = A0().appDelegate.getSystemLocale();
        }
        return Configuration.getLocaleCode(Configuration.getLocaleFromSystemLocale(str));
    }

    @NonNull
    public static String E0() {
        return D0().split("-")[0];
    }

    private void E1(int i10) {
        if (this.f26621v != i10) {
            a3.f30956a.u(this, new t(i10));
            this.f26621v = i10;
            Notifications.notify(Notifications.NotificationType.CONNECTION_STATE_CHANGE, (Bundle) null);
        }
    }

    public static void G1(@NonNull f0 f0Var) {
        N = f0Var;
    }

    private void I1() {
        int i10 = this.f26621v;
        if (i10 == 1 || i10 == 2) {
            M1();
        }
    }

    /* access modifiers changed from: private */
    public void L0(@NonNull RevalidationOptions revalidationOptions) {
        Navigator.PresentationRequest presentationRequest = new Navigator.PresentationRequest(ScreenType.DIALOG, j8.G0(z2.n("TXTCLI_Additional_Authentication_Need_ELL"), z2.n("TXTCLI_As_we_have_detected_some_unusu_ELL"), revalidationOptions), Navigator.AnimationType.DEFAULT, (Navigator.OnCompletedListener) null, (Class<? extends BaseActivityImpl>) null, (Object) null);
        presentationRequest.setPriority(Navigator.DialogPriority.ELEVATED);
        g3.w(presentationRequest);
    }

    private void L1(String str) {
        if (a3.f30957b && !this.f26604e.contains(str)) {
            this.f26604e.add(str);
            M.postDelayed(new k(this, str), 60000);
            we.h.w("Missing Mf Mapping for PYR screen! Please, add it  in `MfPyrScreenNames.kt`", "App.onFocusChanged()", str);
        }
    }

    /* access modifiers changed from: private */
    public void M0(int i10, @Nullable String str) {
        if (this.J == null && !g3.f31177a.t()) {
            je.b s10 = s();
            if (s10 != null) {
                s10.n();
            }
            s sVar = new s(y0());
            this.J = sVar;
            sVar.observeForever(this.K);
        }
        E1(i10);
        a3.f30956a.I(this, new q(i10));
        if (str == null || !p1.u(str)) {
            str = z2.n("TXTMOB_Network_is_no_longer_available_ELL");
        }
        if (!this.f26608i) {
            we.h.k(str, false, new r(this));
        }
    }

    /* access modifiers changed from: private */
    public boolean N0() {
        boolean z10;
        if (1 != this.f26621v) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            E1(1);
            a3.f30956a.u(this, new p());
            MfStarsCRM.o().A();
            M1();
        }
        return z10;
    }

    public static void N1(String str, int i10) {
        if (PlatformApplication.getInstance().isStarted() && g3.f31177a.t()) {
            g3.O(new g(str, i10));
        }
    }

    /* access modifiers changed from: private */
    public void O0() {
        if (this.f26621v != 0) {
            E1(0);
            this.C = true;
            s sVar = this.J;
            if (sVar != null) {
                sVar.removeObserver(this.K);
                this.J = null;
            }
        }
    }

    private boolean P0() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = this.f26620u;
        if (we.j.e(connectivityManager) && this.f26621v < 1 && ((activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected())) {
            N0();
        }
        return false;
    }

    /* access modifiers changed from: private */
    public void R0() {
        LinkedList linkedList = new LinkedList();
        MfRAMService R1 = MfRAMService.R1();
        if (R1.g3()) {
            linkedList.add(new vd.a());
        }
        if (R1.x4()) {
            linkedList.add(new yd.a());
        }
        if (R1.P4()) {
            linkedList.add(new wd.a());
        }
        if (R1.q4()) {
            linkedList.add(new xd.a());
        }
        this.G = linkedList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String V0(String str) {
        return "Mf - App: onAppOpenAttributionImpl: DeepLink - " + str + " old Deep Link: " + this.B;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:1:0x0007 A[LOOP:0: B:1:0x0007->B:4:0x0017, LOOP_START, PHI: r1 
      PHI: (r1v1 hf.b) = (r1v0 hf.b), (r1v5 hf.b) binds: [B:0:0x0000, B:4:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ hf.b X0(com.google.gson.JsonObject r4) {
        /*
            r3 = this;
            java.util.List<ud.a> r0 = r3.G
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L_0x0007:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0019
            java.lang.Object r1 = r0.next()
            ud.a r1 = (ud.a) r1
            hf.b r1 = r1.a(r4)
            if (r1 == 0) goto L_0x0007
        L_0x0019:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ld.f0.X0(com.google.gson.JsonObject):hf.b");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ c.a Y0(Context context) {
        return new c.a(context, s1.AccentedAlertTheme);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String a1(PYRLoginAction pYRLoginAction) {
        return "Mf - loginAction: " + pYRLoginAction;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String c1(PYRLoginAction pYRLoginAction) {
        return "Mf - Unsupported LoginAction " + pYRLoginAction;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String d1(int i10) {
        return "Mf - handle_onEventConnectionLost:2/MaintenanceMode:3 - " + i10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String e1() {
        return "Mf - re-starting up sequence: will trigger SLI connection, started: " + isStarted();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f1() {
        a3.f30956a.I(this, new u(this));
        z1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g1() {
        if (!P0()) {
            I1();
        }
        M.postDelayed(new s(this), 125);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String h1() {
        return "Mf - RECONNECT - inital handle_onEventConnectionPause...";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i1(Boolean bool) {
        if (bool.booleanValue() && !g3.f31177a.t()) {
            z1();
            MfRAMService.R1().f6();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String j1() {
        return "Mf - onApplicationRestart invoked...";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String k1() {
        return "Mf - onNavigatorRestart invoked...";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String l1(String str) {
        return str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String m1() {
        return "Mf - App: Process Deep Link " + this.f26623x;
    }

    private void n0(u.b bVar) {
        if (com.pokerstars.mf.g.f31173q != PYREnvironment.PYRE_PR) {
            try {
                o oVar = new o();
                SSLContext instance = SSLContext.getInstance("TLS");
                instance.init((KeyManager[]) null, new TrustManager[]{oVar}, new SecureRandom());
                bVar.b(new com.squareup.picasso.t(new OkHttpClient.Builder().sslSocketFactory(instance.getSocketFactory(), oVar).build()));
            } catch (Throwable unused) {
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String n1(Uri uri) {
        return "Mf - DeepLink processing, url: " + uri;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String o1(String str) {
        return "reportRamWebViewContainerCreated(): " + str;
    }

    public static boolean p0() {
        if ((!g3.f31177a.t() || !l1.i() || !g3.W("MfLobbyMainFragment")) && (l1.i() || !t1.n())) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String q1(int i10) {
        return "Mf - setConnectionState " + i10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r1(String str) {
        this.f26604e.remove(str);
    }

    private void s0() {
        hf.i.j().s(new l(this));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String s1() {
        return "Mf - showReconnectingScreen()";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String t1() {
        return "You are probably running Unit-Tests, if not - TAKE CARE ABOUT THE ERROR!!!";
    }

    private void v1(String str, String str2, PYRLoginAction pYRLoginAction) {
        if (str != null && str2 != null) {
            jf.l.j0().N(str, str2, pYRLoginAction);
        }
    }

    public static Context y0() {
        if (N == null) {
            N = new f0();
        }
        return N.getApplicationContext();
    }

    private void z1() {
        MfRAMService.R1().a6();
        Configuration.reconnect();
    }

    @NonNull
    public String A1() {
        return "";
    }

    @NonNull
    public String B0() {
        return "android.resource://" + com.pokerstars.mf.w.l() + "/" + q1.interstitial_animation;
    }

    public void B1(@NonNull String str, @NonNull String str2) {
        if (this.f26610k == null) {
            K1(new c0(str, str2));
            this.f26610k = new c(str, str2);
        }
        this.f26615p = Authentication.getRevalidationOptions();
    }

    @NonNull
    public String C0() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("android.resource://");
        sb2.append(com.pokerstars.mf.w.l());
        sb2.append("/");
        if (g0.D() || g0.z()) {
            str = "&intro_animation_portrait";
        } else {
            str = "&intro_animation_landscape";
        }
        sb2.append(o0.p(str));
        return sb2.toString();
    }

    public void C1(boolean z10) {
        this.F = z10;
    }

    public void D1(boolean z10) {
        this.f26608i = z10;
    }

    public SrvAppDelegate F0() {
        return this.appDelegate;
    }

    public void F1(Uri uri, Fragment fragment) {
        if (p0()) {
            handleApplicationURL(uri, fragment);
            return;
        }
        this.f26623x = uri;
        this.f26624y = new WeakReference<>(fragment);
    }

    @Nullable
    public sd.e G0() {
        if (this.E == null) {
            J1(ff.a.c().c());
        }
        return this.E;
    }

    @Nullable
    public c0 H0() {
        return this.f26613n;
    }

    public void H1(String str) {
        if (p1.u(str) && str != null && !str.equalsIgnoreCase(this.B)) {
            this.B = str;
            F1(UrlUtils.safeParseUri("setOneLinkUrl()", str), (Fragment) null);
        }
    }

    public String I0() {
        String str;
        z zVar = z.f31853c;
        if (!MfRAMService.R1().B3() || !zVar.A()) {
            str = null;
        } else {
            str = zVar.q().getCode();
        }
        f4 l10 = f4.l();
        if (!p1.u(str)) {
            str = l10.r("mfprefs_user_currency");
            if (!p1.u(str)) {
                str = tf.q.l().p().toString();
            }
        }
        l10.C("mfprefs_user_currency", str);
        return str;
    }

    @NonNull
    public UUID J0() {
        if (O == null) {
            O = UUID.randomUUID();
        }
        return O;
    }

    public void J1(@Nullable sd.e eVar) {
        this.E = eVar;
        if (eVar != null) {
            sd.c.f28159a.n(eVar);
        }
    }

    /* JADX WARNING: type inference failed for: r8v1, types: [com.pokerstars.mpbba.api.Navigator$OnCompletedListener] */
    /* JADX WARNING: type inference failed for: r2v4, types: [ld.i] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void K0(@androidx.annotation.NonNull com.pokerstars.mpsrv.Error r10, @androidx.annotation.NonNull com.pokerstars.mpsrv.PYRLoginAction r11, @androidx.annotation.NonNull java.lang.String r12) {
        /*
            r9 = this;
            java.lang.Class<jf.g> r0 = jf.g.class
            le.c0 r1 = r9.f26613n
            r2 = 0
            if (r1 == 0) goto L_0x000c
            java.lang.String r1 = r1.c()
            goto L_0x000d
        L_0x000c:
            r1 = r2
        L_0x000d:
            le.c0 r3 = r9.f26613n
            if (r3 == 0) goto L_0x0016
            java.lang.String r3 = r3.a()
            goto L_0x0017
        L_0x0016:
            r3 = r2
        L_0x0017:
            com.pokerstars.mf.a3 r4 = com.pokerstars.mf.a3.f30956a
            ld.f r5 = new ld.f
            r5.<init>(r11)
            r4.u(r9, r5)
            int[] r5 = ld.f0.e.f26635b
            int r6 = r11.ordinal()
            r5 = r5[r6]
            r6 = 0
            switch(r5) {
                case 1: goto L_0x019e;
                case 2: goto L_0x01a1;
                case 3: goto L_0x0198;
                case 4: goto L_0x0192;
                case 5: goto L_0x018c;
                case 6: goto L_0x017c;
                case 7: goto L_0x0174;
                case 8: goto L_0x016c;
                case 9: goto L_0x0117;
                case 10: goto L_0x00ca;
                case 11: goto L_0x00ca;
                case 12: goto L_0x00b7;
                case 13: goto L_0x01a1;
                case 14: goto L_0x009e;
                case 15: goto L_0x0099;
                case 16: goto L_0x004b;
                default: goto L_0x002d;
            }
        L_0x002d:
            ld.j r10 = new ld.j
            r10.<init>(r11)
            r4.Q(r9, r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r12 = "Unsupported PYRLoginAction: "
            r10.append(r12)
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            we.j.g(r6, r10)
            goto L_0x01a1
        L_0x004b:
            jf.l r11 = jf.l.j0()
            jf.a r11 = r11.i0()
            if (r11 == 0) goto L_0x01a1
            java.lang.Class r11 = r11.getClass()
            boolean r11 = r11.equals(r0)
            if (r11 == 0) goto L_0x01a1
            short r11 = r10.getErrCode()
            r12 = 3901(0xf3d, float:5.466E-42)
            r1 = 1
            if (r11 != r12) goto L_0x006a
            r11 = 1
            goto L_0x006b
        L_0x006a:
            r11 = 0
        L_0x006b:
            java.lang.String r10 = r10.getErrStr()
            if (r11 != 0) goto L_0x007a
            com.pokerstars.mf.f4 r12 = com.pokerstars.mf.f4.l()
            java.lang.String r2 = "mfprefs_touchid_on"
            r12.z(r2, r6)
        L_0x007a:
            jf.l r12 = jf.l.j0()
            r12.g0(r0)
            jf.l r12 = jf.l.j0()
            r12.I()
            boolean r12 = we.p1.u(r10)
            if (r12 == 0) goto L_0x01a1
            if (r11 == 0) goto L_0x01a1
            androidx.fragment.app.Fragment r11 = com.pokerstars.mf.g3.r()
            we.h.g(r10, r11, r1)
            goto L_0x01a1
        L_0x0099:
            ee.b.R0()
            goto L_0x01a1
        L_0x009e:
            com.pokerstars.mpsrv.MapStringString r10 = r10.getInfo()
            com.google.gson.JsonElement r10 = com.pokerstars.mf.w1.T(r10)
            com.pokerstars.mf.y6$b r11 = com.pokerstars.mf.y6.b.OVERLAY
            java.lang.String r12 = "sn.block-self-exclusion-login"
            com.google.gson.JsonObject r10 = hf.u0.L(r12, r10, r11)
            jf.l r11 = jf.l.j0()
            r11.U(r10)
            goto L_0x01a1
        L_0x00b7:
            com.pokerstars.mpsrv.Authentication$Listener r10 = r9.f26611l
            if (r10 != 0) goto L_0x00c2
            ld.f0$d r10 = new ld.f0$d
            r10.<init>(r1, r3)
            r9.f26611l = r10
        L_0x00c2:
            long r10 = com.pokerstars.mpsrv.Authentication.getStrongAuthSecurityQuestions()
            r9.f26616q = r10
            goto L_0x01a1
        L_0x00ca:
            java.lang.String r11 = r10.getErrTitle()
            boolean r12 = android.text.TextUtils.isEmpty(r11)
            if (r12 == 0) goto L_0x00d8
            java.lang.String r11 = r9.getAppName()
        L_0x00d8:
            r4 = r11
            jf.l r11 = jf.l.j0()
            jf.a r11 = r11.i0()
            short r12 = r10.getCode()
            r1 = 3905(0xf41, float:5.472E-42)
            if (r12 != r1) goto L_0x0109
            if (r11 == 0) goto L_0x0109
            java.lang.Class r11 = r11.getClass()
            boolean r11 = r11.equals(r0)
            if (r11 == 0) goto L_0x0109
            jf.l r11 = jf.l.j0()
            r11.g0(r0)
            androidx.fragment.app.Fragment r11 = com.pokerstars.mf.g3.r()
            boolean r12 = r11 instanceof ee.b
            if (r12 == 0) goto L_0x0109
            ld.i r2 = new ld.i
            r2.<init>(r11)
        L_0x0109:
            r8 = r2
            java.lang.String r3 = r10.getErrStr()
            r5 = 0
            r7 = 0
            java.lang.String r6 = "sn.error-message"
            we.z0.g(r3, r4, r5, r6, r7, r8)
            goto L_0x01a1
        L_0x0117:
            tf.q r10 = tf.q.l()
            java.lang.String r11 = r10.c0()
            java.lang.String r4 = com.pokerstars.mf.z2.n(r11)
            java.lang.String r10 = r10.b0()
            java.lang.String r5 = com.pokerstars.mf.z2.n(r10)
            java.lang.String r10 = "TXTCLI_DonXt_transfer"
            java.lang.String r10 = com.pokerstars.mf.z2.n(r10)
            java.lang.String r11 = "TXTCLI_Transfer"
            java.lang.String r11 = com.pokerstars.mf.z2.n(r11)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            com.pokerstars.mpbba.api.components.MessageBoxFragment$AlertScreenButton r12 = new com.pokerstars.mpbba.api.components.MessageBoxFragment$AlertScreenButton
            ld.g r0 = new ld.g
            r0.<init>()
            java.lang.String r1 = "transfer"
            r12.<init>(r11, r1, r0)
            r7.add(r12)
            com.pokerstars.mpbba.api.components.MessageBoxFragment$AlertScreenButton r11 = new com.pokerstars.mpbba.api.components.MessageBoxFragment$AlertScreenButton
            ld.h r12 = new ld.h
            r12.<init>()
            java.lang.String r0 = "dontTransfer"
            r11.<init>(r10, r0, r12)
            r7.add(r11)
            com.pokerstars.casinog.fragments.b8 r3 = new com.pokerstars.casinog.fragments.b8
            r3.<init>()
            r6 = 0
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            com.pokerstars.casinog.fragments.b8 r10 = r3.G0(r4, r5, r6, r7, r8)
            com.pokerstars.mpbba.api.Navigator$AnimationType r11 = com.pokerstars.mpbba.api.Navigator.AnimationType.FADE_IN_OUT
            com.pokerstars.mf.g3.K(r10, r2, r11, r2)
            goto L_0x01a1
        L_0x016c:
            jf.l r10 = jf.l.j0()
            r10.L(r12)
            goto L_0x01a1
        L_0x0174:
            jf.l r10 = jf.l.j0()
            r10.W(r1, r3)
            goto L_0x01a1
        L_0x017c:
            le.c0 r10 = r9.f26613n
            if (r10 == 0) goto L_0x0184
            java.lang.String r2 = r10.b()
        L_0x0184:
            jf.l r10 = jf.l.j0()
            r10.D(r1, r3, r2)
            goto L_0x01a1
        L_0x018c:
            com.pokerstars.mpsrv.PYRLoginAction r10 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_RequestPinTempSMS
            r9.v1(r1, r3, r10)
            goto L_0x01a1
        L_0x0192:
            com.pokerstars.mpsrv.PYRLoginAction r10 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_RequestPinTemp
            r9.v1(r1, r3, r10)
            goto L_0x01a1
        L_0x0198:
            com.pokerstars.mpsrv.PYRLoginAction r10 = com.pokerstars.mpsrv.PYRLoginAction.PYRLA_RequestPin
            r9.v1(r1, r3, r10)
            goto L_0x01a1
        L_0x019e:
            r9.B1(r1, r3)
        L_0x01a1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ld.f0.K0(com.pokerstars.mpsrv.Error, com.pokerstars.mpsrv.PYRLoginAction, java.lang.String):void");
    }

    public void K1(@NonNull c0 c0Var) {
        this.f26613n = c0Var;
    }

    public void M1() {
        a3.f30956a.u(this, new v());
        int i10 = this.f26621v;
        if ((i10 != 1 && i10 != 2) || !MainActivityBase.W()) {
            return;
        }
        if (w()) {
            x(ActivityExternalHolder.d.RECONNECTING);
        } else {
            kb.J0();
        }
    }

    public void O1() {
        MfRAMService.R1();
        if (we.j.f(isStarted())) {
            u1();
        }
        TelephonyManager telephonyManager = (TelephonyManager) y0().getSystemService("phone");
        if (telephonyManager != null) {
            String str = telephonyManager.getNetworkOperator() + " - " + telephonyManager.getNetworkOperatorName();
            if (p1.u(str)) {
                d1.e("networkOperator", str);
            }
        }
        MessageBoxFragment.setDefaultMessageBoxSpanFactory(new i());
        if (this.f26614o == null) {
            this.f26614o = new j();
            this.f26625z = new k();
            this.f26617r = new l();
            this.f26618s = new m();
            if (MfRAMService.R1().P4()) {
                q.n0(tf.q.l());
                this.f26619t = new n();
                this.f26609j = new a();
            }
            this.I = new b();
        }
        R0();
        s0();
    }

    public boolean P1() {
        return false;
    }

    public boolean Q0() {
        if (androidx.core.content.a.checkSelfPermission(y0(), "android.permission.RECORD_AUDIO") == 0 && androidx.core.content.a.checkSelfPermission(y0(), "android.permission.CAMERA") == 0) {
            return true;
        }
        return false;
    }

    public boolean Q1() {
        return false;
    }

    public boolean S0() {
        return this.F && SystemClock.elapsedRealtime() < this.f26602c + 90000;
    }

    public boolean T0() {
        return false;
    }

    public boolean U0() {
        return this.C;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public SrvAppDelegate createAppDelegate() {
        return new p(this);
    }

    @NonNull
    public CashierServiceAdapter createCashierServiceAdapter(@NonNull BalanceModule.CashierServiceObservableForMf cashierServiceObservableForMf) {
        return new b0(cashierServiceObservableForMf);
    }

    @NonNull
    public String getAppName() {
        String str;
        StringBuilder sb2 = new StringBuilder(y0().getString(r1.f26682a));
        if (l1.g("casino")) {
            if (MfRAMService.R1().a7()) {
                str = "Vegas";
            } else {
                str = l1.a();
            }
        } else if (l1.g("sports")) {
            str = l1.a();
        } else {
            str = null;
        }
        if (str != null) {
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            sb2.append(str);
        }
        return sb2.toString();
    }

    @Nullable
    public SrvDelegate getSrvDelegate() {
        return this.L;
    }

    @NonNull
    public String getStyleSuffix(@NonNull Context context) {
        if (k1.RESPONSIVE_TABLET_ORIENTATION.on()) {
            return context.getResources().getString(r1.orientation_style_suffix);
        }
        return super.getStyleSuffix(context);
    }

    public void o0(@NonNull Map<String, String> map) {
        String str = map.get("link");
        if (p1.u(str)) {
            String queryParameter = UrlUtils.safeParseUri("App.block_onAppOpenAttribution - 1", str).getQueryParameter("af_dp");
            a3.f30956a.t(this, com.pokerstars.mf.f.DEEP_LINKS, new e(this, queryParameter));
            H1(queryParameter);
        }
    }

    public void onApplicationRestart() {
        Class<MainActivity> cls = MainActivity.class;
        a3.f30956a.Q(this, new d());
        if (Build.VERSION.SDK_INT == 29) {
            y0().startActivity(new Intent(y0(), cls).addFlags(268435456));
        } else {
            y0().startActivity(new Intent(y0(), cls).addFlags(268468224));
        }
    }

    public void onCreate() {
        N = this;
        super.onCreate();
        this.f26620u = (ConnectivityManager) y0().getSystemService("connectivity");
        gf.f g10 = ff.a.c().g();
        if (sd.a.f28145b && g10 != null) {
            g10.a(20);
        }
        u.b bVar = new u.b(y0());
        n0(bVar);
        u.s(bVar.a());
        b7.c();
        f4 l10 = f4.l();
        l10.z("mfprefs_app_started_processed", false);
        l10.B("mfprefs_app_launch_counter", l10.n("mfprefs_app_launch_counter") + 1);
        g2.a.f(new g2.e(y0(), new androidx.core.provider.e(y0().getString(r1.emoji_font_provider_authority), y0().getString(r1.emoji_font_provider_package), y0().getString(r1.emoji_font_provider_query), h1.f26662a)).b(true).a(new h()));
        J1(ff.a.c().c());
    }

    public void onFocusChanged(@NonNull Fragment fragment, boolean z10) {
        if (z10 && (fragment instanceof FragmentDelegate)) {
            String screenName = ((FragmentDelegate) fragment).getScreenName();
            if (p1.u(screenName)) {
                String a10 = ag.s.a(screenName);
                if (a10.startsWith("PYR")) {
                    L1(a10);
                }
                sd.a.h(a10);
                sd.c.f28159a.D(a10, (Pair<String, ? extends Object>) null);
            }
        }
        k0.K(fragment, z10);
    }

    public void onLogCustomKey(@NonNull String str, @NonNull String str2) {
        super.onLogCustomKey(str, str2);
        d1.e(str, str2);
    }

    public void onNavigatorRestart() {
        a3.f30956a.Q(this, new c0());
        y0().startActivity(new Intent(y0(), MainActivity.class).addFlags(268468224));
    }

    public void onReportError(@NonNull String str, @Nullable Throwable th2) {
        super.onReportError(str, th2);
        a3.f30956a.I(this, new b0(str));
        if (th2 != null) {
            d1.f(th2);
        }
    }

    public void onWebViewCreated(@NonNull WebView webView) {
        super.onWebViewCreated(webView);
        if (!this.f26605f) {
            this.f26605f = true;
            d1.e("userAgent", webView.getSettings().getUserAgentString());
        }
    }

    public boolean openExternalUrl(@Nullable Uri uri, boolean z10) {
        if (uri != null && k1.ADD_OOAC_QUERY_PARAM.on()) {
            uri = k2.a(uri);
        }
        return super.openExternalUrl(uri, z10);
    }

    public void q0() {
        boolean b10 = c2.b();
        if (com.pokerstars.mf.w.u() && b10) {
            sd.a.e("PYR_179327_app_update", "required_app_update_completed", Configuration.getCurrentNetworkConnectionType());
        }
        if (b10) {
            MfAppHealthClient.r(new o());
        }
    }

    public void r0() {
        Fragment r10 = g3.r();
        if (r10 != null) {
            g3.b(r10, (Navigator.OnCompletedListener) null);
        }
    }

    public void reportRamWebViewContainerCreated(@NonNull String str) {
        String a10 = ag.s.a(str);
        HashSet<String> hashSet = Q;
        if (!hashSet.contains(a10)) {
            a3.f30956a.Q(f0.class, new z(a10));
            hashSet.add(a10);
            MfAppHealthClient.r(new a0(a10));
        }
    }

    public void showDeveloperWarning(@NonNull String str, @Nullable String str2, @Nullable String str3) {
        we.h.w(str, str2, str3);
    }

    public void stopPlatform() {
        zd.l.f29153a.c();
        super.stopPlatform();
    }

    public void t0() {
        if (k1.KEEP_COOKIES.off() && !P) {
            CookieManager.getInstance().removeAllCookies((ValueCallback) null);
            P = true;
        }
        g3.R(new m());
        g3.V(new n());
        if (b2.i("with-disable-pause-navigator-on-lock-screen", false)) {
            g3.c();
        }
        k1.EXTERNAL_ACTIVITY_HANDLING.on();
    }

    @NonNull
    public List<Integer> u0() {
        LinkedList linkedList = new LinkedList();
        for (ud.a b10 : this.G) {
            linkedList.addAll(b10.b());
        }
        return linkedList;
    }

    public void u1() {
        o1.f28755a.c();
        this.L.b(ff.a.c().f());
    }

    @NonNull
    public List<Integer> v0() {
        LinkedList linkedList = new LinkedList();
        for (ud.a c10 : this.G) {
            linkedList.addAll(c10.c());
        }
        return linkedList;
    }

    public int w0() {
        return this.f26621v;
    }

    public void w1(@Nullable String str) {
        Uri safeParseUri = UrlUtils.safeParseUri("App.openUri()", str);
        if (UrlUtils.isNotAboutBlank(safeParseUri)) {
            Intent intent = new Intent("android.intent.action.VIEW", safeParseUri);
            intent.addFlags(268435456);
            try {
                y0().startActivity(intent);
            } catch (ActivityNotFoundException e10) {
                N1(y0().getString(r1.error), 0);
                LogUtils.logException(false, e10);
            }
        }
    }

    @Nullable
    public String x0() {
        return this.f26622w;
    }

    public void x1(int i10) {
        boolean z10;
        if (i10 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        try {
            if (we.j.f(z10)) {
                RingtoneManager.getRingtone(y0(), RingtoneManager.getDefaultUri(i10)).play();
            }
        } catch (Exception unused) {
        }
    }

    public boolean y1() {
        a3 a3Var = a3.f30956a;
        a3Var.t(this, com.pokerstars.mf.f.DEEP_LINKS, new x(this));
        Uri uri = this.f26623x;
        if (uri == null) {
            return false;
        }
        a3Var.u(this, new y(uri));
        Fragment fragment = this.f26624y.get();
        if (fragment != g3.r()) {
            fragment = null;
        }
        handleApplicationURL(uri, fragment);
        this.f26623x = null;
        this.f26624y = new WeakReference<>((Object) null);
        return true;
    }

    @Nullable
    public synchronized gf.a z0() {
        String c10;
        if (sd.a.f28145b) {
            gf.f g10 = ff.a.c().g();
            gf.p p10 = ff.a.c().p();
            if (!(this.f26612m != null || g10 == null || p10 == null || (c10 = p10.c()) == null)) {
                gf.a b10 = g10.b(c10);
                this.f26612m = b10;
                b10.f(false);
                b10.e(false);
            }
        }
        return this.f26612m;
    }
}
