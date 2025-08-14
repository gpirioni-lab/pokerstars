package ag;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import androidx.appcompat.app.c;
import androidx.fragment.app.Fragment;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.pokerstars.casinog.activities.CheckLocationSettingsActivity;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.a;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.f;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.utils.LogUtils;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.impl.SrvApplicationImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import jf.l;
import jf.n0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.r1;
import ld.s1;
import org.jetbrains.annotations.NotNull;

public final class q {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final q f29191a = new q();

    /* renamed from: b  reason: collision with root package name */
    private static Location f29192b;

    /* renamed from: c  reason: collision with root package name */
    private static String f29193c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f29194d;

    public static final class a implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f29195a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Location f29196b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ a1 f29197c;

        a(Context context, Location location, a1 a1Var) {
            this.f29195a = context;
            this.f29196b = location;
            this.f29197c = a1Var;
        }

        /* access modifiers changed from: private */
        public static final void f(a1 a1Var, Object obj) {
            a1Var.a((Object) null, obj, (Error) null);
        }

        /* access modifiers changed from: private */
        public static final void g(a1 a1Var, String str) {
            a1Var.a((Object) null, str, (Error) null);
        }

        /* access modifiers changed from: private */
        public static final void h(a1 a1Var) {
            a1Var.a((Object) null, (Object) null, new Error(-1, "Google's geocoding failed and AlternativeGeocoder is off."));
        }

        /* access modifiers changed from: private */
        public static final void i(a1 a1Var, Throwable th2) {
            String message = th2.getMessage();
            a1Var.a((Object) null, (Object) null, new Error(-1, "Geocoding failed: " + message));
        }

        public void a(Object obj, Object obj2, Error error) {
            if (error != null || !(obj2 instanceof String)) {
                String str = null;
                try {
                    if (b2.k("withAlternativeGeocoder", false, false, 4, (Object) null)) {
                        f0.M.post(new n(this.f29197c, q.f29191a.C(this.f29195a, this.f29196b)));
                        return;
                    }
                    q qVar = q.f29191a;
                    Throwable th2 = new Throwable("Google's Geocoder failed");
                    if (error != null) {
                        str = error.getMessage();
                    }
                    qVar.s(th2, "initCountryCode geoCodingException: withAlternativeGeocoder is off. Error: " + str);
                    f0.M.post(new o(this.f29197c));
                } catch (Throwable th3) {
                    q.f29191a.s(th3, "initCountryCode Exception: AlternativeGeocoder failed");
                    f0.M.post(new p(this.f29197c, th3));
                }
            } else {
                f0.M.post(new m(this.f29197c, obj2));
            }
        }
    }

    public static final class b implements Geocoder.GeocodeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f29198a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Location f29199b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ a1 f29200c;

        b(Context context, Location location, a1 a1Var) {
            this.f29198a = context;
            this.f29199b = location;
            this.f29200c = a1Var;
        }

        public void onError(String str) {
            this.f29200c.a((Object) null, (Object) null, new Error(-1, str));
        }

        public void onGeocode(@NotNull List<Address> list) {
            this.f29200c.a((Object) null, q.f29191a.J(list, this.f29198a, this.f29199b), (Error) null);
        }
    }

    static final class c extends t implements Function1<Location, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Activity f29201l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ v f29202m;

        public static final class a implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ v f29203a;

            a(v vVar) {
                this.f29203a = vVar;
            }

            public void a(Object obj, Object obj2, Error error) {
                boolean z10;
                if (obj2 instanceof String) {
                    z10 = b2.s((String) obj2);
                } else {
                    z10 = false;
                }
                this.f29203a.a(z10);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(Activity activity, v vVar) {
            super(1);
            this.f29201l = activity;
            this.f29202m = vVar;
        }

        /* access modifiers changed from: private */
        public static final void c(Activity activity, Location location, v vVar) {
            q.t(activity, location, new a(vVar));
        }

        public final void b(Location location) {
            SrvApplicationImpl.executeAsync(new r(this.f29201l, location, this.f29202m), (Runnable) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Location) obj);
            return Unit.f39065a;
        }
    }

    public static final class d extends LocationCallback {
        d() {
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f29204l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Location f29205m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ String f29206n;

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ String f29207o;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(String str, Location location, String str2, String str3) {
            super(0);
            this.f29204l = str;
            this.f29205m = location;
            this.f29206n = str2;
            this.f29207o = str3;
        }

        @NotNull
        public final String invoke() {
            String str = this.f29204l;
            Location location = this.f29205m;
            Double d10 = null;
            Double valueOf = location != null ? Double.valueOf(location.getLatitude()) : null;
            Location location2 = this.f29205m;
            if (location2 != null) {
                d10 = Double.valueOf(location2.getLongitude());
            }
            String str2 = this.f29206n;
            String str3 = this.f29207o;
            return "updateLocationData() " + str + " - " + valueOf + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + d10 + " - " + str2 + "/" + str3;
        }
    }

    private q() {
    }

    private final Intent A(Activity activity) {
        return new Intent(activity, CheckLocationSettingsActivity.class);
    }

    public static final void B(@NotNull Activity activity) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", activity.getPackageName(), (String) null));
        try {
            activity.startActivityForResult(intent, -1);
        } catch (ActivityNotFoundException e10) {
            f0.N1(activity.getString(r1.error), 0);
            LogUtils.logException(false, e10);
        }
    }

    /* access modifiers changed from: private */
    public final String C(Context context, Location location) {
        String X0 = MfLobbyService.n1().X0("withAlternativeGeocoder.url");
        if (X0 == null) {
            X0 = "";
        }
        a.C0479a a10 = new com.pokerstars.mf.a().a(location.getLatitude(), location.getLongitude(), X0);
        if (a10 == null) {
            return null;
        }
        f29191a.P("AlternativeGeoCoder", context, location, a10.b(), a10.a());
        return a10.b();
    }

    private final void D(Context context, Location location, a1 a1Var) {
        if (Geocoder.isPresent()) {
            Geocoder geocoder = new Geocoder(context, Locale.US);
            try {
                if (Build.VERSION.SDK_INT >= 33) {
                    geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1, new b(context, location, a1Var));
                } else {
                    a1Var.a((Object) null, J(geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1), context, location), (Error) null);
                }
            } catch (Throwable th2) {
                s(th2, "Exception in performGoogleGeoCoding()");
                a1Var.a((Object) null, (Object) null, new Error(-1, th2.getMessage()));
            }
        } else {
            a1Var.a((Object) null, (Object) null, new Error(-1, "Geocoder is not present"));
        }
    }

    public static final boolean E(@NotNull Context context, @NotNull ArrayList<String> arrayList) {
        for (String k10 : arrayList) {
            if (f29191a.k(context, k10)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean F(@NotNull Context context, @NotNull String[] strArr) {
        for (String k10 : strArr) {
            if (f29191a.k(context, k10)) {
                return true;
            }
        }
        return false;
    }

    private final void G(Context context, String str) {
        r(context).edit().putString("KEY_ADMIN_AREA", str.toLowerCase(Locale.ROOT)).apply();
    }

    private final void H(Context context, String str) {
        if (!r.B(str, r(context).getString("KEY_COUNTRY_CODE", (String) null), true)) {
            r(context).edit().putString("KEY_COUNTRY_CODE", str.toLowerCase(Locale.ROOT)).apply();
            if (l.f38944o.a().i0() instanceof n0) {
                f29194d = true;
            } else {
                MfLobbyService.n1().Q2();
            }
        }
    }

    /* access modifiers changed from: private */
    public final String J(List<? extends Address> list, Context context, Location location) {
        String m10 = m(list);
        P("GeoCoder", context, location, m10, l(list));
        return m10;
    }

    @SuppressLint({"MissingPermission"})
    public static final void K(@NotNull Activity activity, @NotNull v vVar) {
        if (!F(activity, q())) {
            LocationServices.getFusedLocationProviderClient(activity).getLastLocation().addOnSuccessListener(new h(new c(activity, vVar))).addOnCanceledListener(new i(vVar)).addOnFailureListener(new j(vVar));
        } else {
            vVar.a(false);
        }
    }

    /* access modifiers changed from: private */
    public static final void L(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M(v vVar) {
        vVar.a(false);
    }

    /* access modifiers changed from: private */
    public static final void N(v vVar, Exception exc) {
        vVar.a(false);
    }

    private final void P(String str, Context context, Location location, String str2, String str3) {
        if (str2 != null) {
            f29191a.H(context, str2);
        }
        if (str3 != null) {
            f29191a.G(context, str3);
        }
        f29192b = location;
        f29193c = str2;
        a3.f(a3.f30956a, this, f.GEO_LOC, (com.pokerstars.mf.e) null, (f[]) null, new e(str, location, str2, str3), 6, (Object) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:53:0x00ed A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String i(java.lang.String r2) {
        /*
            r1 = this;
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toLowerCase(r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case -1999605349: goto L_0x00e1;
                case -1735713955: goto L_0x00d5;
                case -1675033524: goto L_0x00c9;
                case -1306968820: goto L_0x00bd;
                case -1266550708: goto L_0x00b1;
                case -1061744577: goto L_0x00a5;
                case -944782565: goto L_0x0099;
                case -920880655: goto L_0x008d;
                case -628823447: goto L_0x007f;
                case -229189725: goto L_0x0071;
                case 10881665: goto L_0x0063;
                case 115337966: goto L_0x0055;
                case 131051209: goto L_0x0047;
                case 396898544: goto L_0x0039;
                case 853168618: goto L_0x002b;
                case 953361892: goto L_0x001d;
                case 1478995431: goto L_0x000f;
                default: goto L_0x000d;
            }
        L_0x000d:
            goto L_0x00ed
        L_0x000f:
            java.lang.String r0 = "newfoundland and labrador"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0019
            goto L_0x00ed
        L_0x0019:
            java.lang.String r2 = "NL"
            goto L_0x00ef
        L_0x001d:
            java.lang.String r0 = "new brunswick"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0027
            goto L_0x00ed
        L_0x0027:
            java.lang.String r2 = "NB"
            goto L_0x00ef
        L_0x002b:
            java.lang.String r0 = "pennsylvania"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0035
            goto L_0x00ed
        L_0x0035:
            java.lang.String r2 = "PA"
            goto L_0x00ef
        L_0x0039:
            java.lang.String r0 = "new jersey"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0043
            goto L_0x00ed
        L_0x0043:
            java.lang.String r2 = "NJ"
            goto L_0x00ef
        L_0x0047:
            java.lang.String r0 = "manitoba"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0051
            goto L_0x00ed
        L_0x0051:
            java.lang.String r2 = "MB"
            goto L_0x00ef
        L_0x0055:
            java.lang.String r0 = "yukon"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x005f
            goto L_0x00ed
        L_0x005f:
            java.lang.String r2 = "YT"
            goto L_0x00ef
        L_0x0063:
            java.lang.String r0 = "nova scotia"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x006d
            goto L_0x00ed
        L_0x006d:
            java.lang.String r2 = "NS"
            goto L_0x00ef
        L_0x0071:
            java.lang.String r0 = "prince edward island"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x007b
            goto L_0x00ed
        L_0x007b:
            java.lang.String r2 = "PE"
            goto L_0x00ef
        L_0x007f:
            java.lang.String r0 = "colorado"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0089
            goto L_0x00ed
        L_0x0089:
            java.lang.String r2 = "CO"
            goto L_0x00ef
        L_0x008d:
            java.lang.String r0 = "alberta"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0096
            goto L_0x00ed
        L_0x0096:
            java.lang.String r2 = "AB"
            goto L_0x00ef
        L_0x0099:
            java.lang.String r0 = "québec"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x00a2
            goto L_0x00ed
        L_0x00a2:
            java.lang.String r2 = "QC"
            goto L_0x00ef
        L_0x00a5:
            java.lang.String r0 = "british columbia"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x00ae
            goto L_0x00ed
        L_0x00ae:
            java.lang.String r2 = "BC"
            goto L_0x00ef
        L_0x00b1:
            java.lang.String r0 = "northwest territories"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x00ba
            goto L_0x00ed
        L_0x00ba:
            java.lang.String r2 = "NT"
            goto L_0x00ef
        L_0x00bd:
            java.lang.String r0 = "ontario"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x00c6
            goto L_0x00ed
        L_0x00c6:
            java.lang.String r2 = "ON"
            goto L_0x00ef
        L_0x00c9:
            java.lang.String r0 = "michigan"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x00d2
            goto L_0x00ed
        L_0x00d2:
            java.lang.String r2 = "MI"
            goto L_0x00ef
        L_0x00d5:
            java.lang.String r0 = "saskatchewan"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x00de
            goto L_0x00ed
        L_0x00de:
            java.lang.String r2 = "SK"
            goto L_0x00ef
        L_0x00e1:
            java.lang.String r0 = "nunavut"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x00ea
            goto L_0x00ed
        L_0x00ea:
            java.lang.String r2 = "NU"
            goto L_0x00ef
        L_0x00ed:
            java.lang.String r2 = ""
        L_0x00ef:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ag.q.i(java.lang.String):java.lang.String");
    }

    public static final void j(@NotNull Fragment fragment, @NotNull androidx.activity.result.c<Intent> cVar) {
        cVar.a(f29191a.A(fragment.requireActivity()));
    }

    private final boolean k(Context context, String str) {
        return Build.VERSION.SDK_INT >= 23 && androidx.core.content.a.checkSelfPermission(context, str) != 0;
    }

    @NotNull
    public static final String l(List<? extends Address> list) {
        String adminArea;
        if (list == null) {
            return "";
        }
        if (!(!list.isEmpty())) {
            list = null;
        }
        if (list == null || (adminArea = ((Address) list.get(0)).getAdminArea()) == null) {
            return "";
        }
        return f29191a.i(adminArea);
    }

    public static final String m(List<? extends Address> list) {
        String countryCode;
        if (list != null) {
            if (!(!list.isEmpty())) {
                list = null;
            }
            if (!(list == null || (countryCode = ((Address) list.get(0)).getCountryCode()) == null)) {
                return countryCode.toLowerCase(Locale.ROOT);
            }
        }
        return null;
    }

    public static final String n(@NotNull Context context) {
        return f29191a.r(context).getString("KEY_ADMIN_AREA", (String) null);
    }

    public static final String o(@NotNull Context context) {
        return f29191a.r(context).getString("KEY_COUNTRY_CODE", (String) null);
    }

    @NotNull
    public static final String[] q() {
        return new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
    }

    private final SharedPreferences r(Context context) {
        return context.getSharedPreferences("location_preferences", 0);
    }

    /* access modifiers changed from: private */
    public final void s(Throwable th2, String str) {
        d1.g(th2, "MfLocationUtils error: " + str);
    }

    public static final synchronized void t(@NotNull Context context, Location location, @NotNull a1 a1Var) {
        synchronized (q.class) {
            if (Intrinsics.a(location, f29192b)) {
                f0.M.post(new k(a1Var));
            }
            if (location != null) {
                f29191a.D(context, location, new a(context, location, a1Var));
            } else {
                f0.M.post(new l(a1Var));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void u(a1 a1Var) {
        a1Var.a((Object) null, f29193c, (Error) null);
    }

    /* access modifiers changed from: private */
    public static final void v(a1 a1Var) {
        a1Var.a((Object) null, (Object) null, new Error(-1, "Geocoding failed. location = null"));
    }

    private final c.a w(Context context) {
        return new c.a(context, s1.AppCompatAlertDialogStyle).setTitle((CharSequence) f0.A0().getAppName()).setCancelable(false);
    }

    @NotNull
    public static final c.a x(@NotNull Context context, int i10) {
        c.a w10 = f29191a.w(context);
        if (i10 != -1) {
            w10.setMessage(i10);
        }
        return w10;
    }

    @NotNull
    public static final c.a y(@NotNull Context context, String str, String str2) {
        boolean z10;
        c.a w10 = f29191a.w(context);
        boolean z11 = false;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            w10.setTitle((CharSequence) str);
        }
        if (str2 == null || str2.length() == 0) {
            z11 = true;
        }
        if (!z11) {
            w10.setMessage((CharSequence) str2);
        }
        return w10;
    }

    @NotNull
    public static final LocationRequest z() {
        return new LocationRequest.Builder(100, 100).build();
    }

    public final void I(boolean z10) {
        f29194d = z10;
    }

    @SuppressLint({"MissingPermission"})
    public final void O(@NotNull Activity activity) {
        if (!F(activity, q())) {
            LocationServices.getFusedLocationProviderClient(activity).requestLocationUpdates(z(), (LocationCallback) new d(), (Looper) null);
        }
    }

    public final boolean p() {
        return f29194d;
    }
}
