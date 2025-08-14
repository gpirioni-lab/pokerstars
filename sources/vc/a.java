package vc;

import android.content.Context;
import android.os.Build;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.z;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.urbanairship.json.matchers.VersionMatcher;
import eg.g;
import eg.h;
import gf.f;
import ig.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sd.d;
import tf.q;
import we.b2;
import we.p1;

public final class a implements sd.e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f28539a;

    /* renamed from: b  reason: collision with root package name */
    private final f f28540b;

    /* renamed from: c  reason: collision with root package name */
    private fg.c f28541c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f28542d;

    /* renamed from: vc.a$a  reason: collision with other inner class name */
    public /* synthetic */ class C0433a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f28543a;

        /* JADX WARNING: Can't wrap try/catch for region: R(31:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|31) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0050 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x005a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0064 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x006e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0082 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                sd.d$a[] r0 = sd.d.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                sd.d$a r1 = sd.d.a.kBEInputType_switch     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                sd.d$a r1 = sd.d.a.kBEInputType_text     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                sd.d$a r1 = sd.d.a.kBEInputType_range     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                sd.d$a r1 = sd.d.a.kBEInputType_dropdown     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                sd.d$a r1 = sd.d.a.kBEInputType_date     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                sd.d$a r1 = sd.d.a.kBEInputType_tel     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                sd.d$a r1 = sd.d.a.kBEInputType_radio     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                sd.d$a r1 = sd.d.a.kBEInputType_number     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                sd.d$a r1 = sd.d.a.kBEInputType_password     // Catch:{ NoSuchFieldError -> 0x005a }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005a }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x005a }
            L_0x005a:
                sd.d$a r1 = sd.d.a.kBEInputType_textarea     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                sd.d$a r1 = sd.d.a.kBEInputType_checkbox     // Catch:{ NoSuchFieldError -> 0x006e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006e }
            L_0x006e:
                sd.d$a r1 = sd.d.a.kBEInputType_comboList     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                sd.d$a r1 = sd.d.a.kBEInputType_bundleControl     // Catch:{ NoSuchFieldError -> 0x0082 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0082 }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0082 }
            L_0x0082:
                sd.d$a r1 = sd.d.a.kBEInputType_listControl     // Catch:{ NoSuchFieldError -> 0x008c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008c }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x008c }
            L_0x008c:
                f28543a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vc.a.C0433a.<clinit>():void");
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Pair<String, Object> f28544l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ ArrayList<tg.b> f28545m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Pair<String, ? extends Object> pair, ArrayList<tg.b> arrayList) {
            super(0);
            this.f28544l = pair;
            this.f28545m = arrayList;
        }

        @NotNull
        public final String invoke() {
            String C = p1.C(this.f28544l.toString());
            String C2 = p1.C(this.f28545m.toString());
            return "Mf - GAI Snowplow event report: 'Event Payload: '" + C + "', Additional Contexts: '" + C2;
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f28546l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(0);
            this.f28546l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f28546l;
            return "Mf - GAI SP Business Events created with endpoint: " + str;
        }
    }

    static final class d extends t implements Function1<MfAppHealthClient, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Map<String, Object> f28547l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(Map<String, Object> map) {
            super(1);
            this.f28547l = map;
        }

        public final void a(@NotNull MfAppHealthClient mfAppHealthClient) {
            mfAppHealthClient.x(com.pokerstars.casinog.analytics.reporting.b.Error, this.f28547l);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((MfAppHealthClient) obj);
            return Unit.f39065a;
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f28548l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(String str) {
            super(0);
            this.f28548l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f28548l;
            return "Mf - GAI Snowplow event report: 'Event Screen name: " + str;
        }
    }

    public a(@NotNull Context context, f fVar) {
        String str;
        fg.b subject;
        this.f28539a = context;
        this.f28540b = fVar;
        fg.c cVar = this.f28541c;
        if (cVar == null || (subject = cVar.getSubject()) == null) {
            str = null;
        } else {
            str = subject.p();
        }
        this.f28542d = str == null ? "" : str;
    }

    private final tg.b n() {
        PYRLicense pYRLicense;
        String str;
        if (q.f39876r0) {
            pYRLicense = PYRLicense.PYRL_EU;
        } else {
            pYRLicense = Configuration.getSiteId();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("brandId", Integer.valueOf(Configuration.getBrand().swigValue()));
        hashMap.put("siteId", Integer.valueOf(pYRLicense.swigValue()));
        hashMap.put(RemoteConfigConstants.RequestFieldKey.LANGUAGE_CODE, Configuration.getLocaleCode());
        if (MfRAMService.R1().P3()) {
            str = "PM";
        } else {
            str = "RM";
        }
        hashMap.put("playMode", str);
        hashMap.put(VersionMatcher.ALTERNATE_VERSION_KEY, "3.71.11.68021");
        return new tg.b("iglu:com.starsgroup/app/jsonschema/3-0-2", (Object) hashMap);
    }

    private final String o() {
        String str = "Android/" + Build.VERSION.RELEASE;
        return l1.c() + "/andr-4.1.2" + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str;
    }

    private final String p(d.a aVar) {
        switch (aVar == null ? -1 : C0433a.f28543a[aVar.ordinal()]) {
            case 1:
                return "switch";
            case 2:
                return "text";
            case 3:
                return SessionDescription.ATTR_RANGE;
            case 4:
                return "dropdown";
            case 5:
                return "date";
            case 6:
                return "tel";
            case 7:
                return "radio";
            case 8:
                return "number";
            case 9:
                return "password";
            case 10:
                return "textarea";
            case 11:
                return "checkbox";
            case 12:
                return "comboList";
            case 13:
                return "bundleControl";
            case 14:
                return "listControl";
            default:
                return "";
        }
    }

    private final String q() {
        MfRAMService R1 = MfRAMService.R1();
        R1.E6();
        R1.G6();
        String F6 = R1.F6();
        f4.f31157e.a();
        return F6;
    }

    private final fg.c r() {
        if (!sd.c.f28159a.k()) {
            return null;
        }
        if (this.f28541c == null) {
            long H6 = MfRAMService.R1().H6();
            String q10 = q();
            eg.e eVar = new eg.e(q10, sg.c.POST);
            h b10 = new h("ng-mobile").a(false).j(false).m(false).e(false).b(false);
            eg.b bVar = new eg.b();
            g gVar = new g();
            gVar.c(o().toLowerCase(Locale.ROOT));
            eg.d dVar = new eg.d((Map<String, jg.b>) null);
            dVar.v("snow-plow-app-entity", new jg.b(q.e(n())));
            TimeUnit timeUnit = TimeUnit.MINUTES;
            eg.f fVar = new eg.f(new vg.c(H6, timeUnit), new vg.c(H6, timeUnit));
            eg.c cVar = new eg.c(vg.a.CONSENT, "C96E878A-C7A3-4336-9103-EA27612002BA", "", "");
            this.f28541c = dg.a.a(this.f28539a, "qa1", eVar, bVar, b10, fVar, cVar, gVar, dVar);
            a3.R(a3.f30956a, this, com.pokerstars.mf.f.SNOWPLOW, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new c(q10), 6, (Object) null);
        }
        return this.f28541c;
    }

    private final tg.b s() {
        if (!MfRAMService.R1().B3()) {
            return null;
        }
        long realMoneyBalance = z.f31853c.o().getRealMoneyBalance();
        HashMap hashMap = new HashMap();
        hashMap.put("rmBalance", Long.valueOf(realMoneyBalance));
        return new tg.b("iglu:com.starsgroup/user/jsonschema/1-0-0", (Object) hashMap);
    }

    public void a(@NotNull String str) {
        fg.c cVar = this.f28541c;
        fg.b subject = cVar != null ? cVar.getSubject() : null;
        if (subject != null) {
            subject.a(str);
        }
    }

    public void add(@NotNull String str) {
        fg.a h10;
        fg.c cVar = this.f28541c;
        if (cVar != null && (h10 = cVar.h()) != null) {
            h10.v("snow-plow-app-entity", new jg.b(q.e(n())));
        }
    }

    public void b(@NotNull String str, List<? extends Pair<String, ? extends Object>> list) {
        String L = r.L(str, "sn.", "", false, 4, (Object) null);
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        hashMap.put("buttonName", L);
        Pair pair = new Pair("iglu:com.starsgroup/button_click/jsonschema/1-0-0", hashMap);
        if (list != null) {
            arrayList.addAll(list);
        }
        m(pair, arrayList);
    }

    public void c(@NotNull String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("destinationUrl", str);
        m(new Pair("iglu:com.starsgroup/link_click/jsonschema/2-0-0", hashMap), (List<? extends Pair<String, ? extends Object>>) null);
    }

    @NotNull
    public String d() {
        return this.f28542d;
    }

    public void e(@NotNull String str, d.a aVar) {
        String p10 = p(aVar);
        HashMap hashMap = new HashMap();
        hashMap.put("fieldName", str);
        hashMap.put("fieldType", p10);
        m(new Pair("iglu:com.starsgroup/input_focus/jsonschema/1-0-0", hashMap), (List<? extends Pair<String, ? extends Object>>) null);
    }

    public void f() {
        m(new Pair("iglu:com.starsgroup/application_install/jsonschema/1-0-0", new HashMap()), (List<? extends Pair<String, ? extends Object>>) null);
    }

    public void g(String str, d.a aVar, @NotNull sd.d dVar) {
        boolean z10;
        int i10;
        boolean z11;
        boolean z12;
        String p10 = p(aVar);
        boolean z13 = false;
        if (p10.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            HashMap hashMap = new HashMap();
            hashMap.put("fieldName", str);
            hashMap.put("fieldType", p10);
            hashMap.put("isAutoFilled", Boolean.FALSE);
            if (aVar == null) {
                i10 = -1;
            } else {
                i10 = C0433a.f28543a[aVar.ordinal()];
            }
            if (i10 == 1) {
                hashMap.put("boolInput", Boolean.valueOf(r.B(dVar.d(), mpsrvConstants.PYRC2LTrue, true)));
            } else if (i10 == 2 || i10 == 3) {
                if (dVar.d().length() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    hashMap.put("strInput", dVar.d());
                }
                if (dVar.b() != null) {
                    String[] b10 = dVar.b();
                    if (b10 != null) {
                        if (b10.length == 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (!z12) {
                            z13 = true;
                        }
                    }
                    if (z13) {
                        hashMap.put("fieldErrors", dVar.b());
                    }
                }
            } else if (i10 == 4) {
                hashMap.put("strInput", dVar.d());
                if (dVar.e() != null) {
                    hashMap.put("fieldSuggestions", dVar.e());
                }
            }
            m(new Pair("iglu:com.starsgroup/input_fill/jsonschema/3-0-1", hashMap), (List<? extends Pair<String, ? extends Object>>) null);
        }
    }

    public void h(@NotNull String str, Pair<String, ? extends Object> pair) {
        f fVar = this.f28540b;
        if (fVar != null && !fVar.c() && sd.a.f28145b) {
            String m02 = MfLobbyService.n1().m0(r.L(str, "sn.", "", false, 4, (Object) null));
            if (r.A(m02, ".menu", false, 2, (Object) null)) {
                m02 = r.L(m02, ".menu", "-home", false, 4, (Object) null);
            }
            if (Intrinsics.a(m02, "casino") || Intrinsics.a(m02, "sports")) {
                m02 = m02 + "-home";
            }
            ig.h hVar = new ig.h(m02, b2.b(str));
            if (pair != null) {
                hVar.f38734a.add(new tg.b(pair.c(), (Object) pair.d()));
            }
            if (r() != null) {
                a3.v(a3.f30956a, this, com.pokerstars.mf.f.SNOWPLOW, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new e(m02), 6, (Object) null);
                fg.c r10 = r();
                if (r10 != null) {
                    r10.t(hVar);
                }
            }
        }
    }

    public void i() {
        m(new Pair("iglu:com.starsgroup/application_open/jsonschema/1-0-0", new HashMap()), (List<? extends Pair<String, ? extends Object>>) null);
    }

    public void j(@NotNull String str) {
        String str2;
        if (r.R(str, "sn.poker", false, 2, (Object) null)) {
            str2 = "sn.poker";
        } else {
            str2 = str;
        }
        String L = r.L(str2, "sn.", "", false, 4, (Object) null);
        HashMap hashMap = new HashMap();
        hashMap.put("tabName", L);
        m(new Pair("iglu:com.starsgroup/tab_click/jsonschema/1-0-0", hashMap), (List<? extends Pair<String, ? extends Object>>) null);
    }

    public void k(String str, String str2, String str3, String str4) {
        HashMap hashMap = new HashMap();
        hashMap.put("errorCode", p1.x(str));
        if (str2 != null) {
            hashMap.put("errorReason", p1.x(str2));
        }
        if (str3 != null) {
            hashMap.put("errorContext", p1.x(str3));
        }
        if (str4 != null) {
            hashMap.put("fieldName", str4);
        }
        m(new Pair("iglu:com.starsgroup/error_view/jsonschema/3-0-1", hashMap), (List<? extends Pair<String, ? extends Object>>) null);
        MfAppHealthClient.f23736g.g(new d(hashMap));
    }

    public void l(@NotNull sd.d dVar) {
        HashMap hashMap = new HashMap();
        Pair pair = new Pair("iglu:com.starsgroup/results_view/jsonschema/2-0-0", hashMap);
        hashMap.put("userInput", dVar.d());
        hashMap.put("totalResults", Integer.valueOf(dVar.c()));
        m(pair, dVar.a());
    }

    public void m(Pair<String, ? extends Object> pair, List<? extends Pair<String, ? extends Object>> list) {
        f fVar;
        fg.c r10;
        if (pair != null && (fVar = this.f28540b) != null && !fVar.c() && sd.a.f28145b) {
            i iVar = new i(new tg.b(pair.c(), (Object) pair.d()));
            tg.b s10 = s();
            ArrayList arrayList = new ArrayList();
            if (s10 != null) {
                arrayList.add(s10);
            }
            if (list != null) {
                for (Pair pair2 : list) {
                    arrayList.add(new tg.b((String) pair2.c(), pair2.d()));
                }
            }
            iVar.f(arrayList);
            a3.v(a3.f30956a, this, com.pokerstars.mf.f.SNOWPLOW, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(pair, arrayList), 6, (Object) null);
            if (r() != null && (r10 = r()) != null) {
                r10.t(iVar);
            }
        }
    }

    public void pause() {
        fg.c cVar = this.f28541c;
        if (cVar != null) {
            cVar.pause();
        }
    }

    public void remove(@NotNull String str) {
        fg.a h10;
        fg.c cVar = this.f28541c;
        if (cVar != null && (h10 = cVar.h()) != null) {
            h10.remove("snow-plow-app-entity");
        }
    }

    public void resume() {
        fg.c cVar = this.f28541c;
        if (cVar != null) {
            cVar.resume();
        }
    }
}
