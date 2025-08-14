package sa;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b7.h;
import bb.f0;
import com.google.android.gms.common.internal.ImagesContract;
import com.liveperson.infra.q;
import com.liveperson.infra.r;
import com.liveperson.infra.v;
import com.liveperson.messaging.background.BackgroundActionsService;
import com.liveperson.messaging.background.d;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import gb.a4;
import gb.b0;
import gb.c3;
import gb.d4;
import gb.e3;
import gb.i1;
import gb.n3;
import gb.o3;
import gb.r2;
import gb.v3;
import gb.z0;
import gb.z3;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s9.a0;
import s9.g0;
import s9.m;
import s9.p;
import s9.w;
import x8.o;
import za.e0;
import za.k0;
import za.n0;
import za.s;
import za.t;
import za.x;

public class j0 implements c {
    private sb.c A;
    private mb.i B;
    private final String C = "KEY_DID_CLEAR_HISTORY";
    private String D;

    /* renamed from: a  reason: collision with root package name */
    public cb.f f28010a;

    /* renamed from: b  reason: collision with root package name */
    public cb.a f28011b;

    /* renamed from: c  reason: collision with root package name */
    public r2 f28012c;

    /* renamed from: d  reason: collision with root package name */
    public b0 f28013d;

    /* renamed from: e  reason: collision with root package name */
    public z0 f28014e;

    /* renamed from: f  reason: collision with root package name */
    public c3 f28015f;

    /* renamed from: g  reason: collision with root package name */
    public i1 f28016g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f28017h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f28018i;

    /* renamed from: j  reason: collision with root package name */
    private cb.d f28019j;

    /* renamed from: k  reason: collision with root package name */
    public cb.c f28020k;

    /* renamed from: l  reason: collision with root package name */
    public y f28021l = new y();

    /* renamed from: m  reason: collision with root package name */
    private g0 f28022m;

    /* renamed from: n  reason: collision with root package name */
    private com.liveperson.messaging.background.d f28023n;

    /* renamed from: o  reason: collision with root package name */
    private PendingIntent f28024o = null;

    /* renamed from: p  reason: collision with root package name */
    private Notification.Builder f28025p = null;

    /* renamed from: q  reason: collision with root package name */
    private Notification.Builder f28026q = null;

    /* renamed from: r  reason: collision with root package name */
    private boolean f28027r;

    /* renamed from: s  reason: collision with root package name */
    private f0 f28028s;

    /* renamed from: t  reason: collision with root package name */
    private com.liveperson.infra.d f28029t;

    /* renamed from: u  reason: collision with root package name */
    private w f28030u;

    /* renamed from: v  reason: collision with root package name */
    private int f28031v;

    /* renamed from: w  reason: collision with root package name */
    private int f28032w;

    /* renamed from: x  reason: collision with root package name */
    private int f28033x;

    /* renamed from: y  reason: collision with root package name */
    private String f28034y;

    /* renamed from: z  reason: collision with root package name */
    private String f28035z;

    class a implements com.liveperson.infra.g<Integer, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ za.d f28036a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f28037b;

        a(za.d dVar, String str) {
            this.f28036a = dVar;
            this.f28037b = str;
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            if (Integer.parseInt(exc.getMessage()) == 400) {
                u7.c.f17176a.g("Messaging", u7.b.DIALOGS, r7.a.ERR_00000074, "Failed to close dialog due to an error (with code 400), closing the whole conversation.", exc);
                j0 j0Var = j0.this;
                b0 b0Var = j0Var.f28013d;
                String str = this.f28037b;
                new za.w(b0Var, str, j0Var.f28011b.g(str)).execute();
            }
            this.f28036a.a((com.liveperson.infra.g<Integer, Exception>) null);
        }

        /* renamed from: b */
        public void onSuccess(Integer num) {
            this.f28036a.a((com.liveperson.infra.g<Integer, Exception>) null);
            j0.this.I0();
        }
    }

    class b implements com.liveperson.infra.g<Integer, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ za.d f28039a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.liveperson.infra.g f28040b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f28041c;

        b(za.d dVar, com.liveperson.infra.g gVar, String str) {
            this.f28039a = dVar;
            this.f28040b = gVar;
            this.f28041c = str;
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("Messaging", "Exception when closing dialog " + this.f28041c + ": " + exc.getMessage());
            this.f28039a.a((com.liveperson.infra.g<Integer, Exception>) null);
            com.liveperson.infra.g gVar = this.f28040b;
            if (gVar != null) {
                gVar.onError(exc);
            }
        }

        /* renamed from: b */
        public void onSuccess(Integer num) {
            this.f28039a.a((com.liveperson.infra.g<Integer, Exception>) null);
            com.liveperson.infra.g gVar = this.f28040b;
            if (gVar != null) {
                gVar.onSuccess(num);
            }
            j0.this.I0();
        }
    }

    class c implements h9.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h9.a f28043a;

        c(h9.a aVar) {
            this.f28043a = aVar;
        }

        public void a() {
            this.f28043a.a();
        }
    }

    class d extends i9.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f28045a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ o0 f28046b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ i9.d f28047c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f28048d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ r f28049e;

        class a implements g9.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ g9.a f28051a;

            /* renamed from: sa.j0$d$a$a  reason: collision with other inner class name */
            class C0423a implements com.liveperson.infra.g<Void, Exception> {
                C0423a() {
                }

                /* renamed from: a */
                public void onError(Exception exc) {
                    a aVar = a.this;
                    if (!d.this.f28048d) {
                        aVar.f28051a.b(exc);
                    }
                }

                /* renamed from: b */
                public void onSuccess(Void voidR) {
                    a aVar = a.this;
                    if (!d.this.f28048d) {
                        aVar.f28051a.a();
                    }
                }
            }

            a(g9.a aVar) {
                this.f28051a = aVar;
            }

            public void a() {
                if (d.this.f28048d) {
                    this.f28051a.a();
                }
                d dVar = d.this;
                j0.this.Y0(dVar.f28046b.a(), d.this.f28046b.d(), d.this.f28049e, new C0423a(), true);
            }

            public void b(Exception exc) {
                this.f28051a.b(exc);
            }
        }

        class b implements h9.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ h9.a f28054a;

            b(h9.a aVar) {
                this.f28054a = aVar;
            }

            public void a() {
                j0.this.r0(this.f28054a);
            }
        }

        d(Context context, o0 o0Var, i9.d dVar, boolean z10, r rVar) {
            this.f28045a = context;
            this.f28046b = o0Var;
            this.f28047c = dVar;
            this.f28048d = z10;
            this.f28049e = rVar;
        }

        public l7.d a() {
            return this.f28047c.a();
        }

        public void b() {
            j0.this.Y(this.f28045a, this.f28046b);
            this.f28047c.b();
        }

        public void c() {
            this.f28047c.c();
            j0.this.p();
        }

        public void d(g9.a aVar) {
            this.f28047c.d(new a(aVar));
        }

        public void e(h9.a aVar) {
            this.f28047c.e(new b(aVar));
        }
    }

    static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f28056a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|(3:13|14|16)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|16) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                gb.z3$c[] r0 = gb.z3.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f28056a = r0
                gb.z3$c r1 = gb.z3.c.CONSUMER_IMAGE_MASKED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f28056a     // Catch:{ NoSuchFieldError -> 0x001d }
                gb.z3$c r1 = gb.z3.c.CONSUMER_IMAGE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f28056a     // Catch:{ NoSuchFieldError -> 0x0028 }
                gb.z3$c r1 = gb.z3.c.CONSUMER_DOCUMENT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f28056a     // Catch:{ NoSuchFieldError -> 0x0033 }
                gb.z3$c r1 = gb.z3.c.CONSUMER_VOICE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f28056a     // Catch:{ NoSuchFieldError -> 0x003e }
                gb.z3$c r1 = gb.z3.c.CONSUMER_URL     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f28056a     // Catch:{ NoSuchFieldError -> 0x0049 }
                gb.z3$c r1 = gb.z3.c.CONSUMER_URL_MASKED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f28056a     // Catch:{ NoSuchFieldError -> 0x0054 }
                gb.z3$c r1 = gb.z3.c.CONSUMER_FORM     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: sa.j0.e.<clinit>():void");
        }
    }

    class f extends i9.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i9.c f28057a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f28058b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ o0 f28059c;

        f(i9.c cVar, Context context, o0 o0Var) {
            this.f28057a = cVar;
            this.f28058b = context;
            this.f28059c = o0Var;
        }

        public l7.c a() {
            return this.f28057a.a();
        }

        public void b() {
            j0.this.Y(this.f28058b, this.f28059c);
            this.f28057a.b();
        }
    }

    class g implements d.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28061a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f28062b;

        g(String str, String str2) {
            this.f28061a = str;
            this.f28062b = str2;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d(String str, String str2) {
            j0.this.P().D(str, str2);
        }

        public void a() {
            u7.c.f17176a.a("Messaging", "onDoneUpload!");
        }

        public void b(Throwable th2) {
            o7.g.b(new k0(this, this.f28061a, this.f28062b));
            u7.c.f17176a.b("Messaging", "onFailedUpload! ", th2);
        }
    }

    class h implements d.i {
        h() {
        }

        public void a() {
            u7.c.f17176a.a("Messaging", "onDoneUpload!");
        }

        public void b(Throwable th2) {
            u7.c.f17176a.b("Messaging", "onFailedUpload! ", th2);
            com.liveperson.infra.i.instance.getApplicationHandler().post(new l0());
        }
    }

    class i implements d.h {
        i() {
        }

        public void a(Throwable th2) {
            u7.c.f17176a.b("Messaging", "onFailedDownload! ", th2);
            com.liveperson.infra.i.instance.getApplicationHandler().post(new m0());
        }

        public void b() {
            u7.c.f17176a.a("Messaging", "onDoneDownload!");
        }
    }

    class j implements com.liveperson.infra.g<Object, Throwable> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28066a;

        j(String str) {
            this.f28066a = str;
        }

        public void onError(Throwable th2) {
            u7.c.f17176a.q("Messaging", "an error during generating OTK", th2);
            n0.b().a().f28012c.f25830e.b(this.f28066a).l(v3.a.ERROR);
            n0.b().a().f28012c.T2(n0.b().a().f28012c.f25830e.b(this.f28066a), f7.e.ERROR);
        }

        public void onSuccess(Object obj) {
            h.a.C0246a aVar = (h.a.C0246a) obj;
            j0.this.f28012c.f25830e.d(this.f28066a, aVar.f17250b, aVar.f17251c);
            v3 b10 = j0.this.f28012c.f25830e.b(this.f28066a);
            if (b10 == null) {
                u7.c.f17176a.a("Messaging", "no form was found ");
                return;
            }
            String h10 = b10.h();
            u7.c cVar = u7.c.f17176a;
            cVar.a("Messaging", "url = " + h10);
            Bundle bundle = new Bundle();
            bundle.putString(ImagesContract.URL, h10);
            bundle.putString("invitation_id", this.f28066a);
            bundle.putString("form_title", b10.e());
            cVar.a("Messaging", "Sending PCI update invitationId = " + cVar.m(this.f28066a) + " form title : " + cVar.m(b10.e()));
            a0.b("BROADCAST_UPDATE_FORM_URL", bundle);
        }
    }

    class k implements fc.a {
        k() {
        }

        public void b(@NonNull gc.a aVar) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("Messaging", "new Engagement received" + cVar.m(aVar));
            com.liveperson.infra.d E = j0.this.E();
            List<bc.a> d10 = aVar.d();
            if (d10 != null && !d10.isEmpty()) {
                bc.a aVar2 = d10.get(0);
                try {
                    com.liveperson.infra.b a10 = E.a();
                    if (a10 != null) {
                        a10.g(aVar2.c());
                        E.h(a10);
                    }
                } catch (Exception e10) {
                    u7.c.f17176a.p("Messaging", String.valueOf(e10));
                }
            }
        }

        /* renamed from: c */
        public void a(@NonNull fc.c cVar, @Nullable Exception exc) {
            if (exc != null) {
                u7.c cVar2 = u7.c.f17176a;
                cVar2.p("Messaging", "getNewEngagement: onError " + cVar + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + exc.getMessage());
            }
        }
    }

    @Nullable
    private a D(String str, String str2) {
        if (!this.f28010a.p(str2) && !P().f()) {
            u7.c.f17176a.a("Messaging", "Socket is not open");
            return a.NO_NETWORK;
        } else if (this.f28013d.O0(str)) {
            return null;
        } else {
            u7.c.f17176a.a("Messaging", "There's no active dialog");
            return a.NOT_ACTIVE;
        }
    }

    private void E0(String str, String str2) {
        try {
            String string = new JSONObject(str2).getString("invitationId");
            if (TextUtils.isEmpty(string)) {
                u7.c.f17176a.d("Messaging", r7.a.ERR_00000071, "invitationID was null while re-sending Secure Form.");
            } else {
                N0(string, str);
            }
        } catch (JSONException e10) {
            u7.c.f17176a.e("Messaging", r7.a.ERR_00000070, "Failed to parse message JSON while re-sending Secure Form.", e10);
        }
    }

    @Nullable
    private a F(o3 o3Var) {
        if (o3Var == null || !o3Var.v()) {
            return a.NOT_ACTIVE;
        }
        if (o3Var.h() == f7.g.POST_SURVEY) {
            return a.POST_SURVEY_IN_PROGRESS;
        }
        return null;
    }

    private void N0(String str, String str2) {
        v3 b10 = this.f28012c.f25830e.b(str);
        if (b10 == null) {
            u7.c cVar = u7.c.f17176a;
            r7.a aVar = r7.a.ERR_0000006F;
            cVar.d("Messaging", aVar, "Failed to re-send form ID " + str + " : form not found in FormsManager.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("submissionId", b10.k());
            jSONObject.put("invitationId", b10.f());
            this.f28012c.f25830e.c(b10.f(), b10.k());
            s9.f0 c10 = N(this.f28014e.f(b10.b()).b()).c(jSONObject.toString(), false);
            if (c10 == null) {
                b10.l(v3.a.ERROR);
                b1(b10.f(), b10.b(), z3.c.AGENT_FORM, z3.b.ERROR);
                return;
            }
            c10.f(jSONObject.toString());
            jSONObject.put("formTitle", b10.e());
            c10.e(jSONObject.toString());
            if (!TextUtils.isEmpty(str2)) {
                new za.r(b10, str2, c10, this).execute();
            } else {
                new e0(b10, c10, this).execute();
            }
            b1(b10.f(), b10.b(), z3.c.AGENT_FORM, z3.b.SUBMITTED);
        } catch (JSONException e10) {
            u7.c.f17176a.e("Messaging", r7.a.ERR_00000072, "JSONException while constructing JSON Object.", e10);
        }
    }

    private void V(String str, k7.a aVar, @Nullable com.liveperson.infra.d dVar) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("Messaging", "Init brand " + str);
        this.f28011b.a(str);
        this.f28011b.s(str, aVar);
        if (dVar != null) {
            U0(dVar);
        }
        this.f28010a.b(str);
    }

    private void X(Context context) {
        this.f28010a = new cb.f(this);
        this.f28011b = new cb.a(this.f28019j);
        this.f28012c = new r2(this);
        this.f28013d = new b0(this);
        this.f28014e = new z0(this);
        this.f28015f = new c3();
        this.f28016g = new i1();
        this.f28020k = new cb.c(this);
        this.f28018i = m7.b.b(x7.a.upload_photo_using_service);
        this.f28023n = new com.liveperson.messaging.background.d(this, context);
        this.f28027r = m7.b.b(x7.a.enable_structured_content);
        this.f28028s = new f0();
        this.f28031v = m7.b.g(x7.e.max_number_stored_images);
        this.f28032w = m7.b.g(x7.e.max_number_stored_voice_files);
        this.f28033x = m7.b.g(x7.e.max_number_stored_documents);
        this.f28030u = new w();
        this.A = sb.c.f(this);
        this.B = new mb.i(new mb.c(this), this.f28013d.L0(), this.f28014e.I0(), this.f28012c.F1(), this.A);
    }

    /* access modifiers changed from: private */
    public void Y(Context context, o0 o0Var) {
        u7.c.f17176a.a("Messaging", "Initializing...");
        if (o0Var != null) {
            this.D = o0Var.a();
        }
        String i10 = w7.b.e().i("SDK_VERSION_PREFERENCE_KEY", "appLevelPreferences", o0Var.c());
        a1(o0Var);
        X(context);
        s(i10, o0Var.a());
        this.f28010a.k();
        n();
    }

    private void a1(o0 o0Var) {
        if (o0Var != null) {
            this.f28019j = new cb.d(o0Var.d(), o0Var.c());
        } else if (this.f28019j == null) {
            this.f28019j = new cb.d();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0(Integer num) {
        this.f28013d.o0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0(String str, Integer num) {
        this.f28014e.p0();
        this.f28013d.p0(str).g(new i0(this)).c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0(String str, Integer num) {
        this.f28012c.e1();
        this.f28014e.q0(str).g(new h0(this, str)).c();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void h0(Integer num) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("Messaging", "clearHistory: Removed " + num + " messages");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void i0(Integer num) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("Messaging", "clearHistory: Removed " + num + " dialogs");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void j0(Integer num) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("Messaging", "clearHistory: Removed " + num + " conversations");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0(String str, z3.c cVar, String str2, long j10, z3 z3Var) {
        s sVar;
        String str3 = str;
        o3 d10 = this.f28014e.n1(str).d();
        if (z3Var != null) {
            String e10 = z3Var.e();
            switch (e.f28056a[cVar.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    String str4 = str2;
                    String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(z3Var.a());
                    if (extensionFromMimeType != null) {
                        x0(ua.g.getFileTypeFromExtension(extensionFromMimeType), d10.b(), d10.q(), str2, e10, z3Var.i(), j10);
                        return;
                    }
                    return;
                case 4:
                    String str5 = str2;
                    x0(ua.g.VOICE, d10.b(), d10.q(), str2, e10, z3Var.i(), j10);
                    return;
                case 5:
                case 6:
                    String str6 = str2;
                    String str7 = str2;
                    new t(this, str7, d10.q(), d10.b(), N(d10.b()).c(e10, true)).execute();
                    return;
                case 7:
                    E0(str2, e10);
                    return;
                default:
                    String str8 = str2;
                    s9.f0 c10 = N(d10.b()).c(e10, true);
                    if (TextUtils.isEmpty(z3Var.f())) {
                        sVar = new s(this, str2, d10.q(), d10.b(), c10);
                    } else {
                        try {
                            sVar = new s(this, str2, d10.q(), d10.b(), c10, new com.liveperson.api.response.model.h(new JSONArray(z3Var.f())));
                        } catch (JSONException e11) {
                            u7.c.f17176a.e("Messaging", r7.a.ERR_0000006D, "Failed to parse JSON", e11);
                            sVar = new s(this, str2, d10.q(), d10.b(), c10);
                        }
                    }
                    sVar.execute();
                    return;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(s9.f0 f0Var, String str, String str2, com.liveperson.api.response.model.h hVar) {
        if (f0Var == null || TextUtils.isEmpty(f0Var.c())) {
            u7.c.f17176a.i("Messaging", "cannot send empty message");
        } else {
            new k0(this, str, str2, f0Var, hVar).execute();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(String str, String str2, s9.f0 f0Var, String str3, String str4, String str5, String str6, String str7) {
        new n0(this, str, str2, f0Var, str3, str4, str5, str6, str7).execute();
    }

    private void n() {
        o.c().h(new b(this));
    }

    /* access modifiers changed from: private */
    public void r0(h9.a aVar) {
        this.f28010a.F(new c(aVar));
        this.f28020k.e();
        this.f28012c.Y2();
        this.f28014e.I1();
        this.f28013d.M1();
    }

    private void s(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && rb.e.a("5.18.0", str)) {
            u7.c.f17176a.a("Messaging", "Encryption cleanup...");
            com.liveperson.infra.i.instance.getDBEncryptionService().d();
            this.f28015f.S(str2);
            d4.m(str2, (String) null);
        }
    }

    private void x0(ua.g gVar, String str, String str2, String str3, String str4, long j10, long j11) {
        String str5 = str;
        String str6 = str3;
        Context applicationContext = com.liveperson.infra.i.instance.getApplicationContext();
        if (!this.f28018i) {
            u7.c.f17176a.a("Messaging", "reSendImageMessage: re-uploading photo without a service");
            this.f28023n.b0(gVar, str, str2, str4, str3, j10, j11, new g(str, str6));
            return;
        }
        u7.c.f17176a.a("Messaging", "reSendImageMessage: re-uploading photo using a service");
        Intent intent = new Intent(applicationContext, BackgroundActionsService.class);
        intent.putExtra("extra_action_type", 3);
        intent.putExtra("extra_file_type", gVar.ordinal());
        intent.putExtra("service_extra_brand_id", str);
        String str7 = str2;
        intent.putExtra("service_extra_target_id", str2);
        intent.putExtra("service_extra_message", str4);
        intent.putExtra("service_extra_event_id", str6);
        intent.putExtra("extra_original_message_time", j10);
        intent.putExtra("service_extra_file_row_id", j11);
        applicationContext.startService(intent);
    }

    private void z0() {
        wb.b bVar = wb.b.f28574a;
        xb.a c10 = bVar.b().c();
        ArrayList<bc.c> arrayList = new ArrayList<>();
        if (c10 != null) {
            arrayList = c10.i();
        }
        bVar.a(com.liveperson.infra.i.instance.getApplicationContext(), arrayList, new dc.b(), (k7.a) null, new k());
    }

    public Context A() {
        return com.liveperson.infra.i.instance.getApplicationContext();
    }

    public void A0() {
        com.liveperson.infra.d dVar = this.f28029t;
        if (dVar != null && dVar.a() != null) {
            z0();
        }
    }

    public w B() {
        return this.f28030u;
    }

    public void B0(String str, String str2, String str3, q qVar, k7.a aVar, com.liveperson.infra.g<Void, Exception> gVar) {
        new ab.g(this, str, str2, str3, qVar, aVar, gVar).execute();
    }

    public boolean C(String str) {
        return w7.b.e().d("KEY_DID_CLEAR_HISTORY", str, false);
    }

    public void C0(String str) {
        w7.b.e().j("KEY_DID_CLEAR_HISTORY", str);
    }

    public void D0(String str) {
        u7.c.f17176a.a("Messaging", "removeMultipleOlderFiles without service");
        this.f28023n.e0(str, this.f28031v, ua.f.b());
        this.f28023n.e0(str, this.f28032w, ua.f.c());
        this.f28023n.e0(str, this.f28033x, ua.f.a());
    }

    public com.liveperson.infra.d E() {
        return this.f28029t;
    }

    public int F0(String str, String str2, long j10, z3.c cVar, boolean z10) {
        if (a0(str2) && !"TEMP_DIALOG".equals(str2)) {
            u7.c.f17176a.i("Messaging", "Resend message- conversation does not exists or closed.");
            return x7.g.f18890l;
        } else if (!z3.c.isConsumerMaskedMessage(cVar) || z10) {
            mb.i iVar = this.B;
            if (iVar != null && iVar.e() && !iVar.c() && !z10) {
                return -1;
            }
            this.f28012c.A1(str).g(new f0(this, str2, cVar, str, j10)).c();
            return -1;
        } else {
            u7.c.f17176a.i("Messaging", "Resend message- message is masked, resend is not available.");
            return x7.g.lp_resend_failed_masked_message;
        }
    }

    public s7.b G() {
        return com.liveperson.infra.i.instance.getEventManagerService();
    }

    public int G0(String str, String str2, z3.c cVar, boolean z10) {
        return F0(str, str2, -1, cVar, z10);
    }

    public com.liveperson.messaging.background.d H() {
        return this.f28023n;
    }

    public void H0() {
        com.liveperson.infra.i.instance.resetDBEncryptionService();
    }

    public Notification.Builder I() {
        return this.f28026q;
    }

    public void I0() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_typing", false);
        a0.b("agent_typing", bundle);
        u7.c.f17176a.a("Messaging", "Sent broadcast non-typing after closing dialog successfully");
    }

    public Notification.Builder J() {
        return this.f28025p;
    }

    public void J0(String str, String str2, int i10, int i11) {
        new x(this.f28011b.g(str), str2, i10, i11).execute();
    }

    public PendingIntent K() {
        return this.f28024o;
    }

    public void K0(String str, String str2, String str3, int i10, f7.e eVar, com.liveperson.api.response.model.h hVar) {
        new za.e(this.f28011b.g(str), str, str2, str3, i10, eVar, hVar).execute();
    }

    public String L() {
        u7.c.f17176a.a("Messaging", "getInProgressUploadMessageRowIdsString: direct call (no service)");
        return this.f28023n.O();
    }

    public void L0(ua.g gVar, String str, String str2, String str3, String str4, boolean z10) {
        Context applicationContext = com.liveperson.infra.i.instance.getApplicationContext();
        if (this.f28018i) {
            u7.c.f17176a.a("Messaging", "startUploadPhoto: uploading photo using a service");
            Intent intent = new Intent(applicationContext, BackgroundActionsService.class);
            intent.putExtra("extra_action_type", 1);
            intent.putExtra("extra_file_type", gVar.ordinal());
            String str5 = str;
            intent.putExtra("service_extra_brand_id", str);
            String str6 = str2;
            intent.putExtra("service_extra_target_id", str2);
            intent.putExtra("service_extra_file_uri", str3);
            intent.putExtra("service_extra_file_caption", str4);
            intent.putExtra("service_extra_image_from_camera", z10);
            applicationContext.startService(intent);
            return;
        }
        u7.c.f17176a.a("Messaging", "startUploadPhoto: uploading photo without a service");
        this.f28023n.r0(gVar, str, str2, str3, str4, z10, new h());
    }

    public s9.f0 M(String str, String str2) {
        g0 N = N(str);
        if (N == null) {
            return new s9.f0(str2, str2, false, (String) null);
        }
        return N.c(str2, true);
    }

    public void M0(String str) {
        N0(str, (String) null);
    }

    /* access modifiers changed from: package-private */
    public g0 N(String str) {
        if (this.f28022m == null) {
            gb.c c10 = this.f28011b.c(str);
            if (c10 == null) {
                u7.c cVar = u7.c.f17176a;
                cVar.i("Messaging", "Missing account for a consumer. SDK may not be initialized for brandId: " + str);
                return null;
            }
            this.f28022m = new g0(c10.i(), this.f28035z, this.f28034y);
        }
        return this.f28022m;
    }

    public f0 O() {
        return this.f28028s;
    }

    public void O0(String str, String str2, String str3, @Nullable com.liveperson.api.response.model.h hVar) {
        o7.g.b(new e0(this, N(str2).c(str3, true), str, str2, hVar));
    }

    public mb.i P() {
        return this.B;
    }

    public void P0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        String str9 = str3;
        o7.g.b(new g0(this, str, str2, N(str2).c(str3, true), str4, str5, str6, str7, str8));
    }

    public String Q(String str) {
        return this.f28015f.T(str);
    }

    public void Q0(String str) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("Messaging", "serviceStarted: brandId = " + str);
        this.f28010a.z(str);
    }

    @Nullable
    public sb.c R() {
        return this.A;
    }

    public void R0(String str) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("Messaging", "serviceStopped: brandId = " + str);
        this.f28010a.A(str);
    }

    public String S(String str) {
        String i10 = w7.b.e().i("KEY_WELCOME_MESSAGE_METADATA", str, (String) null);
        if (i10 != null) {
            return n7.e.a(m.VERSION_1, i10);
        }
        return null;
    }

    public void S0(z6.a aVar) {
        this.f28021l.o0(aVar);
    }

    public void T(Context context, o0 o0Var, i9.c cVar) {
        com.liveperson.infra.i.instance.init(context, o0Var, new f(cVar, context, o0Var));
    }

    public void T0(String str, boolean z10) {
        w7.b.e().k("KEY_DID_CLEAR_HISTORY", str, z10);
    }

    public void U(Context context, String str, String str2) {
        com.liveperson.infra.i.instance.initAnalyticsService(context, str, str2);
    }

    public void U0(com.liveperson.infra.d dVar) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("Messaging", "Setting conversation view params : " + dVar);
        this.f28029t = dVar;
    }

    public void V0(boolean z10) {
        this.f28017h = z10;
    }

    public void W(Context context) {
        this.f28035z = context.getString(v.lp_system_message_real_time_masked);
        this.f28034y = context.getString(v.lp_system_message_client_only_masked);
        this.f28022m = null;
    }

    public void W0(String str, String str2) {
        String str3;
        if (str != null) {
            str3 = n7.e.b(m.VERSION_1, str);
        } else {
            str3 = null;
        }
        w7.b.e().n("KEY_WELCOME_MESSAGE_METADATA", str2, str3);
    }

    public boolean X0() {
        return w7.b.e().d("site_settings_thumbnail_blur_enabled_preference_key", "appLevelPreferences", false);
    }

    public void Y0(String str, String str2, r rVar, com.liveperson.infra.g<Void, Exception> gVar, boolean z10) {
        new ab.k(this, str, str2, rVar, gVar, z10).execute();
    }

    public boolean Z(String str) {
        b0 b0Var = this.f28013d;
        if (b0Var == null) {
            u7.c.f17176a.i("Messaging", "amsConversations is null when checking conversation state. Return true by default.");
            return true;
        }
        e3 F0 = b0Var.F0(str);
        if (F0 == null || F0.i() == f7.c.CLOSE) {
            return true;
        }
        return false;
    }

    public void Z0(String str, String str2) {
        new ab.k(this, str, str2).execute();
    }

    public a a(String str, String str2, p8.b bVar) {
        a D2 = D(str, str2);
        if (D2 != null) {
            return D2;
        }
        new za.b(this.f28014e, this.f28011b.g(str2), bVar).execute();
        return null;
    }

    public boolean a0(String str) {
        Object obj;
        o3 f10 = this.f28014e.f(str);
        if (f10 != null && f10.o() != f7.f.CLOSE) {
            return false;
        }
        u7.c cVar = u7.c.f17176a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("isDialogClosed - dialog (dialogId = ");
        sb2.append(str);
        sb2.append(") does not exists or closed. (dialog = ");
        if (f10 == null) {
            obj = "null";
        } else {
            obj = f10.o();
        }
        sb2.append(obj);
        sb2.append(")");
        cVar.a("Messaging", sb2.toString());
        return true;
    }

    public boolean b(String str) {
        return this.f28010a.o(str);
    }

    public boolean b0() {
        return this.f28027r;
    }

    public void b1(String str, String str2, z3.c cVar, z3.b bVar) {
        v3 b10 = this.f28012c.f25830e.b(str);
        if (b10 == null) {
            u7.c.f17176a.i("Messaging", "pci update message- form does not exists or closed.");
            return;
        }
        o3 f10 = this.f28014e.f(str2);
        if (f10 == null || f10.o() == f7.f.CLOSE) {
            u7.c.f17176a.i("Messaging", "pci update message- dialog does not exists or closed.");
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(b10.c());
        u7.c cVar2 = u7.c.f17176a;
        cVar2.i("Messaging", "pci update message- with eventID " + b10.c() + " to state: " + bVar);
        this.f28012c.q3(arrayList, bVar);
    }

    public boolean c0() {
        return com.liveperson.infra.i.instance.isInitialized();
    }

    public boolean d0() {
        return this.f28017h;
    }

    public void n0(String str, String str2, String str3) {
        this.f28010a.d(str);
        this.f28012c.Y2();
        this.f28014e.I1();
        this.f28014e.p0();
        this.f28013d.M1();
        this.f28013d.o0();
        this.f28015f.R();
        d4.a(str);
        w7.b.e().j("KEY_TYPED_TEXT", str);
        Z0(str, str2);
        this.f28012c.L2(str);
        com.liveperson.infra.i.instance.liteLogout();
        this.f28015f.k0(str, str3);
    }

    public boolean o() {
        if (F(this.f28014e.u()) == null) {
            return true;
        }
        return false;
    }

    public void o0(Context context, o0 o0Var, boolean z10, r rVar, i9.d dVar) {
        com.liveperson.infra.i.instance.logout(context, o0Var, new d(context, o0Var, dVar, z10, rVar));
    }

    public void p() {
        this.f28013d.o0();
        this.f28014e.p0();
        this.f28012c.e1();
        this.f28015f.R();
        this.f28011b.b();
        this.f28010a.c();
        this.f28019j.a();
        p.d(com.liveperson.infra.i.instance.getApplicationContext().getFilesDir());
        sb.c cVar = this.A;
        if (cVar != null) {
            cVar.c();
            this.A.b();
            this.A = null;
        }
        this.f28022m = null;
    }

    public a p0(String str, String str2) {
        a D2 = D(str, str2);
        if (D2 != null) {
            return D2;
        }
        a F = F(this.f28014e.u());
        if (F != null) {
            return F;
        }
        new za.c(this.f28013d, str, this.f28011b.g(str2), f7.h.NORMAL).execute();
        return null;
    }

    public void q(String str) {
        u7.c.f17176a.a("Messaging", "clearAllConversationData");
        this.f28012c.f1(str).g(new d0(this, str)).c();
    }

    public a q0(String str, String str2) {
        a D2 = D(str, str2);
        if (D2 != null) {
            return D2;
        }
        a F = F(this.f28014e.u());
        if (F != null) {
            return F;
        }
        new za.c(this.f28013d, str, this.f28011b.g(str2), f7.h.URGENT).execute();
        return null;
    }

    public boolean r(String str) {
        if (this.f28013d.O0(str)) {
            u7.c.f17176a.p("Messaging", "clearHistory: There is an open conversation. Cannot clear history");
            return false;
        }
        n0.b().a().T0(str, true);
        this.f28012c.g1(str).g(new a0()).c();
        this.f28014e.r0(str).g(new b0()).c();
        this.f28013d.q0(str).g(new c0()).c();
        return true;
    }

    public void s0(String str, long j10) {
        n0.b().a().B().o().d();
        try {
            ab.f.f19013c.a();
            com.liveperson.infra.i.instance.getAnalyticsService().m(true);
            c9.d.f17408a.b(str);
            if (!this.f28011b.p(str)) {
                this.f28012c.M2().c();
            }
        } catch (Exception e10) {
            u7.c.f17176a.e("Messaging", r7.a.ERR_0000006C, "moveToBackground: Failed to clear acknowledged conversations", e10);
        }
        this.f28010a.s(str, j10);
    }

    public a t(String str) {
        boolean z10;
        a D2 = D(str, str);
        if (D2 != null) {
            return D2;
        }
        o3 u10 = this.f28014e.u();
        if (u10 == null || !u10.v()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 || !z0.M0()) {
            new za.w(this.f28013d, str, this.f28011b.g(str)).execute();
            return null;
        }
        za.d dVar = new za.d(this.f28014e, u10.g(), this.f28011b.g(str));
        dVar.a(new a(dVar, str));
        dVar.execute();
        return null;
    }

    public void t0(String str, k7.a aVar, @Nullable com.liveperson.infra.d dVar) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("Messaging", "moveToForeground: brandId = " + str);
        V(str, aVar, dVar);
        this.f28010a.t(str);
        if (Z(str) && aVar.c() == k7.b.AUTH) {
            new n3(n0.b().a()).F(str);
        }
    }

    public void u(String str, String str2, com.liveperson.infra.g<Integer, Exception> gVar) {
        za.d dVar = new za.d(this.f28014e, str2, this.f28011b.g(str));
        dVar.a(new b(dVar, gVar, str2));
        dVar.execute();
    }

    public void u0(a4 a4Var, boolean z10) {
        if (com.liveperson.infra.i.instance.getApplicationContext() != null) {
            if (m7.b.b(x7.a.send_agent_profile_updates_when_conversation_closed) || z10) {
                gb.b bVar = null;
                if (a4Var != null) {
                    bVar = new gb.b();
                    bVar.f25461a = a4Var.d();
                    bVar.f25462b = a4Var.f();
                    bVar.f25463c = a4Var.a();
                    bVar.f25464d = a4Var.c();
                    bVar.f25465e = a4Var.h();
                    bVar.f25466f = a4Var.i();
                }
                this.f28021l.c(bVar);
            }
        }
    }

    public void v(String str, k7.a aVar, @Nullable com.liveperson.infra.d dVar) {
        w(str, aVar, dVar, false);
    }

    public void v0(String str) {
        w7.a consumerManager = com.liveperson.infra.i.instance.getConsumerManager();
        if (consumerManager != null) {
            consumerManager.p();
        } else {
            u7.c.f17176a.p("Messaging", "onConversationDestroyed: Consumer manager is not initialized");
        }
    }

    public void w(String str, k7.a aVar, @Nullable com.liveperson.infra.d dVar, boolean z10) {
        V(str, aVar, dVar);
        u7.c cVar = u7.c.f17176a;
        cVar.a("Messaging", "Connecting to brand " + str);
        this.f28010a.f(str, z10);
    }

    public void w0(String str) {
        this.f28010a.e(str);
    }

    public void x(ua.g gVar, String str, String str2, String str3, long j10, long j11, String str4) {
        Context applicationContext = com.liveperson.infra.i.instance.getApplicationContext();
        if (this.f28018i) {
            u7.c.f17176a.a("Messaging", "startUploadPhoto: uploading photo using a service");
            Intent intent = new Intent(applicationContext, BackgroundActionsService.class);
            intent.putExtra("extra_action_type", 2);
            intent.putExtra("extra_file_type", gVar.ordinal());
            intent.putExtra("service_extra_brand_id", str);
            intent.putExtra("service_extra_target_id", str2);
            intent.putExtra("service_extra_file_uri", str3);
            intent.putExtra("service_extra_file_row_id", j11);
            intent.putExtra("service_extra_message_row_id", j10);
            intent.putExtra("extra_conversation_id", str4);
            applicationContext.startService(intent);
            return;
        }
        this.f28023n.M(gVar, str, str2, str3, j10, j11, str4, new i());
    }

    public void y(String str, String str2, String str3) {
        o3 u10 = this.f28014e.u();
        if (u10 == null) {
            u7.c.f17176a.d("Messaging", r7.a.ERR_0000006E, "Failed to generate upload token, there's no active dialog!");
            n0.b().a().f28012c.f25830e.b(str3).l(v3.a.ERROR);
            n0.b().a().f28012c.T2(n0.b().a().f28012c.f25830e.b(str3), f7.e.ERROR);
            return;
        }
        new za.f0(this.f28011b.g(str2), str, u10.g(), str3, new j(str3)).execute();
    }

    public void y0(String str, k7.a aVar) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("Messaging", "reconnect: set a new authentication key for brand with lpAuthenticationParams of type " + aVar.c());
        w(str, aVar, (com.liveperson.infra.d) null, false);
    }

    public String z() {
        return this.D;
    }
}
