package gb;

import ab.i;
import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Patterns;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c7.a;
import com.google.android.gms.tagmanager.DataLayer;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.liveperson.api.response.model.j;
import com.liveperson.api.response.model.l;
import com.liveperson.api.response.model.m;
import com.liveperson.infra.n;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import gb.z3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import mb.d;
import o7.e;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s9.m;
import s9.r;
import s9.v0;
import s9.z;
import sa.j0;
import sa.n0;

public class r2 extends o7.a implements v2 {

    /* renamed from: b  reason: collision with root package name */
    private boolean f25827b = false;

    /* renamed from: c  reason: collision with root package name */
    private Map<String, a4> f25828c = new HashMap();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final j0 f25829d;

    /* renamed from: e  reason: collision with root package name */
    public final w3 f25830e;

    /* renamed from: f  reason: collision with root package name */
    private f f25831f = null;

    /* renamed from: g  reason: collision with root package name */
    private f f25832g = new b4();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public d4 f25833h = null;

    /* renamed from: i  reason: collision with root package name */
    private volatile boolean f25834i = false;

    /* renamed from: j  reason: collision with root package name */
    private volatile boolean f25835j = false;

    /* renamed from: k  reason: collision with root package name */
    private AtomicLong f25836k = new AtomicLong(Long.MAX_VALUE);

    /* renamed from: l  reason: collision with root package name */
    private final Object f25837l = new Object();
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final nb.d f25838m;

    /* renamed from: n  reason: collision with root package name */
    public final hb.a f25839n;

    class a implements d.b {
        a() {
        }

        public void a(long j10, long j11) {
            r2.this.E1().a(j10, j11);
        }

        public void b(@NonNull String str) {
            r2.this.E1().b(str);
        }
    }

    class b implements ib.f {
        b() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d(String str, z3 z3Var) {
            if (z3Var != null) {
                u7.c cVar = u7.c.f17176a;
                cVar.i("AmsMessages", "onPublishMessageTimeout: \ngetMessageByEventId = " + str + "\nmessage: = " + z3Var.e() + "\nstate = " + z3Var.s());
                if (z3Var.s() != z3.b.RECEIVED && z3Var.s() != z3.b.READ) {
                    r2.this.V2(z3Var);
                    r2.this.n3(str, z3.b.ERROR);
                    cVar.d("AmsMessages", r7.a.ERR_00000077, "on update message timeout");
                    return;
                }
                return;
            }
            r2.this.n3(str, z3.b.ERROR);
            u7.c.f17176a.d("AmsMessages", r7.a.ERR_00000077, "on update message timeout");
        }

        public void a(String str) {
            r2.this.f25829d.w0(str);
            u7.c.f17176a.d("AmsMessages", r7.a.ERR_00000076, "on message timeout received");
        }

        public void b(String str, String str2, String str3) {
            r2.this.A1(str2).g(new s2(this, str2)).c();
        }
    }

    class c implements e.b<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList f25842a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long f25843b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f25844c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f25845d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f25846e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f25847f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ boolean f25848g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ o3 f25849h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ boolean f25850i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ String f25851j;

        c(ArrayList arrayList, long j10, String str, String str2, String str3, String str4, boolean z10, o3 o3Var, boolean z11, String str5) {
            this.f25842a = arrayList;
            this.f25843b = j10;
            this.f25844c = str;
            this.f25845d = str2;
            this.f25846e = str3;
            this.f25847f = str4;
            this.f25848g = z10;
            this.f25849h = o3Var;
            this.f25850i = z11;
            this.f25851j = str5;
        }

        private void d(c7.a aVar, z3 z3Var, String str, ArrayList<q7.c> arrayList) {
            if (aVar.c() == a.C0250a.FORM_INVITATION) {
                c7.c cVar = (c7.c) aVar;
                u7.c cVar2 = u7.c.f17176a;
                cVar2.a("AmsMessages", "onResult: new form obj to DB getMessage " + cVar2.m(cVar.getMessage()));
                String str2 = str;
                r2.this.f25829d.f28012c.f25830e.a(cVar.f(), new v3(z3Var.b(), this.f25851j, cVar.f(), cVar.d(), cVar.e(), r2.this.f25829d.f28011b.l(str2), str2, z3Var.h(), z3Var.c()));
            }
            if (aVar.c() == a.C0250a.FORM_SUBMISSION) {
                c7.d dVar = (c7.d) aVar;
                v3 b10 = r2.this.f25829d.f28012c.f25830e.b(dVar.d());
                if (b10 != null) {
                    r2.this.f25829d.f28012c.f25830e.c(dVar.d(), dVar.f());
                    u7.c.f17176a.a("AmsMessages", "Updating message: This message need to be update with message: ");
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("status", Integer.valueOf(r2.this.K1(f7.e.SUBMITTED).ordinal()));
                    arrayList.add(new q7.d(contentValues, "eventId=?", new String[]{String.valueOf(b10.c())}));
                }
            }
        }

        private void e(c7.a aVar, q7.c cVar, String str) {
            if (aVar.c() == a.C0250a.FILE) {
                cVar.d(new u2(this, cVar, str, aVar, this.f25846e));
            }
        }

        private z3 f(ArrayList<q7.c> arrayList, ArrayList<x3> arrayList2, z3.b bVar, z3.c cVar, e7.a aVar, c7.a aVar2, com.liveperson.api.response.model.c cVar2, String str) {
            int i10;
            boolean z10;
            e7.a aVar3 = aVar;
            if ("Proactive".equalsIgnoreCase(str)) {
                i10 = -5;
            } else {
                i10 = -4;
            }
            o3 u10 = r2.this.f25829d.f28014e.u();
            long j10 = (aVar3.f18394c + this.f25843b) - 2;
            String str2 = aVar3.f18396e + "-wm";
            u7.c cVar3 = u7.c.f17176a;
            cVar3.a("AmsMessages", "addWelcomeMessageToDB: " + cVar3.m(aVar2.a()) + " made-up eventId: " + str2);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("(");
            sb2.append("dialogId");
            sb2.append(" = ? AND ");
            sb2.append("serverSequence");
            sb2.append(" = ? )");
            z3 h10 = h(aVar2.a(), bVar, cVar, aVar, str2, cVar2.getText());
            h10.p(i10);
            h10.q(r2.this.N1(aVar3.f18396e, j10));
            ContentValues I0 = r2.this.s1(h10);
            ContentValues J0 = r2.this.y3(I0, h10);
            if (u10 == null || !TextUtils.equals(u10.g(), h10.b())) {
                z10 = false;
            } else {
                sb2.append(" OR ");
                sb2.append("eventId");
                sb2.append(" = ");
                sb2.append("\"");
                sb2.append("KEY_WELCOME_DIALOG_ID-wm");
                sb2.append("\"");
                I0.put("eventId", str2);
                z10 = true;
            }
            arrayList.add(new q7.a(J0, I0, sb2.toString(), new String[]{this.f25844c, String.valueOf(i10)}));
            x3 x3Var = new x3(h10, (String) null, (u3) null);
            if (z10) {
                if (r2.this.j1(h10.i())) {
                    r2.this.E1().g(u10.g(), x3Var);
                } else {
                    r2.this.E1().n(x3Var);
                }
            }
            arrayList2.add(x3Var);
            return h10;
        }

        private z3.c g(z3.c cVar, String str) {
            if (z.a(str) && cVar == z3.c.AGENT) {
                return z3.c.AGENT_MARKDOWN_HYPERLINK;
            }
            if (k(str).length <= 0) {
                return cVar;
            }
            if (cVar == z3.c.CONSUMER) {
                return z3.c.CONSUMER_URL;
            }
            if (cVar == z3.c.CONSUMER_MASKED) {
                return z3.c.CONSUMER_URL_MASKED;
            }
            if (cVar == z3.c.AGENT) {
                return z3.c.AGENT_URL;
            }
            return cVar;
        }

        @NonNull
        private z3 h(String str, z3.b bVar, z3.c cVar, e7.a aVar, String str2, String str3) {
            String str4 = str;
            e7.a aVar2 = aVar;
            z3 z3Var = new z3(aVar2.f18393b, str, aVar2.f18394c + this.f25843b, this.f25844c, str2, q(cVar, str4), bVar, aVar2.f18392a, str3, m.NONE);
            u7.c cVar2 = u7.c.f17176a;
            cVar2.a("AmsMessages", "creating message '" + cVar2.m(str4) + "', seq: " + aVar2.f18392a + ", at time: " + aVar2.f18394c + ", dialogId: " + this.f25844c + ", clock diff: " + this.f25843b + " = " + (aVar2.f18394c + this.f25843b));
            return z3Var;
        }

        @NonNull
        private z3 i(ArrayList<q7.c> arrayList, ArrayList<x3> arrayList2, z3.b bVar, z3.c cVar, e7.a aVar, c7.a aVar2, com.liveperson.api.response.model.c cVar2) {
            z3 z3Var;
            String str;
            ArrayList<q7.c> arrayList3 = arrayList;
            e7.a aVar3 = aVar;
            c7.a aVar4 = aVar2;
            String str2 = aVar3.f18397f;
            if (TextUtils.isEmpty(str2)) {
                String a10 = v0.a();
                u7.c cVar3 = u7.c.f17176a;
                cVar3.a("AmsMessages", "no event id for message: " + cVar3.m(aVar2.a()) + " creating event id: " + a10);
                z3Var = h(aVar2.a(), bVar, cVar, aVar, a10, cVar2.getText());
                ContentValues I0 = r2.this.s1(z3Var);
                q7.a aVar5 = new q7.a(r2.this.y3(I0, z3Var), I0, "dialogId" + " = ? AND " + "serverSequence" + " = ?", new String[]{this.f25844c, String.valueOf(aVar3.f18392a)});
                e(aVar4, aVar5, z3Var.c());
                d(aVar4, z3Var, this.f25847f, arrayList3);
                arrayList3.add(aVar5);
            } else {
                z3Var = h(aVar2.a(), bVar, cVar, aVar, str2, cVar2.getText());
                Cursor i10 = r2.this.K().i((String[]) null, "eventId = ?", new String[]{z3Var.c()}, (String) null, (String) null, (String) null);
                if (i10 == null || i10.getCount() <= 0) {
                    q7.b bVar2 = new q7.b(r2.this.r1(z3Var));
                    e(aVar4, bVar2, z3Var.c());
                    d(aVar4, z3Var, this.f25846e, arrayList3);
                    arrayList3.add(bVar2);
                } else {
                    r2 r2Var = r2.this;
                    ContentValues P0 = r2Var.t1(z3Var, i10, r2Var.f25838m.h(this.f25847f, z3Var.c()));
                    if (P0.size() > 0) {
                        u7.c cVar4 = u7.c.f17176a;
                        cVar4.a("AmsMessages", "Updating message: This message need to be update with message: " + cVar4.m(z3Var));
                        q7.d dVar = new q7.d(P0, "eventId=?", new String[]{String.valueOf(z3Var.c())});
                        e(aVar4, dVar, z3Var.c());
                        d(aVar4, z3Var, this.f25847f, arrayList3);
                        arrayList3.add(dVar);
                    } else {
                        u7.c cVar5 = u7.c.f17176a;
                        cVar5.a("AmsMessages", "Updating message: Skip updating this message since its already exist" + cVar5.m(z3Var));
                        if (z3Var.h() == 0) {
                            r2.this.w3(this.f25844c, -5, 0);
                        }
                    }
                }
            }
            a4 R0 = r2.this.P1(z3Var.g());
            if (R0 != null) {
                str = R0.a();
            } else {
                str = null;
            }
            arrayList2.add(new x3(z3Var, str, (u3) null));
            return z3Var;
        }

        private void j(List<q7.c> list) {
            for (q7.c b10 : list) {
                n7.g.b(b10);
            }
        }

        private boolean l(JSONObject jSONObject) {
            if (jSONObject == null) {
                return false;
            }
            String optString = jSONObject.optString(SessionDescription.ATTR_TYPE);
            if ("WelcomeMessage".equalsIgnoreCase(optString) || "Proactive".equalsIgnoreCase(optString)) {
                return true;
            }
            return false;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void m(q7.c cVar, String str, c7.a aVar, String str2, long j10) {
            cVar.a().getAsString("eventId");
            n7.e.a(m.fromInt(cVar.a().getAsInteger("encryptVer").intValue()), cVar.a().getAsString("text"));
            if (j10 == -1) {
                u7.c cVar2 = u7.c.f17176a;
                cVar2.a("AmsMessages", "onInsertComplete" + ": message was updated on DB (and not inserted). No need to add the file to DB");
                return;
            }
            r2.this.Z0(j10, str, "onInsertComplete", (c7.b) aVar, str2);
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ int n(h hVar, h hVar2) {
            return -Integer.compare(hVar.d().ordinal(), hVar2.d().ordinal());
        }

        private void o(@NonNull e7.a aVar, @NonNull ArrayList<q7.c> arrayList, @NonNull ArrayList<x3> arrayList2) {
            com.liveperson.api.response.model.c cVar;
            c7.g gVar;
            e7.a aVar2 = aVar;
            if (!r2.this.U1(aVar2.f18396e)) {
                int i10 = 0;
                while (i10 < aVar2.f18399h.length()) {
                    try {
                        JSONObject jSONObject = aVar2.f18399h.getJSONObject(i10);
                        if (l(jSONObject)) {
                            String optString = jSONObject.optString(SessionDescription.ATTR_TYPE);
                            JSONObject optJSONObject = jSONObject.optJSONObject(DataLayer.EVENT_KEY);
                            if (optJSONObject != null) {
                                c7.h hVar = null;
                                String optString2 = optJSONObject.optString(SessionDescription.ATTR_TYPE);
                                u7.c cVar2 = u7.c.f17176a;
                                cVar2.a("AmsMessages", "eventType: " + optString2);
                                com.liveperson.api.response.model.c cVar3 = com.liveperson.api.response.model.c.text_plain;
                                z3.b bVar = z3.b.RECEIVED;
                                z3.c cVar4 = z3.c.BRAND;
                                if ("RichContentEvent".equalsIgnoreCase(optString2)) {
                                    com.liveperson.api.response.model.c cVar5 = com.liveperson.api.response.model.c.text_structured_content;
                                    cVar = cVar5;
                                    cVar4 = z3.c.AGENT_STRUCTURED_CONTENT;
                                    gVar = new c7.g(optJSONObject.optString("content"));
                                } else {
                                    if ("ContentEvent".equalsIgnoreCase(optString2)) {
                                        hVar = new c7.h(optJSONObject.optString(WebComponentsConstants.StarsWebConstants.MESSAGE));
                                    }
                                    gVar = hVar;
                                    cVar = cVar3;
                                }
                                if (gVar != null) {
                                    f(arrayList, arrayList2, bVar, cVar4, aVar, gVar, cVar, optString);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        i10++;
                    } catch (JSONException e10) {
                        u7.c.f17176a.e("AmsMessages", r7.a.ERR_0000016B, "Failed to parse metadata of welcome message", e10);
                    }
                }
                return;
            }
            arrayList.add(r2.this.x3(aVar2.f18396e, (aVar2.f18394c + this.f25843b) - 2));
        }

        private z3.c q(z3.c cVar, String str) {
            if (cVar == z3.c.CONSUMER || cVar == z3.c.CONSUMER_MASKED || cVar == z3.c.AGENT) {
                return g(cVar, str);
            }
            return cVar;
        }

        public String[] k(String str) {
            ArrayList arrayList = new ArrayList();
            String[] split = str.split("\\s+");
            for (String str2 : split) {
                if (t9.a.f28333h.matcher(str2).matches() || Patterns.EMAIL_ADDRESS.matcher(str2).matches()) {
                    arrayList.add(str2);
                }
            }
            return (String[]) arrayList.toArray(new String[arrayList.size()]);
        }

        /* renamed from: p */
        public Void a() {
            int i10;
            ArrayList arrayList;
            ArrayList arrayList2;
            int i11;
            HashSet hashSet;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            int i17;
            int i18;
            int i19;
            HashSet hashSet2;
            ArrayList arrayList3;
            z3.b bVar;
            z3.c cVar;
            l lVar;
            ArrayList arrayList4;
            HashSet hashSet3;
            z3.b bVar2;
            int i20;
            int i21;
            int[] iArr;
            HashSet hashSet4;
            int i22;
            int i23;
            if (this.f25842a == null) {
                return null;
            }
            u7.c.f17176a.a("AmsMessages", "Start addMultipleMessages. num of commands = " + this.f25842a.size());
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList(this.f25842a.size());
            HashSet hashSet5 = new HashSet();
            int i24 = -1;
            int i25 = -1;
            int i26 = -1;
            int i27 = -1;
            int i28 = -1;
            int i29 = 0;
            while (i29 < this.f25842a.size()) {
                e7.a aVar = (e7.a) this.f25842a.get(i29);
                j jVar = aVar.f18395d;
                if (jVar == null) {
                    u7.c.f17176a.d("AmsMessages", r7.a.ERR_00000078, "received message with empty event! continuing to next message.. ");
                } else {
                    int i30 = e.f25860c[jVar.f18032a.ordinal()];
                    if (i30 != 1) {
                        if (i30 == 2) {
                            arrayList4 = arrayList5;
                            i12 = i24;
                            i14 = i28;
                            int i31 = i29;
                            hashSet3 = hashSet5;
                            c7.a aVar2 = aVar.f18395d.f18034c;
                            c7.a aVar3 = aVar2 != null ? aVar2 : null;
                            if (aVar3 == null || (aVar3.c() == a.C0250a.TEXT && TextUtils.isEmpty(aVar3.a()))) {
                                i15 = i25;
                                i16 = i26;
                                i17 = i27;
                                i13 = i31;
                                u7.c.f17176a.d("AmsMessages", r7.a.ERR_0000007A, "Text message received in query messages is empty :| shouldn't happen! dialogId = " + this.f25844c + " , sequence = " + aVar.f18392a);
                                hashSet2 = hashSet3;
                                arrayList2 = arrayList4;
                            } else {
                                com.liveperson.api.response.model.c cVar2 = com.liveperson.api.response.model.c.text_structured_content;
                                z3.c cVar3 = z3.c.AGENT_STRUCTURED_CONTENT;
                                if (TextUtils.equals(this.f25845d, aVar.f18393b)) {
                                    bVar2 = z3.b.SENT;
                                } else {
                                    z3.b bVar3 = z3.b.RECEIVED;
                                    r2.this.f25829d.f28013d.z1(this.f25846e);
                                    r2.this.f25829d.f28014e.w1(this.f25846e);
                                    bVar2 = bVar3;
                                    i12 = aVar.f18392a;
                                }
                                e7.a aVar4 = aVar;
                                int i32 = i25;
                                z3.b bVar4 = bVar2;
                                int i33 = i26;
                                z3.c cVar4 = cVar3;
                                int i34 = i27;
                                i11 = i31;
                                r2.this.J1(this.f25847f, aVar4, i(arrayList7, arrayList4, bVar4, cVar4, aVar4, aVar3, cVar2).t(), this.f25844c);
                                i25 = i32 == -1 ? aVar4.f18392a : i32;
                                i28 = aVar4.f18392a;
                                i27 = i34;
                                i26 = i33;
                                i24 = i12;
                            }
                        } else if (i30 == 3) {
                            z3.b W0 = r2.this.K1(aVar.f18395d.f18036e);
                            int[] iArr2 = aVar.f18395d.f18037f;
                            if (W0 == null) {
                                u7.c cVar5 = u7.c.f17176a;
                                r7.a aVar5 = r7.a.ERR_0000007B;
                                arrayList4 = arrayList5;
                                StringBuilder sb2 = new StringBuilder();
                                i20 = i28;
                                sb2.append("messageState is null :| shouldn't happen! original status: ");
                                sb2.append(aVar.f18395d.f18036e);
                                sb2.append(", dialogId = ");
                                sb2.append(this.f25844c);
                                sb2.append(" , sequence = ");
                                sb2.append(Arrays.toString(iArr2));
                                cVar5.d("AmsMessages", aVar5, sb2.toString());
                            } else {
                                arrayList4 = arrayList5;
                                i20 = i28;
                                int i35 = i29 - 1;
                                e7.a aVar6 = i35 >= 0 ? (e7.a) this.f25842a.get(i35) : null;
                                if (aVar6 == null || !r2.S1(aVar6) || iArr2.length != 1 || iArr2[0] != aVar6.f18392a) {
                                    if (TextUtils.equals(this.f25845d, aVar.f18393b) || iArr2[0] != i24) {
                                        ArrayList arrayList8 = new ArrayList();
                                        if (iArr2 != null) {
                                            int length = iArr2.length;
                                            int i36 = 0;
                                            List list = null;
                                            while (i36 < length) {
                                                int i37 = iArr2[i36];
                                                int i38 = i24;
                                                if (!hashSet5.contains(Integer.valueOf(i37))) {
                                                    if (list == null) {
                                                        list = r2.this.v1(this.f25844c, iArr2);
                                                    }
                                                    u7.c cVar6 = u7.c.f17176a;
                                                    i23 = length;
                                                    i22 = i29;
                                                    StringBuilder sb3 = new StringBuilder();
                                                    hashSet4 = hashSet5;
                                                    sb3.append("DB SEQUENCE ");
                                                    sb3.append(list);
                                                    cVar6.p("AmsMessages", sb3.toString());
                                                    if (!list.contains(Integer.valueOf(i37))) {
                                                        arrayList8.add(Integer.valueOf(i37));
                                                    }
                                                } else {
                                                    i23 = length;
                                                    i22 = i29;
                                                    hashSet4 = hashSet5;
                                                }
                                                i36++;
                                                i24 = i38;
                                                length = i23;
                                                i29 = i22;
                                                hashSet5 = hashSet4;
                                            }
                                        }
                                        i12 = i24;
                                        int i39 = i29;
                                        hashSet3 = hashSet5;
                                        if (iArr2 == null || iArr2.length <= 0) {
                                            i14 = i20;
                                            i15 = i25;
                                            i16 = i26;
                                            i17 = i27;
                                            i13 = i39;
                                            hashSet2 = hashSet3;
                                            arrayList2 = arrayList4;
                                        } else {
                                            int length2 = iArr2.length;
                                            int i40 = iArr2[0];
                                            int i41 = iArr2[length2 - 1];
                                            if (i40 <= i41) {
                                                int i42 = i40;
                                                i40 = i41;
                                                i41 = i42;
                                            }
                                            if (W0 == z3.b.READ && i26 < i40 && arrayList8.contains(Integer.valueOf(i40))) {
                                                i21 = i41;
                                                i26 = i40;
                                            } else if (W0 != z3.b.RECEIVED || i27 >= i40 || !arrayList8.contains(Integer.valueOf(i40))) {
                                                int i43 = 0;
                                                while (i43 < length2) {
                                                    int i44 = length2 - i43;
                                                    if (i44 > 996) {
                                                        i44 = 996;
                                                    }
                                                    if (i44 == length2) {
                                                        iArr = iArr2;
                                                    } else {
                                                        int[] iArr3 = new int[997];
                                                        System.arraycopy(iArr2, i43, iArr3, 0, i44);
                                                        iArr = iArr3;
                                                    }
                                                    ContentValues contentValues = new ContentValues();
                                                    StringBuilder sb4 = new StringBuilder();
                                                    String[] strArr = new String[(i44 + 2)];
                                                    arrayList6.add(r2.this.o1(this.f25844c, iArr, W0, i44, contentValues, sb4, strArr, arrayList8));
                                                    arrayList7.add(new q7.d(contentValues, sb4.toString(), strArr));
                                                    i43 += 996;
                                                    length2 = length2;
                                                    i41 = i41;
                                                }
                                                i21 = i41;
                                            } else {
                                                i21 = i41;
                                                i27 = i40;
                                            }
                                            if (i25 == -1) {
                                                i25 = i21;
                                            }
                                            int i45 = i20;
                                            i28 = i45 < i40 ? i40 : i45;
                                            i24 = i12;
                                            i11 = i39;
                                        }
                                    } else {
                                        u7.c.f17176a.a("AmsMessages", "AcceptStatusEvent received from agent for agent message. we ignore this event. lastAgentMsgSequence = " + i24);
                                    }
                                }
                            }
                            i12 = i24;
                            i15 = i25;
                            i16 = i26;
                            i17 = i27;
                            i13 = i29;
                            hashSet2 = hashSet5;
                            arrayList2 = arrayList4;
                            i14 = i20;
                        }
                        hashSet = hashSet3;
                        arrayList2 = arrayList4;
                        i29 = i11 + 1;
                        hashSet5 = hashSet;
                        arrayList5 = arrayList2;
                    } else {
                        ArrayList arrayList9 = arrayList5;
                        i12 = i24;
                        i15 = i25;
                        i16 = i26;
                        i17 = i27;
                        i14 = i28;
                        i13 = i29;
                        HashSet hashSet6 = hashSet5;
                        e7.a aVar7 = aVar;
                        if (aVar7.f18392a == 0) {
                            long j10 = aVar7.f18394c + this.f25843b;
                            JSONArray jSONArray = aVar7.f18399h;
                            if (jSONArray == null || jSONArray.length() <= 0) {
                                arrayList3 = arrayList9;
                                if (!r2.this.j1(j10)) {
                                    r2.this.w3(aVar7.f18396e, -4, j10 - 2);
                                }
                            } else {
                                arrayList3 = arrayList9;
                                o(aVar7, arrayList7, arrayList3);
                            }
                        } else {
                            arrayList3 = arrayList9;
                        }
                        c7.a aVar8 = aVar7.f18395d.f18034c;
                        c7.a aVar9 = aVar8 != null ? aVar8 : null;
                        if (aVar9 == null || (aVar9.c() == a.C0250a.TEXT && TextUtils.isEmpty(aVar9.a()))) {
                            arrayList2 = arrayList3;
                            hashSet2 = hashSet6;
                            u7.c.f17176a.d("AmsMessages", r7.a.ERR_00000079, "Text message received in query messages is empty :| shouldn't happen! dialogId = " + this.f25844c + " , sequence = " + aVar7.f18392a);
                        } else {
                            com.liveperson.api.response.model.c fromString = com.liveperson.api.response.model.c.fromString(aVar7.f18395d.f18033b);
                            if (TextUtils.equals(this.f25845d, aVar7.f18393b) || ((lVar = aVar7.f18398g) != null && lVar.f18042b == m.b.CONSUMER)) {
                                cVar = z3.c.getMessageContentTypeForConsumer(aVar7, fromString);
                                bVar = z3.b.SENT;
                            } else {
                                if (lVar == null || lVar.f18042b != m.b.CONTROLLER) {
                                    cVar = z3.c.getMessageContentTypeForAgent(aVar7, fromString);
                                    r2.this.f25829d.f28013d.z1(this.f25846e);
                                    r2.this.f25829d.f28014e.w1(this.f25846e);
                                    i12 = aVar7.f18392a;
                                } else {
                                    cVar = z3.c.CONTROLLER_SYSTEM;
                                }
                                bVar = z3.b.RECEIVED;
                            }
                            arrayList2 = arrayList3;
                            r2.this.J1(this.f25847f, aVar7, i(arrayList7, arrayList3, bVar, cVar, aVar7, aVar9, fromString).t(), this.f25844c);
                            i18 = i15 == -1 ? aVar7.f18392a : i15;
                            i19 = aVar7.f18392a;
                            if (r2.S1(aVar7)) {
                                hashSet = hashSet6;
                                hashSet.add(Integer.valueOf(aVar7.f18392a));
                            } else {
                                hashSet = hashSet6;
                            }
                            i27 = i17;
                            i26 = i16;
                            i24 = i12;
                            i29 = i11 + 1;
                            hashSet5 = hashSet;
                            arrayList5 = arrayList2;
                        }
                    }
                    i27 = i17;
                    i26 = i16;
                    i18 = i15;
                    i19 = i14;
                    i24 = i12;
                    i29 = i11 + 1;
                    hashSet5 = hashSet;
                    arrayList5 = arrayList2;
                }
                arrayList2 = arrayList5;
                i12 = i24;
                i15 = i25;
                i16 = i26;
                i17 = i27;
                i14 = i28;
                i13 = i29;
                hashSet2 = hashSet5;
                i27 = i17;
                i26 = i16;
                i18 = i15;
                i19 = i14;
                i24 = i12;
                i29 = i11 + 1;
                hashSet5 = hashSet;
                arrayList5 = arrayList2;
            }
            ArrayList arrayList10 = arrayList5;
            int i46 = i25;
            int i47 = i26;
            int i48 = i27;
            int i49 = i28;
            u7.c cVar7 = u7.c.f17176a;
            cVar7.a("AmsMessages", "dialogId = " + this.f25844c + ", responseMessages.size()  = " + this.f25842a.size());
            if (r2.this.f25833h != null && !n0.b().a().a0(this.f25844c)) {
                cVar7.a("AmsMessages", "QuickReplies exist in the received message, write to SharedPrefs");
                r2.this.f25833h.n();
            }
            int i50 = -1;
            if (i47 > -1) {
                cVar7.a("AmsMessages", "dialogId = " + this.f25844c + ", maxReadStatusSequence = " + i47);
                String str = this.f25844c;
                TreeSet treeSet = new TreeSet();
                z3.b bVar5 = z3.b.READ;
                arrayList6.add(new h(str, treeSet, bVar5, i47, (a) null));
                arrayList7.add(r2.this.n1(this.f25844c, bVar5, i47));
                i50 = -1;
            }
            if (i48 <= i50 || i48 <= i47) {
                i10 = 1;
            } else {
                cVar7.a("AmsMessages", "dialogId = " + this.f25844c + ", maxAcceptStatusSequence = " + i48);
                String str2 = this.f25844c;
                TreeSet treeSet2 = new TreeSet();
                z3.b bVar6 = z3.b.RECEIVED;
                i10 = 1;
                arrayList6.add(new h(str2, treeSet2, bVar6, i48, (a) null));
                arrayList7.add(r2.this.n1(this.f25844c, bVar6, i48));
            }
            Collections.sort(arrayList6, new t2());
            synchronized (r2.this) {
                if (!this.f25848g) {
                    n d10 = r2.this.f25829d.E().d();
                    if (!this.f25849h.v()) {
                        arrayList = arrayList10;
                        if (this.f25849h.h() != f7.g.POST_SURVEY || r2.this.l1() || r2.this.G1(arrayList).longValue() <= r2.this.x1().longValue()) {
                            if (r2.this.k1()) {
                                if (r2.this.G1(arrayList).longValue() <= r2.this.x1().longValue()) {
                                    if (r2.this.f25829d.f28013d.P0(this.f25849h.e()) && d10 != n.CLOSE) {
                                        Collections.sort(arrayList, new d2());
                                        r2.d1(arrayList, arrayList6);
                                        r2.this.E1().m(arrayList);
                                        r2.this.c1(this.f25849h);
                                    }
                                }
                            }
                            if (d10 != n.OPEN) {
                                r2.this.W2(this.f25847f, arrayList, arrayList6);
                                r2.this.c1(this.f25849h);
                            }
                        } else if (d10 != n.OPEN) {
                            r2.this.W2(this.f25847f, arrayList, arrayList6);
                            r2.this.c1(this.f25849h);
                        }
                    } else if (d10 != n.CLOSE) {
                        arrayList = arrayList10;
                        r2.this.W2(this.f25847f, arrayList, arrayList6);
                    }
                }
                arrayList = arrayList10;
            }
            j(arrayList7);
            r2.this.K().o(arrayList7);
            int i51 = i46 > i10 ? i46 : 0;
            if (this.f25848g) {
                r2.this.O2(this.f25850i, this.f25844c, i51, i49, arrayList);
            }
            r2.this.S2(this.f25851j, this.f25844c, this.f25847f);
            r2.this.R2(this.f25847f, this.f25846e, this.f25845d);
            return null;
        }
    }

    class d implements com.liveperson.infra.g<Integer, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f25853a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f25854b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f25855c;

        class a implements com.liveperson.infra.g<String, Exception> {
            a() {
            }

            /* renamed from: a */
            public void onError(Exception exc) {
                u7.c cVar = u7.c.f17176a;
                r7.a aVar = r7.a.ERR_00000080;
                cVar.d("AmsMessages", aVar, "sendReadAckToPusherIfRequired: Failed to Clear Pusher unread count for dialogId: " + d.this.f25853a);
            }

            /* renamed from: b */
            public void onSuccess(String str) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("AmsMessages", "sendReadAckToPusherIfRequired: Cleared Pusher unread count for dialogId: " + d.this.f25853a);
            }
        }

        d(String str, String str2, String str3) {
            this.f25853a = str;
            this.f25854b = str2;
            this.f25855c = str3;
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            u7.c.f17176a.e("AmsMessages", r7.a.ERR_00000081, "sendReadAckToPusherIfRequired: Failed to fetch Unread Count Mapping. ", exc);
        }

        /* renamed from: b */
        public void onSuccess(Integer num) {
            Map<String, Integer> m10;
            Integer num2;
            if (num.intValue() > 0 && (m10 = ab.e.m()) != null && !TextUtils.isEmpty(this.f25853a) && (num2 = m10.get(this.f25853a)) != null && num2.intValue() > 0) {
                new i(r2.this.f25829d, this.f25854b, this.f25853a, this.f25855c, new a()).execute();
            }
        }
    }

    static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f25858a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f25859b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f25860c;

        /* renamed from: d  reason: collision with root package name */
        static final /* synthetic */ int[] f25861d;

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ int[] f25862e;

        /* renamed from: f  reason: collision with root package name */
        static final /* synthetic */ int[] f25863f;

        /* JADX WARNING: Can't wrap try/catch for region: R(49:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|(2:17|18)|19|21|22|23|24|(2:25|26)|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|45|46|47|48|(2:49|50)|51|53|54|55|56|57|59|60|61|62|(3:63|64|66)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(51:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|21|22|23|24|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|45|46|47|48|(2:49|50)|51|53|54|55|56|57|59|60|61|62|(3:63|64|66)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(52:0|(2:1|2)|3|5|6|7|9|10|11|(2:13|14)|15|17|18|19|21|22|23|24|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|45|46|47|48|(2:49|50)|51|53|54|55|56|57|59|60|61|62|(3:63|64|66)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(57:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|24|25|26|27|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|45|46|47|48|49|50|51|53|54|55|56|57|59|60|61|62|63|64|66) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x004f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0059 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0074 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x007e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x0088 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x0092 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00a7 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x00c3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x00cd */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x00e8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:61:0x0103 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x010d */
        static {
            /*
                gb.z3$c[] r0 = gb.z3.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f25863f = r0
                r1 = 1
                gb.z3$c r2 = gb.z3.c.CONSUMER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f25863f     // Catch:{ NoSuchFieldError -> 0x001d }
                gb.z3$c r3 = gb.z3.c.CONSUMER_MASKED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f25863f     // Catch:{ NoSuchFieldError -> 0x0028 }
                gb.z3$c r4 = gb.z3.c.CONSUMER_URL     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f25863f     // Catch:{ NoSuchFieldError -> 0x0033 }
                gb.z3$c r5 = gb.z3.c.CONSUMER_URL_MASKED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                r4 = 5
                int[] r5 = f25863f     // Catch:{ NoSuchFieldError -> 0x003e }
                gb.z3$c r6 = gb.z3.c.CONSUMER_FORM     // Catch:{ NoSuchFieldError -> 0x003e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5[r6] = r4     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                gb.r2$g[] r5 = gb.r2.g.values()
                int r5 = r5.length
                int[] r5 = new int[r5]
                f25862e = r5
                gb.r2$g r6 = gb.r2.g.TargetId     // Catch:{ NoSuchFieldError -> 0x004f }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x004f }
                r5[r6] = r1     // Catch:{ NoSuchFieldError -> 0x004f }
            L_0x004f:
                int[] r5 = f25862e     // Catch:{ NoSuchFieldError -> 0x0059 }
                gb.r2$g r6 = gb.r2.g.ConversationId     // Catch:{ NoSuchFieldError -> 0x0059 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0059 }
                r5[r6] = r0     // Catch:{ NoSuchFieldError -> 0x0059 }
            L_0x0059:
                int[] r5 = f25862e     // Catch:{ NoSuchFieldError -> 0x0063 }
                gb.r2$g r6 = gb.r2.g.DialogId     // Catch:{ NoSuchFieldError -> 0x0063 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0063 }
                r5[r6] = r2     // Catch:{ NoSuchFieldError -> 0x0063 }
            L_0x0063:
                f7.e[] r5 = f7.e.values()
                int r5 = r5.length
                int[] r5 = new int[r5]
                f25861d = r5
                f7.e r6 = f7.e.ACCEPT     // Catch:{ NoSuchFieldError -> 0x0074 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0074 }
                r5[r6] = r1     // Catch:{ NoSuchFieldError -> 0x0074 }
            L_0x0074:
                int[] r5 = f25861d     // Catch:{ NoSuchFieldError -> 0x007e }
                f7.e r6 = f7.e.READ     // Catch:{ NoSuchFieldError -> 0x007e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x007e }
                r5[r6] = r0     // Catch:{ NoSuchFieldError -> 0x007e }
            L_0x007e:
                int[] r5 = f25861d     // Catch:{ NoSuchFieldError -> 0x0088 }
                f7.e r6 = f7.e.ACTION     // Catch:{ NoSuchFieldError -> 0x0088 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0088 }
                r5[r6] = r2     // Catch:{ NoSuchFieldError -> 0x0088 }
            L_0x0088:
                int[] r5 = f25861d     // Catch:{ NoSuchFieldError -> 0x0092 }
                f7.e r6 = f7.e.VIEWED     // Catch:{ NoSuchFieldError -> 0x0092 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0092 }
                r5[r6] = r3     // Catch:{ NoSuchFieldError -> 0x0092 }
            L_0x0092:
                int[] r3 = f25861d     // Catch:{ NoSuchFieldError -> 0x009c }
                f7.e r5 = f7.e.SUBMITTED     // Catch:{ NoSuchFieldError -> 0x009c }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r3[r5] = r4     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r3 = f25861d     // Catch:{ NoSuchFieldError -> 0x00a7 }
                f7.e r4 = f7.e.ERROR     // Catch:{ NoSuchFieldError -> 0x00a7 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a7 }
                r5 = 6
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x00a7 }
            L_0x00a7:
                int[] r3 = f25861d     // Catch:{ NoSuchFieldError -> 0x00b2 }
                f7.e r4 = f7.e.ABORTED     // Catch:{ NoSuchFieldError -> 0x00b2 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b2 }
                r5 = 7
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x00b2 }
            L_0x00b2:
                com.liveperson.api.response.model.j$b[] r3 = com.liveperson.api.response.model.j.b.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f25860c = r3
                com.liveperson.api.response.model.j$b r4 = com.liveperson.api.response.model.j.b.ContentEvent     // Catch:{ NoSuchFieldError -> 0x00c3 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c3 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x00c3 }
            L_0x00c3:
                int[] r3 = f25860c     // Catch:{ NoSuchFieldError -> 0x00cd }
                com.liveperson.api.response.model.j$b r4 = com.liveperson.api.response.model.j.b.RichContentEvent     // Catch:{ NoSuchFieldError -> 0x00cd }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cd }
                r3[r4] = r0     // Catch:{ NoSuchFieldError -> 0x00cd }
            L_0x00cd:
                int[] r3 = f25860c     // Catch:{ NoSuchFieldError -> 0x00d7 }
                com.liveperson.api.response.model.j$b r4 = com.liveperson.api.response.model.j.b.AcceptStatusEvent     // Catch:{ NoSuchFieldError -> 0x00d7 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d7 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x00d7 }
            L_0x00d7:
                com.liveperson.infra.m[] r3 = com.liveperson.infra.m.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f25859b = r3
                com.liveperson.infra.m r4 = com.liveperson.infra.m.endConversationDate     // Catch:{ NoSuchFieldError -> 0x00e8 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e8 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x00e8 }
            L_0x00e8:
                int[] r3 = f25859b     // Catch:{ NoSuchFieldError -> 0x00f2 }
                com.liveperson.infra.m r4 = com.liveperson.infra.m.startConversationDate     // Catch:{ NoSuchFieldError -> 0x00f2 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f2 }
                r3[r4] = r0     // Catch:{ NoSuchFieldError -> 0x00f2 }
            L_0x00f2:
                com.liveperson.infra.n[] r3 = com.liveperson.infra.n.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f25858a = r3
                com.liveperson.infra.n r4 = com.liveperson.infra.n.ALL     // Catch:{ NoSuchFieldError -> 0x0103 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0103 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0103 }
            L_0x0103:
                int[] r1 = f25858a     // Catch:{ NoSuchFieldError -> 0x010d }
                com.liveperson.infra.n r3 = com.liveperson.infra.n.OPEN     // Catch:{ NoSuchFieldError -> 0x010d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x010d }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x010d }
            L_0x010d:
                int[] r0 = f25858a     // Catch:{ NoSuchFieldError -> 0x0117 }
                com.liveperson.infra.n r1 = com.liveperson.infra.n.CLOSE     // Catch:{ NoSuchFieldError -> 0x0117 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0117 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0117 }
            L_0x0117:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: gb.r2.e.<clinit>():void");
        }
    }

    public interface f {

        public interface a {
            void a(boolean z10);

            void b();
        }

        void a(long j10, long j11);

        void b(String str);

        int c();

        void d(@NonNull x3 x3Var, @NonNull n8.b bVar, @NonNull a aVar);

        void e(long j10, long j11);

        void f(String str);

        void g(String str, x3 x3Var);

        void h(ArrayList<x3> arrayList);

        void i();

        void j(String str, long j10, u3 u3Var);

        void k(a4 a4Var);

        void l(boolean z10);

        void m(List<x3> list);

        void n(x3 x3Var);

        void o();

        void p(int i10);

        void q();

        void r(x3 x3Var);

        void s(String str);

        void t(String str, long j10);

        void u(x3 x3Var);
    }

    public enum g {
        TargetId,
        ConversationId,
        DialogId
    }

    private static class h {

        /* renamed from: a  reason: collision with root package name */
        private final String f25864a;

        /* renamed from: b  reason: collision with root package name */
        private final TreeSet<Integer> f25865b;

        /* renamed from: c  reason: collision with root package name */
        private final z3.b f25866c;

        /* renamed from: d  reason: collision with root package name */
        private final int f25867d;

        /* synthetic */ h(String str, TreeSet treeSet, z3.b bVar, int i10, a aVar) {
            this(str, treeSet, bVar, i10);
        }

        public String a() {
            return this.f25864a;
        }

        public int b() {
            if (this.f25865b.isEmpty()) {
                return this.f25867d;
            }
            return this.f25865b.last().intValue();
        }

        public TreeSet<Integer> c() {
            return this.f25865b;
        }

        public z3.b d() {
            return this.f25866c;
        }

        private h(String str, TreeSet<Integer> treeSet, z3.b bVar, int i10) {
            this.f25864a = str;
            this.f25865b = treeSet;
            this.f25866c = bVar;
            this.f25867d = i10;
        }
    }

    public r2(j0 j0Var) {
        super("messages");
        this.f25829d = j0Var;
        this.f25838m = new mb.d(w7.b.e(), new ob.b(j0Var), new ob.d(j0Var), new a());
        this.f25839n = new hb.a(new b());
        this.f25830e = new w3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(long j10, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("serverSequence", Long.valueOf(j10));
        int p10 = K().p(contentValues, "eventId=?", new String[]{String.valueOf(str)});
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsMessages", "Update msg server seq query. Rows affected=" + p10 + " Seq=" + j10);
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("status", Integer.valueOf(z3.b.SENT.ordinal()));
        int p11 = K().p(contentValues2, "eventId=? AND (status=? OR status=? OR status=?)", new String[]{String.valueOf(str), String.valueOf(z3.b.PENDING.ordinal()), String.valueOf(z3.b.ERROR.ordinal()), String.valueOf(z3.b.OFFLINE.ordinal())});
        cVar.a("AmsMessages", "Update msg status to SENT. Rows affected=" + p11);
        h3(str);
    }

    @Nullable
    private z3 B1(long j10) {
        Cursor i10 = K().i((String[]) null, "_id = ?", new String[]{String.valueOf(j10)}, (String) null, (String) null, (String) null);
        if (i10 == null) {
            return null;
        }
        try {
            if (i10.moveToFirst()) {
                return M1(i10);
            }
            i10.close();
            return null;
        } finally {
            i10.close();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(String str, long j10, int i10, z3 z3Var) {
        o3 d10 = this.f25829d.f28014e.n1(str).d();
        if (z3Var != null && d10 != null && f7.f.OPEN == d10.o()) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("eventId", str + "-wm");
                contentValues.put("dialogId", str);
                int i11 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
                if (i11 > 0) {
                    contentValues.put("timeStamp", Long.valueOf(j10));
                }
                int p10 = K().p(contentValues, "_id=? AND serverSequence=? AND dialogId=?", new String[]{String.valueOf(z3Var.d()), String.valueOf(i10), "KEY_WELCOME_DIALOG_ID"});
                u7.c cVar = u7.c.f17176a;
                cVar.a("AmsMessages", "updateTempDialogIds , updatedRows = " + p10);
                if (p10 > 0) {
                    z3Var.k(str);
                    z3Var.l(str + "-wm");
                    if (i11 > 0) {
                        z3Var.q(j10);
                    }
                    if (z3Var.h() == -4) {
                        E1().n(m1(z3Var.d(), z3Var, -1));
                        return;
                    }
                    E1().r(m1(z3Var.d(), z3Var, -1));
                }
            } catch (Exception e10) {
                u7.c cVar2 = u7.c.f17176a;
                r7.a aVar = r7.a.ERR_00000152;
                cVar2.d("AmsMessages", aVar, "updateTempDialogId: Failed to update TEP WELCOME_DIALOG_ID with conversation dialogId: " + e10);
            }
        }
    }

    @Nullable
    private z3 C1(long j10) {
        Cursor l10;
        StringBuilder q12 = q1();
        q12.append(" inner join files on ");
        q12.append("files.relatedMessageRowID");
        q12.append(" = ");
        q12.append("messages._id");
        q12.append(" where files._id = ?");
        q12.append(" LIMIT 1");
        String sb2 = q12.toString();
        try {
            l10 = K().l(sb2, Long.valueOf(j10));
            if (l10.moveToFirst()) {
                z3 j11 = new x3(l10).j();
                l10.close();
                return j11;
            }
            l10.close();
            return null;
        } catch (Exception unused) {
            return null;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    private StringBuilder D1() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("select ");
        sb2.append("messages");
        sb2.append(".");
        sb2.append("_id");
        sb2.append(",");
        sb2.append("messages");
        sb2.append(".");
        sb2.append("eventId");
        sb2.append(",");
        sb2.append("messages");
        sb2.append(".");
        sb2.append("originatorId");
        sb2.append(",");
        sb2.append("messages");
        sb2.append(".");
        sb2.append("encryptVer");
        sb2.append(" AS ");
        sb2.append("message_encryptVer");
        sb2.append(",");
        sb2.append("users");
        sb2.append(".");
        sb2.append("encryptVer");
        sb2.append(" AS ");
        sb2.append("user_encryptVer");
        sb2.append(",");
        sb2.append("serverSequence");
        sb2.append(",");
        sb2.append("dialogId");
        sb2.append(",");
        sb2.append("text");
        sb2.append(",");
        sb2.append("contentType");
        sb2.append(",");
        sb2.append(SessionDescription.ATTR_TYPE);
        sb2.append(",");
        sb2.append("status");
        sb2.append(",");
        sb2.append("timeStamp");
        sb2.append(",");
        sb2.append("profileImage");
        sb2.append(",");
        sb2.append("nickname");
        sb2.append(",");
        sb2.append("files");
        sb2.append(".");
        sb2.append("_id");
        sb2.append(" AS ");
        sb2.append("file_row_id");
        sb2.append(",");
        sb2.append("fileType");
        sb2.append(",");
        sb2.append("localUrl");
        sb2.append(",");
        sb2.append("preview");
        sb2.append(",");
        sb2.append("loadStatus");
        sb2.append(",");
        sb2.append("relatedMessageRowID");
        sb2.append(",");
        sb2.append("swiftPath");
        sb2.append(" from ");
        sb2.append("messages");
        sb2.append(" left join ");
        sb2.append("dialogs");
        sb2.append(" on ");
        sb2.append("messages");
        sb2.append(".");
        sb2.append("dialogId");
        sb2.append("=");
        sb2.append("dialogs");
        sb2.append(".");
        sb2.append("dialog_id");
        sb2.append(" left join ");
        sb2.append("users");
        sb2.append(" on ");
        sb2.append("messages");
        sb2.append(".");
        sb2.append("originatorId");
        sb2.append("=");
        sb2.append("users");
        sb2.append(".");
        sb2.append("originatorId");
        sb2.append(" left join ");
        sb2.append("files");
        sb2.append(" on ");
        sb2.append("messages");
        sb2.append(".");
        sb2.append("_id");
        sb2.append("=");
        sb2.append("files");
        sb2.append(".");
        sb2.append("relatedMessageRowID");
        return sb2;
    }

    private void D2(String str) {
        o7.g.b(new j2(this, str));
    }

    /* access modifiers changed from: private */
    public f E1() {
        f fVar = this.f25831f;
        if (fVar != null) {
            return fVar;
        }
        return this.f25832g;
    }

    private x3 E2(String str, x3 x3Var) {
        if (!z3.c.isConsumerUnmasked(x3Var.j().t())) {
            return x3Var;
        }
        x3 x3Var2 = new x3(x3Var);
        z3 j10 = x3Var2.j();
        j10.m(this.f25829d.M(str, j10.e()).a());
        return x3Var2;
    }

    private List<x3> F2(String str, List<x3> list) {
        if (!n0.b().a().f28011b.p(str) || !m7.b.b(x7.a.f18884a)) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (x3 E2 : list) {
            arrayList.add(E2(str, E2));
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public Long G1(List<x3> list) {
        long j10 = Long.MAX_VALUE;
        for (x3 j11 : list) {
            j10 = Math.min(j10, j11.j().i());
        }
        return Long.valueOf(j10);
    }

    private Cursor G2(String str, int i10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        StringBuilder q12 = q1();
        q12.append(" WHERE ");
        q12.append("dialogs");
        q12.append(".");
        q12.append("dialog_id");
        q12.append(" = ? ");
        q12.append(" ORDER BY ");
        q12.append("timeStamp");
        if (i10 != -1) {
            q12.append(" LIMIT ? ");
            arrayList.add(Integer.valueOf(i10));
        }
        return K().k(q12.toString(), arrayList);
    }

    private String H1(String str, z3.b... bVarArr) {
        StringBuilder sb2 = new StringBuilder();
        for (z3.b bVar : bVarArr) {
            if (sb2.length() != 0) {
                sb2.append(" or ");
            }
            sb2.append("m.");
            sb2.append("status");
            sb2.append("=");
            sb2.append(bVar.ordinal());
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("_id");
        sb3.append(" in (select m.");
        sb3.append("_id");
        sb3.append(" from ");
        sb3.append("messages");
        sb3.append(" m , ");
        sb3.append("dialogs");
        sb3.append(" c ");
        sb3.append("where (");
        sb3.append(sb2);
        sb3.append(") and c.");
        sb3.append(com.liveperson.infra.i.KEY_BRAND_ID);
        sb3.append("=?");
        sb3.append(" and c.");
        sb3.append(RemoteConfigConstants.ResponseFieldKey.STATE);
        sb3.append("=?");
        sb3.append(" and m.");
        sb3.append("dialogId");
        sb3.append("= c.");
        sb3.append("dialog_id");
        if (!TextUtils.isEmpty(str)) {
            u7.c.f17176a.a("AmsMessages", "resendAllPendingMessages: There is upload images in progress, ignore these messages rowId: " + str);
            sb3.append(" and m.");
            sb3.append("_id");
            sb3.append(" not in (?)");
        }
        sb3.append(")");
        String sb4 = sb3.toString();
        u7.c.f17176a.a("AmsMessages", "getPendingMessagesQuery: where clause: " + sb4);
        return sb4;
    }

    private Cursor H2(String str, int i10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        StringBuilder q12 = q1();
        q12.append(" WHERE ");
        q12.append("messages");
        q12.append(".");
        q12.append("dialogId");
        q12.append(" = ?");
        q12.append(" ORDER BY ");
        q12.append("timeStamp");
        if (i10 != -1) {
            q12.append(" LIMIT ? ");
            arrayList.add(Integer.valueOf(i10));
        }
        return K().k(q12.toString(), arrayList);
    }

    private String[] I1(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2)) {
            return new String[]{str, str3, str2};
        }
        return new String[]{str, str3};
    }

    private Cursor I2(String str, int i10, long j10, long j11) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        StringBuilder D1 = D1();
        D1.append(" WHERE ");
        D1.append("dialogs");
        D1.append(".");
        D1.append(com.liveperson.infra.i.KEY_BRAND_ID);
        D1.append(" = ? ");
        arrayList2.add(str);
        if (j10 > -1) {
            D1.append(" AND ");
            D1.append("timeStamp");
            D1.append(" <= ? ");
            arrayList2.add(Long.valueOf(j10));
        }
        if (j11 > -1) {
            D1.append(" AND ");
            D1.append("timeStamp");
            D1.append(" >= ? ");
            arrayList2.add(Long.valueOf(j11));
        }
        com.liveperson.infra.d E = this.f25829d.E();
        long c10 = ((long) E.c()) * 86400000;
        n d10 = E.d();
        com.liveperson.infra.m b10 = E.b();
        u7.c cVar = u7.c.f17176a;
        cVar.i("AmsMessages", "History control API params: \n ConversationsHistoryStateToDisplay: " + d10.toString() + "\n ConversationHistoryMaxDaysDateType: " + b10.toString() + "\n HistoryConversationsMaxDays: " + E.c());
        long currentTimeMillis = System.currentTimeMillis() - c10;
        int i11 = e.f25858a[d10.ordinal()];
        String str2 = "timeStamp";
        ArrayList arrayList3 = arrayList2;
        String str3 = ")";
        if (i11 == 1) {
            String str4 = str3;
            if (c10 > -1) {
                D1.append(" AND ");
                D1.append("(");
                D1.append("(");
                D1.append("dialogs");
                D1.append(".");
                D1.append(RemoteConfigConstants.ResponseFieldKey.STATE);
                D1.append(" = ");
                D1.append(f7.c.OPEN.ordinal());
                D1.append(" OR ");
                D1.append("dialogs");
                D1.append(".");
                D1.append(RemoteConfigConstants.ResponseFieldKey.STATE);
                D1.append(" = ");
                D1.append(f7.c.LOCKED.ordinal());
                D1.append(str4);
                if (c10 > 0) {
                    D1.append(" OR ");
                    D1.append("(");
                    D1.append("dialogs");
                    D1.append(".");
                    D1.append(RemoteConfigConstants.ResponseFieldKey.STATE);
                    D1.append(" = ");
                    D1.append(f7.c.CLOSE.ordinal());
                    U2(b10, D1, currentTimeMillis);
                    D1.append(str4);
                }
                D1.append(str4);
            }
        } else if (i11 == 2) {
            D1.append(" AND ");
            D1.append("(");
            D1.append("dialogs");
            D1.append(".");
            D1.append(RemoteConfigConstants.ResponseFieldKey.STATE);
            D1.append(" = ");
            D1.append(f7.c.OPEN.ordinal());
            D1.append(" OR ");
            D1.append("dialogs");
            D1.append(".");
            D1.append(RemoteConfigConstants.ResponseFieldKey.STATE);
            D1.append(" = ");
            D1.append(f7.c.LOCKED.ordinal());
            D1.append(str3);
        } else if (i11 == 3) {
            int i12 = (c10 > 0 ? 1 : (c10 == 0 ? 0 : -1));
            if (i12 == 0) {
                return null;
            }
            if (i12 > 0) {
                U2(b10, D1, currentTimeMillis);
            }
            D1.append(" AND ");
            D1.append("dialogs");
            D1.append(".");
            D1.append(RemoteConfigConstants.ResponseFieldKey.STATE);
            D1.append(" = ");
            D1.append(f7.c.CLOSE.ordinal());
        }
        if (i10 > 0) {
            arrayList = arrayList3;
            arrayList.add(Integer.valueOf(i10));
            D1.append(" ORDER BY ");
            String str5 = str2;
            D1.append(str5);
            D1.append(" DESC ");
            D1.append(" LIMIT ? ");
            StringBuilder sb2 = new StringBuilder("Select * FROM ( ");
            sb2.append(D1);
            sb2.append(" ) ORDER BY ");
            sb2.append(str5);
            sb2.append(" ASC ");
            D1 = sb2;
        } else {
            arrayList = arrayList3;
            D1.append(" ORDER BY ");
            D1.append(str2);
            D1.append(" ASC ");
        }
        return K().k(D1.toString(), arrayList);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x006e, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void J1(java.lang.String r3, e7.a r4, gb.z3.c r5, java.lang.String r6) {
        /*
            r2 = this;
            monitor-enter(r2)
            sa.n0 r0 = sa.n0.b()     // Catch:{ all -> 0x006f }
            sa.j0 r0 = r0.a()     // Catch:{ all -> 0x006f }
            r0.a0(r6)     // Catch:{ all -> 0x006f }
            sa.n0 r0 = sa.n0.b()     // Catch:{ all -> 0x006f }
            sa.j0 r0 = r0.a()     // Catch:{ all -> 0x006f }
            boolean r6 = r0.a0(r6)     // Catch:{ all -> 0x006f }
            if (r6 == 0) goto L_0x0025
            u7.c r3 = u7.c.f17176a     // Catch:{ all -> 0x006f }
            java.lang.String r4 = "AmsMessages"
            java.lang.String r5 = "getQuickRepliesFromEvent: conversation is closed, not adding QuickReplies message"
            r3.a(r4, r5)     // Catch:{ all -> 0x006f }
            monitor-exit(r2)
            return
        L_0x0025:
            gb.z3$c r6 = gb.z3.c.AGENT     // Catch:{ all -> 0x006f }
            if (r5 == r6) goto L_0x0031
            gb.z3$c r6 = gb.z3.c.AGENT_STRUCTURED_CONTENT     // Catch:{ all -> 0x006f }
            if (r5 == r6) goto L_0x0031
            gb.z3$c r6 = gb.z3.c.AGENT_URL     // Catch:{ all -> 0x006f }
            if (r5 != r6) goto L_0x006d
        L_0x0031:
            gb.d4 r3 = gb.d4.b(r3, r4)     // Catch:{ all -> 0x006f }
            u7.c r4 = u7.c.f17176a     // Catch:{ all -> 0x006f }
            java.lang.String r5 = "AmsMessages"
            java.lang.String r6 = "getQuickRepliesFromEvent: Message is from agent, try to get QuickReplies string from event"
            r4.a(r5, r6)     // Catch:{ all -> 0x006f }
            gb.d4 r5 = r2.f25833h     // Catch:{ all -> 0x006f }
            if (r5 == 0) goto L_0x004a
            if (r3 == 0) goto L_0x006d
            boolean r5 = r3.k(r5)     // Catch:{ all -> 0x006f }
            if (r5 == 0) goto L_0x006d
        L_0x004a:
            java.lang.String r5 = "AmsMessages"
            u7.b r6 = u7.b.QUICK_REPLIES     // Catch:{ all -> 0x006f }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x006f }
            r0.<init>()     // Catch:{ all -> 0x006f }
            java.lang.String r1 = "QuickReplies message is newer than the current one. New one: "
            r0.append(r1)     // Catch:{ all -> 0x006f }
            if (r3 == 0) goto L_0x005f
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x006f }
            goto L_0x0061
        L_0x005f:
            java.lang.String r1 = "null"
        L_0x0061:
            r0.append(r1)     // Catch:{ all -> 0x006f }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x006f }
            r4.c(r5, r6, r0)     // Catch:{ all -> 0x006f }
            r2.f25833h = r3     // Catch:{ all -> 0x006f }
        L_0x006d:
            monitor-exit(r2)
            return
        L_0x006f:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: gb.r2.J1(java.lang.String, e7.a, gb.z3$c, java.lang.String):void");
    }

    /* access modifiers changed from: private */
    @NonNull
    public z3.b K1(f7.e eVar) {
        switch (e.f25861d[eVar.ordinal()]) {
            case 1:
                return z3.b.RECEIVED;
            case 2:
            case 3:
                return z3.b.READ;
            case 4:
                return z3.b.VIEWED;
            case 5:
                return z3.b.SUBMITTED;
            case 6:
            case 7:
                return z3.b.ERROR;
            default:
                return null;
        }
    }

    public static z3 M1(Cursor cursor) {
        Cursor cursor2 = cursor;
        long j10 = cursor2.getLong(cursor2.getColumnIndex("_id"));
        s9.m fromInt = s9.m.fromInt(cursor2.getInt(cursor2.getColumnIndex("encryptVer")));
        String string = cursor2.getString(cursor2.getColumnIndex("originatorId"));
        String string2 = cursor2.getString(cursor2.getColumnIndex("text"));
        long j11 = cursor2.getLong(cursor2.getColumnIndex("timeStamp"));
        String string3 = cursor2.getString(cursor2.getColumnIndex("dialogId"));
        String string4 = cursor2.getString(cursor2.getColumnIndex("eventId"));
        z3.c cVar = z3.c.values()[cursor2.getInt(cursor2.getColumnIndex(SessionDescription.ATTR_TYPE))];
        z3.b bVar = z3.b.values()[cursor2.getInt(cursor2.getColumnIndex("status"))];
        int i10 = cursor2.getInt(cursor2.getColumnIndex("serverSequence"));
        String string5 = cursor2.getString(cursor2.getColumnIndex("contentType"));
        z3 z3Var = r4;
        z3 z3Var2 = new z3(string, string2, j11, string3, string4, cVar, bVar, i10, string5, fromInt);
        z3Var.n(j10);
        Cursor cursor3 = cursor;
        z3Var.o(n7.e.a(fromInt, cursor3.getString(cursor3.getColumnIndex(TtmlNode.TAG_METADATA))));
        return z3Var;
    }

    /* access modifiers changed from: private */
    public long N1(String str, long j10) {
        Cursor l10;
        long j11;
        synchronized (this.f25837l) {
            String str2 = "dialogId = ?";
            o3 u10 = this.f25829d.f28014e.u();
            if (u10 != null && str.equals(u10.g())) {
                str2 = str2 + " OR dialogId = \"TEMP_DIALOG\"";
            }
            try {
                l10 = K().l("SELECT timeStamp FROM messages WHERE (" + str2 + ") AND " + "serverSequence" + " != " + -4 + " AND " + "serverSequence" + " != " + -5 + " ORDER BY " + "timeStamp" + " ASC LIMIT 1", str);
                if (l10.moveToFirst() && l10.getCount() > 0) {
                    long j12 = l10.getLong(l10.getColumnIndex("timeStamp"));
                    if (j10 > j12) {
                        j11 = j12 - 1;
                        l10.close();
                        j10 = j11;
                    }
                }
                j11 = j10;
                l10.close();
                j10 = j11;
            } catch (Exception e10) {
                u7.c.f17176a.b("AmsMessages", "getTimestampForWelcomeMessage", e10);
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
        }
        return j10;
        throw th;
    }

    private long O1(String str, int i10) {
        Cursor l10 = K().l("SELECT timeStamp FROM messages WHERE dialogId =? AND serverSequence =? ", str, Integer.valueOf(i10));
        long j10 = 0;
        if (l10 != null) {
            try {
                if (l10.moveToFirst()) {
                    j10 = l10.getLong(l10.getColumnIndex("timeStamp"));
                }
            } finally {
                l10.close();
            }
        }
        return j10;
    }

    /* access modifiers changed from: private */
    public void O2(boolean z10, String str, int i10, int i11, List<x3> list) {
        Set<String> G = this.f25838m.G(this.f25829d.z());
        for (x3 j10 : list) {
            z3 j11 = j10.j();
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsMessages", "OfflineMessaging. Process offline message: " + j11.c());
            if (z3.c.isConsumer(j11.t())) {
                String c10 = j11.c();
                long i12 = j11.i();
                if (G.contains(c10)) {
                    G.remove(c10);
                    s3(c10, 1 + i12);
                    E1().t(c10, i12);
                }
            }
        }
        this.f25838m.D(this.f25829d.z(), G);
        o3(z10, str, i10, i11);
    }

    /* access modifiers changed from: private */
    public synchronized a4 P1(String str) {
        a4 a4Var = this.f25828c.get(str);
        if (a4Var != null) {
            return a4Var;
        }
        a4 d10 = this.f25829d.f28015f.Y(str).d();
        this.f25828c.put(str, d10);
        return d10;
    }

    private Cursor P2() {
        return K().l("SELECT timeStamp FROM messages ORDER BY timeStamp DESC LIMIT 1", new Object[0]);
    }

    private String Q1(int[] iArr) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < iArr.length; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(iArr[i10]);
        }
        return sb2.toString();
    }

    private boolean R1(String str) {
        Cursor u12;
        try {
            u12 = u1(str);
            if (u12.moveToFirst()) {
                boolean z10 = !new e3(u12).n();
                u12.close();
                return z10;
            }
            u12.close();
            return false;
        } catch (Exception unused) {
            return false;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    /* access modifiers changed from: private */
    public static boolean S1(e7.a aVar) {
        if (aVar == null || !m.b.CONTROLLER.equals(aVar.f18398g.f18042b)) {
            return false;
        }
        JSONArray jSONArray = aVar.f18399h;
        if (jSONArray == null || (jSONArray.optJSONObject(0) != null && !"YOU_ARE_CONNECTED_TO".equals(aVar.f18399h.optJSONObject(0).optString("messageType")))) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public void S2(String str, String str2, String str3) {
        if (m7.b.b(x7.a.lp_pusher_clear_badge_count)) {
            b(str3);
            return;
        }
        try {
            new ab.e(this.f25829d, str3, (String) null, (k7.a) null, new d(str2, str3, str)).l();
        } catch (Exception e10) {
            u7.c.f17176a.e("AmsMessages", r7.a.ERR_00000082, "sendReadAckToPusherIfRequired: Failed to send read acknowledgement to pusher. ", e10);
        }
    }

    /* access modifiers changed from: private */
    public boolean U1(String str) {
        Cursor l10;
        try {
            boolean z10 = true;
            l10 = K().l("SELECT EXISTS(SELECT * FROM messages WHERE dialogId = ?  AND (serverSequence = -4 OR serverSequence = -5))", str);
            if (!l10.moveToFirst() || l10.getInt(0) != 1) {
                z10 = false;
            }
            l10.close();
            return z10;
        } catch (Exception unused) {
            return false;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    private void U2(com.liveperson.infra.m mVar, StringBuilder sb2, long j10) {
        int i10 = e.f25859b[mVar.ordinal()];
        if (i10 == 1) {
            sb2.append(" AND ");
            sb2.append("dialogs");
            sb2.append(".");
            sb2.append("end_timestamp");
            sb2.append(" >= ");
            sb2.append(j10);
        } else if (i10 == 2) {
            sb2.append(" AND ");
            sb2.append("dialogs");
            sb2.append(".");
            sb2.append("start_timestamp");
            sb2.append(" >= ");
            sb2.append(j10);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0167 A[SYNTHETIC, Splitter:B:26:0x0167] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ java.lang.Long V1(gb.z3 r20, boolean r21) {
        /*
            r19 = this;
            r7 = r19
            r4 = r20
            java.lang.String r0 = r20.c()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r2 = -1
            r0 = 1
            java.lang.String r5 = " rowId = "
            r6 = 0
            java.lang.String r8 = "AmsMessages"
            if (r1 == 0) goto L_0x006d
            u7.c r9 = u7.c.f17176a
            java.lang.String r10 = "Received new message without event id, generating new one.. "
            r9.i(r8, r10)
            java.lang.String r10 = s9.v0.a()
            r4.l(r10)
            android.content.ContentValues r10 = r19.s1(r20)
            android.content.ContentValues r10 = n7.g.a(r10)
            android.content.ContentValues r11 = r7.y3(r10, r4)
            o7.b r12 = r19.K()
            r13 = 2
            java.lang.String[] r13 = new java.lang.String[r13]
            java.lang.String r14 = r20.b()
            r13[r6] = r14
            int r6 = r20.h()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r13[r0] = r6
            java.lang.String r0 = "dialogId = ? AND serverSequence = ?"
            long r10 = r12.c(r11, r10, r0, r13)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r6 = "Insert or Update message: "
            r0.append(r6)
            java.lang.String r6 = r9.m(r4)
            r0.append(r6)
            r0.append(r5)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            r9.a(r8, r0)
            goto L_0x0184
        L_0x006d:
            java.lang.String r9 = r20.b()
            java.lang.String r10 = "KEY_WELCOME_DIALOG_ID"
            boolean r9 = r10.equals(r9)
            r10 = 0
            if (r9 == 0) goto L_0x0084
            int r9 = r20.h()
            r11 = -5
            if (r9 != r11) goto L_0x0084
            r7.K2(r4, r10)
        L_0x0084:
            o7.b r12 = r19.K()     // Catch:{ Exception -> 0x0179 }
            r13 = 0
            java.lang.String r14 = "eventId = ?"
            java.lang.String[] r15 = new java.lang.String[r0]     // Catch:{ Exception -> 0x0179 }
            java.lang.String r9 = r20.c()     // Catch:{ Exception -> 0x0179 }
            r15[r6] = r9     // Catch:{ Exception -> 0x0179 }
            r16 = 0
            r17 = 0
            r18 = 0
            android.database.Cursor r9 = r12.i(r13, r14, r15, r16, r17, r18)     // Catch:{ Exception -> 0x0179 }
            if (r9 == 0) goto L_0x010a
            int r11 = r9.getCount()     // Catch:{ all -> 0x016b }
            if (r11 <= 0) goto L_0x010a
            android.content.ContentValues r10 = r7.t1(r4, r9, r6)     // Catch:{ all -> 0x016b }
            int r11 = r10.size()     // Catch:{ all -> 0x016b }
            if (r11 <= 0) goto L_0x00e8
            o7.b r11 = r19.K()     // Catch:{ all -> 0x016b }
            java.lang.String r12 = "eventId=?"
            java.lang.String[] r0 = new java.lang.String[r0]     // Catch:{ all -> 0x016b }
            java.lang.String r13 = r20.c()     // Catch:{ all -> 0x016b }
            java.lang.String r13 = java.lang.String.valueOf(r13)     // Catch:{ all -> 0x016b }
            r0[r6] = r13     // Catch:{ all -> 0x016b }
            int r0 = r11.p(r10, r12, r0)     // Catch:{ all -> 0x016b }
            long r10 = (long) r0     // Catch:{ all -> 0x016b }
            u7.c r0 = u7.c.f17176a     // Catch:{ all -> 0x016b }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x016b }
            r6.<init>()     // Catch:{ all -> 0x016b }
            java.lang.String r12 = "Adding message: This message was update with message: "
            r6.append(r12)     // Catch:{ all -> 0x016b }
            java.lang.String r12 = r0.m(r4)     // Catch:{ all -> 0x016b }
            r6.append(r12)     // Catch:{ all -> 0x016b }
            r6.append(r5)     // Catch:{ all -> 0x016b }
            r6.append(r10)     // Catch:{ all -> 0x016b }
            java.lang.String r5 = r6.toString()     // Catch:{ all -> 0x016b }
            r0.a(r8, r5)     // Catch:{ all -> 0x016b }
            goto L_0x0165
        L_0x00e8:
            u7.c r0 = u7.c.f17176a     // Catch:{ all -> 0x016b }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x016b }
            r6.<init>()     // Catch:{ all -> 0x016b }
            java.lang.String r10 = "Adding message: Skip add\\update this message since its already exist"
            r6.append(r10)     // Catch:{ all -> 0x016b }
            java.lang.String r10 = r0.m(r4)     // Catch:{ all -> 0x016b }
            r6.append(r10)     // Catch:{ all -> 0x016b }
            r6.append(r5)     // Catch:{ all -> 0x016b }
            r6.append(r2)     // Catch:{ all -> 0x016b }
            java.lang.String r5 = r6.toString()     // Catch:{ all -> 0x016b }
            r0.a(r8, r5)     // Catch:{ all -> 0x016b }
            r10 = r2
            goto L_0x0165
        L_0x010a:
            gb.z3$c r0 = r20.t()     // Catch:{ all -> 0x016b }
            boolean r0 = gb.z3.c.isConsumer(r0)     // Catch:{ all -> 0x016b }
            r11 = 2
            if (r0 == 0) goto L_0x011f
            long r13 = r20.i()     // Catch:{ all -> 0x016b }
            long r13 = r13 - r11
            r7.t3(r13, r10)     // Catch:{ all -> 0x016b }
            goto L_0x0135
        L_0x011f:
            gb.z3$c r0 = r20.t()     // Catch:{ all -> 0x016b }
            boolean r0 = gb.z3.c.isSystemResolved(r0)     // Catch:{ all -> 0x016b }
            if (r0 == 0) goto L_0x0135
            long r13 = r20.i()     // Catch:{ all -> 0x016b }
            long r13 = r13 - r11
            java.lang.String r0 = r20.b()     // Catch:{ all -> 0x016b }
            r7.t3(r13, r0)     // Catch:{ all -> 0x016b }
        L_0x0135:
            android.content.ContentValues r0 = r19.r1(r20)     // Catch:{ all -> 0x016b }
            android.content.ContentValues r0 = n7.g.a(r0)     // Catch:{ all -> 0x016b }
            o7.b r6 = r19.K()     // Catch:{ all -> 0x016b }
            long r10 = r6.f(r0)     // Catch:{ all -> 0x016b }
            u7.c r0 = u7.c.f17176a     // Catch:{ all -> 0x016b }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x016b }
            r6.<init>()     // Catch:{ all -> 0x016b }
            java.lang.String r12 = "Adding message: "
            r6.append(r12)     // Catch:{ all -> 0x016b }
            java.lang.String r12 = r0.m(r4)     // Catch:{ all -> 0x016b }
            r6.append(r12)     // Catch:{ all -> 0x016b }
            r6.append(r5)     // Catch:{ all -> 0x016b }
            r6.append(r10)     // Catch:{ all -> 0x016b }
            java.lang.String r5 = r6.toString()     // Catch:{ all -> 0x016b }
            r0.a(r8, r5)     // Catch:{ all -> 0x016b }
        L_0x0165:
            if (r9 == 0) goto L_0x0184
            r9.close()     // Catch:{ Exception -> 0x0179 }
            goto L_0x0184
        L_0x016b:
            r0 = move-exception
            r5 = r0
            if (r9 == 0) goto L_0x0178
            r9.close()     // Catch:{ all -> 0x0173 }
            goto L_0x0178
        L_0x0173:
            r0 = move-exception
            r6 = r0
            r5.addSuppressed(r6)     // Catch:{ Exception -> 0x0179 }
        L_0x0178:
            throw r5     // Catch:{ Exception -> 0x0179 }
        L_0x0179:
            r0 = move-exception
            u7.c r5 = u7.c.f17176a
            r7.a r6 = r7.a.ERR_00000088
            java.lang.String r9 = "addMessage"
            r5.e(r8, r6, r9, r0)
            r10 = r2
        L_0x0184:
            if (r21 == 0) goto L_0x01bf
            int r0 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x019d
            gb.r2$f r0 = r19.E1()
            r5 = -1
            r1 = r19
            r2 = r10
            r4 = r20
            gb.x3 r1 = r1.m1(r2, r4, r5)
            r0.u(r1)
            goto L_0x01bf
        L_0x019d:
            java.lang.String r0 = r20.c()
            if (r1 == 0) goto L_0x01b6
            u7.c r0 = u7.c.f17176a
            java.lang.String r1 = "Updating message that originally didn't have event id. "
            r0.a(r8, r1)
            java.lang.String r0 = r20.b()
            int r1 = r20.h()
            java.lang.String r0 = r7.w1(r0, r1)
        L_0x01b6:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L_0x01bf
            r7.h3(r0)
        L_0x01bf:
            java.lang.Long r0 = java.lang.Long.valueOf(r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: gb.r2.V1(gb.z3, boolean):java.lang.Long");
    }

    /* access modifiers changed from: private */
    public void V2(z3 z3Var) {
        int i10;
        int i11 = e.f25863f[z3Var.t().ordinal()];
        if (i11 == 1 || i11 == 2) {
            i10 = x7.g.lp_failed_to_send_message;
        } else if (i11 == 3 || i11 == 4) {
            i10 = x7.g.lp_failed_to_send_link;
        } else if (i11 != 5) {
            i10 = -1;
        } else {
            i10 = x7.g.lp_failed_to_send_secure_form_answer;
        }
        f E1 = E1();
        if (i10 != -1 && E1 != null) {
            E1.p(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(g gVar, String str, int i10) {
        E1().h(new ArrayList(F2(this.f25829d.z(), e2(gVar, str, i10, -1, -1))));
    }

    /* access modifiers changed from: private */
    public void W2(String str, List<x3> list, List<h> list2) {
        Collections.sort(list, new d2());
        d1(list, list2);
        E1().m(F2(str, list));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Integer X1(String str) {
        int m10 = K().m((String) null, (String[]) null);
        u7.c.f17176a.a("AmsMessages", "clearAllMessages from messages table");
        E1().s(str);
        return Integer.valueOf(m10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Integer Y1(String str) {
        String[] strArr = {str, String.valueOf(f7.f.CLOSE.ordinal()), "KEY_WELCOME_DIALOG_ID"};
        int m10 = K().m("_id in (select m._id from messages m, dialogs d where d.target_id=? and d.state=? and d.dialog_id=m.dialogId or m.dialogId=?)", strArr);
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsMessages", "clearMessagesOfClosedConversations: removed: " + m10 + " where: " + "_id in (select m._id from messages m, dialogs d where d.target_id=? and d.state=? and d.dialog_id=m.dialogId or m.dialogId=?)" + ", whereArgs: " + Arrays.toString(strArr));
        E1().f(str);
        return Integer.valueOf(m10);
    }

    /* access modifiers changed from: private */
    public void Z0(long j10, String str, String str2, c7.b bVar, String str3) {
        long j11 = j10;
        String str4 = str2;
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsMessages", str4 + ": MessagingChatMessage was added. row id: " + j10 + ". Adding fileMessage to db.");
        String p10 = r.p(com.liveperson.infra.i.instance.getApplicationContext(), bVar.f(), str3);
        cVar.a("AmsMessages", str4 + ": preview image saved to location: " + p10);
        if (p10 != null) {
            u3 u3Var = new u3(p10, bVar.d(), (String) null, bVar.g(), j10);
            long longValue = n0.b().a().f28016g.T(j10, u3Var).d().longValue();
            cVar.a("AmsMessages", str4 + ": fileMessage was added to db. fileRowId = " + longValue);
            f fVar = this.f25831f;
            if (fVar != null) {
                fVar.j(str, j10, new u3(u3Var, longValue));
                return;
            }
            return;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Z1() {
        Cursor l10 = K().l("SELECT text FROM messages WHERE serverSequence =? AND dialogId =?", -5, "KEY_WELCOME_DIALOG_ID");
        if (l10 == null) {
            return null;
        }
        try {
            if (l10.moveToFirst()) {
                return n7.e.a(s9.m.VERSION_1, l10.getString(l10.getColumnIndex("text")));
            }
            l10.close();
            return null;
        } finally {
            l10.close();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ z3 a2(int i10) {
        Cursor i11 = K().i((String[]) null, "serverSequence =? AND dialogId =?", new String[]{String.valueOf(i10), "KEY_WELCOME_DIALOG_ID"}, (String) null, (String) null, (String) null);
        if (i11 == null) {
            return null;
        }
        try {
            if (i11.moveToFirst()) {
                return M1(i11);
            }
            i11.close();
            return null;
        } finally {
            i11.close();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ z3 b2(String str) {
        Cursor i10 = K().i((String[]) null, "eventId = ?", new String[]{str}, (String) null, (String) null, (String) null);
        if (i10 != null) {
            try {
                z3 M1 = M1(i10);
                i10.close();
                return M1;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
        } else if (i10 == null) {
            return null;
        } else {
            i10.close();
            return null;
        }
        throw th;
    }

    private void b3(String str) {
        Cursor i10 = K().i(new String[]{"MIN(timeStamp)", "MAX(timeStamp)"}, "dialogId = ?", new String[]{str}, (String) null, (String) null, (String) null);
        if (i10 != null) {
            try {
                if (i10.moveToFirst()) {
                    E1().a(i10.getLong(0), i10.getLong(1));
                }
            } finally {
                i10.close();
            }
        }
    }

    /* access modifiers changed from: private */
    public void c1(o3 o3Var) {
        t3 t3Var = new t3(n0.b().a());
        if (o3Var != null && o3Var.o() == f7.f.CLOSE && R1(o3Var.e())) {
            t3Var.e(o3Var.b(), o3Var, o3Var.a(), o3Var.d(), true, (com.liveperson.infra.g<Void, Exception>) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Long c2(String str) {
        Cursor i10;
        try {
            i10 = K().i(new String[]{"_id"}, "eventId = ?", new String[]{str}, (String) null, (String) null, (String) null);
            if (i10 != null) {
                Long valueOf = Long.valueOf(i10.getLong(i10.getColumnIndex("_id")));
                i10.close();
                return valueOf;
            }
            if (i10 != null) {
                i10.close();
            }
            return -1L;
        } catch (Exception e10) {
            u7.c.f17176a.e("AmsMessages", r7.a.ERR_00000087, "Exception while getting a rowId by eventId", e10);
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    /* access modifiers changed from: private */
    public static void d1(List<x3> list, List<h> list2) {
        boolean z10;
        for (x3 j10 : list) {
            z3 j11 = j10.j();
            if (z3.c.isConsumer(j11.t())) {
                for (h next : list2) {
                    if (Objects.equals(j11.b(), next.a())) {
                        int h10 = j11.h();
                        if ((next.c().contains(Integer.valueOf(j11.h())) || h10 <= next.b()) && j11.s().ordinal() < next.d().ordinal()) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            j11.x(next.d());
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean d2(String str) {
        Cursor l10;
        try {
            o7.b K = K();
            l10 = K.l("SELECT dialogId FROM messages WHERE dialogId= ? AND eventId = ? LIMIT 1", str, str + "-rm");
            if (l10 != null) {
                if (l10.moveToFirst()) {
                    Boolean valueOf = Boolean.valueOf(l10.getString(l10.getColumnIndex("dialogId")).equals(str));
                    l10.close();
                    return valueOf;
                }
            }
            if (l10 != null) {
                l10.close();
            }
        } catch (Exception e10) {
            u7.c.f17176a.q("AmsMessages", e10.getMessage(), e10);
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        return Boolean.FALSE;
        throw th;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2(String str) {
        String L = n0.b().a().L();
        String[] I1 = I1(str, L, String.valueOf(f7.c.CLOSE.ordinal()));
        String H1 = H1(L, z3.b.PENDING, z3.b.QUEUED);
        Cursor i10 = K().i((String[]) null, H1, I1, (String) null, (String) null, (String) null);
        if (i10 != null) {
            try {
                if (i10.getCount() != 0) {
                    if (i10.moveToFirst()) {
                        do {
                            z3 M1 = M1(i10);
                            M1.x(z3.b.ERROR);
                            i3(i10.getLong(i10.getColumnIndex("_id")), M1);
                        } while (i10.moveToNext());
                    }
                    i10.close();
                    ContentValues contentValues = new ContentValues();
                    z3.b bVar = z3.b.ERROR;
                    contentValues.put("status", Integer.valueOf(bVar.ordinal()));
                    int p10 = K().p(contentValues, H1, I1);
                    u7.c.f17176a.a("AmsMessages", String.format(Locale.ENGLISH, "Updated %d messages on DB with state %s", new Object[]{Integer.valueOf(p10), bVar}));
                }
            } finally {
                i10.close();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2() {
        u7.c.f17176a.a("AmsMessages", "removeCoBrowseMessage: Remove cobrowse messages from database");
        K().m("type=?", new String[]{String.valueOf(z3.c.COBROWSE.ordinal())});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h2(Boolean bool) {
        if (bool.booleanValue()) {
            u7.c.f17176a.i("AmsMessages", "removeLastOutboundMessage: Found welcome message dialog without welcome message. Add welcomeMessage listener.");
            this.f25827b = true;
        }
    }

    private void h3(String str) {
        Cursor i10 = K().i((String[]) null, "eventId = ?", new String[]{str}, (String) null, (String) null, (String) null);
        if (i10 != null) {
            try {
                if (i10.moveToFirst()) {
                    E1().r(m1((long) i10.getInt(i10.getColumnIndex("_id")), M1(i10), -1));
                }
            } finally {
                i10.close();
            }
        }
    }

    private Boolean i1(f7.g gVar) {
        Cursor l10;
        boolean z10 = false;
        try {
            boolean z11 = true;
            l10 = K().l("SELECT EXISTS(SELECT messages.timeStamp FROM messages INNER JOIN dialogs ON dialogs.dialog_id = messages.dialogId WHERE dialogs.state != " + f7.f.OPEN.ordinal() + " AND " + "dialogs" + "." + "dialog_type" + " = ?  ORDER BY " + "timeStamp" + " DESC LIMIT 1)", gVar.name());
            if (!l10.moveToFirst() || l10.getInt(0) != 1) {
                z11 = false;
            }
            l10.close();
            z10 = z11;
        } catch (Exception unused) {
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        return Boolean.valueOf(z10);
        throw th;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void i2() {
        Cursor i10;
        try {
            i10 = K().i((String[]) null, (String) null, (String[]) null, (String) null, (String) null, (String) null);
            if (i10.moveToFirst()) {
                int i11 = i10.getInt(i10.getColumnIndex("_id"));
                i10.moveToLast();
                int i12 = i10.getInt(i10.getColumnIndex("_id"));
                u7.c cVar = u7.c.f17176a;
                cVar.a("AmsMessages", "removeLastOutboundMessage: removing outbound message");
                int m10 = K().m("serverSequence=? AND dialogId=?", new String[]{String.valueOf(-5), "KEY_WELCOME_DIALOG_ID"});
                if (i11 == i12 && m10 > 0) {
                    cVar.a("AmsMessages", "removeLastOutboundMessage: Set welcomeMessage to be added");
                    this.f25827b = true;
                }
                if (m10 > 0) {
                    cVar.a("AmsMessages", "removeLastOutboundMessage: affectedRows > 0");
                    j0 j0Var = this.f25829d;
                    j0Var.W0((String) null, j0Var.z());
                }
            } else {
                this.f25829d.f28014e.L0().g(new m1(this)).c();
            }
            i10.close();
        } catch (Exception e10) {
            u7.c.f17176a.e("AmsMessages", r7.a.ERR_00000154, "Exception while removing last outbound message", e10);
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        return null;
        throw th;
    }

    private void i3(long j10, z3 z3Var) {
        E1().r(m1(j10, z3Var, -1));
    }

    /* access modifiers changed from: private */
    public boolean j1(long j10) {
        Cursor l10;
        try {
            boolean z10 = true;
            l10 = K().l("SELECT * FROM messages WHERE serverSequence != -5 AND serverSequence != -4 AND timeStamp >= ? LIMIT 1", Long.valueOf(j10));
            if (!l10.moveToFirst() || l10.getCount() <= 0) {
                z10 = false;
            }
            l10.close();
            return z10;
        } catch (Exception unused) {
            return false;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean j2() {
        boolean z10 = false;
        try {
            if (K().m("eventId = ? AND serverSequence = ?", new String[]{"KEY_WELCOME_DIALOG_ID-wm", String.valueOf(-4)}) > 0) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: j3 */
    public void s2(long j10) {
        z3 B1 = B1(j10);
        if (B1 != null) {
            E1().r(m1(j10, B1, -1));
        } else {
            u7.c.f17176a.d("AmsMessages", r7.a.ERR_00000088, "updateMessageByRowIdOnDbThread - message does not exist");
        }
    }

    /* access modifiers changed from: private */
    public boolean k1() {
        if (!this.f25834i) {
            this.f25834i = i1(f7.g.MAIN).booleanValue();
        }
        return this.f25834i;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(String str, long j10) {
        u3 X;
        String L = n0.b().a().L();
        String[] I1 = I1(str, L, String.valueOf(f7.c.OPEN.ordinal()));
        Cursor i10 = K().i((String[]) null, H1(L, z3.b.PENDING, z3.b.QUEUED), I1, (String) null, (String) null, (String) null);
        if (i10 != null) {
            try {
                if (i10.getCount() != 0) {
                    if (i10.moveToFirst()) {
                        ArrayList arrayList = new ArrayList();
                        Set<String> G = this.f25838m.G(str);
                        do {
                            z3 M1 = M1(i10);
                            String b10 = M1.b();
                            if (j10 > 0) {
                                if (System.currentTimeMillis() < M1.i() + TimeUnit.MINUTES.toMillis(j10)) {
                                    if (!G.contains(M1.c())) {
                                        u7.c cVar = u7.c.f17176a;
                                        cVar.a("AmsMessages", "Resend message: " + cVar.m(M1));
                                        long j11 = -1;
                                        if (z3.c.isImage(M1.t()) && (X = this.f25829d.f28016g.X(M1.d())) != null) {
                                            j11 = X.c();
                                        }
                                        this.f25829d.F0(M1.c(), b10, j11, M1.t(), false);
                                    }
                                }
                            }
                            u7.c cVar2 = u7.c.f17176a;
                            cVar2.a("AmsMessages", "Resend timeout - Set message to FAILED state,  resendMessageTimeout:" + j10 + ", message: " + cVar2.m(M1));
                            arrayList.add(M1.c());
                        } while (i10.moveToNext());
                        if (!arrayList.isEmpty()) {
                            q3(arrayList, z3.b.ERROR);
                        }
                    }
                    i10.close();
                }
            } finally {
                i10.close();
            }
        }
    }

    /* access modifiers changed from: private */
    public boolean l1() {
        if (!this.f25835j) {
            this.f25835j = i1(f7.g.POST_SURVEY).booleanValue();
        }
        return this.f25835j;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(String str, String str2, String str3) {
        Cursor cursor;
        String str4;
        String str5 = str;
        String str6 = str3;
        if (!TextUtils.isEmpty(str)) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsMessages", "Get all unread messages for target " + str5);
            String format = String.format("select m.%s, c.%s, c.%s from %s m, %s c where c.%s>? and c.%s=? and m.%s =? and m.%s=c.%s and m.%s >= '0' and m.%s != ?", new Object[]{"serverSequence", "dialog_id", "conversation_id", "messages", "dialogs", RemoteConfigConstants.ResponseFieldKey.STATE, "target_id", "status", "dialogId", "dialog_id", "serverSequence", "originatorId"});
            cursor = K().l(format, Integer.valueOf(f7.c.LOCKED.ordinal()), str5, Integer.valueOf(z3.b.RECEIVED.ordinal()), str2);
        } else if (!TextUtils.isEmpty(str3)) {
            u7.c cVar2 = u7.c.f17176a;
            cVar2.a("AmsMessages", "Get all unread messages for brand " + str6);
            String format2 = String.format("select m.%s, c.%s, c.%s  from %s m, %s c where c.%s=? and c.%s>? and m.%s =? and m.%s=c.%s and m.%s >= '0' and m.%s != ?", new Object[]{"serverSequence", "dialog_id", "conversation_id", "messages", "dialogs", com.liveperson.infra.i.KEY_BRAND_ID, RemoteConfigConstants.ResponseFieldKey.STATE, "status", "dialogId", "dialog_id", "serverSequence", "originatorId"});
            cursor = K().l(format2, str6, Integer.valueOf(f7.c.LOCKED.ordinal()), Integer.valueOf(z3.b.RECEIVED.ordinal()), str2);
        } else {
            cursor = null;
        }
        if (cursor != null && !cursor.moveToFirst()) {
            String str7 = null;
            String str8 = null;
            if (!TextUtils.isEmpty(str)) {
                str8 = String.format("select m.%s, c.%s, c.%s  from %s m, %s c where c.%s=? and c.%s=? and m.%s =? and m.%s=c.%s and m.%s >= '0' and m.%s != ?", new Object[]{"serverSequence", "dialog_id", "conversation_id", "messages", "dialogs", "target_id", RemoteConfigConstants.ResponseFieldKey.STATE, "status", "dialogId", "dialog_id", "serverSequence", "originatorId"});
                str7 = str5;
            } else if (!TextUtils.isEmpty(str3)) {
                str8 = String.format("select m.%s, c.%s, c.%s  from %s m, %s c where c.%s=? and c.%s=? and m.%s =? and m.%s=c.%s and m.%s >= '0' and m.%s != ?", new Object[]{"serverSequence", "dialog_id", "conversation_id", "messages", "dialogs", com.liveperson.infra.i.KEY_BRAND_ID, RemoteConfigConstants.ResponseFieldKey.STATE, "status", "dialogId", "dialog_id", "serverSequence", "originatorId"});
                str7 = str6;
            }
            cursor = K().l(str8, str7, Integer.valueOf(f7.c.CLOSE.ordinal()), Integer.valueOf(z3.b.RECEIVED.ordinal()), str2);
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        if (cursor != null) {
            try {
                if (cursor.moveToFirst()) {
                    do {
                        String string = cursor.getString(cursor.getColumnIndex("dialog_id"));
                        hashMap2.put(string, cursor.getString(cursor.getColumnIndex("conversation_id")));
                        List list = (List) hashMap.get(string);
                        if (list == null) {
                            list = new ArrayList();
                            hashMap.put(string, list);
                        }
                        list.add(Integer.valueOf(cursor.getInt(cursor.getColumnIndex("serverSequence"))));
                    } while (cursor.moveToNext());
                }
                cursor.close();
                for (String str9 : hashMap.keySet()) {
                    u7.c cVar3 = u7.c.f17176a;
                    cVar3.a("AmsMessages", "Send a read ack to the server for dialog id " + str9 + " on the following sequences: " + hashMap.get(str9));
                    String str10 = (String) hashMap2.get(str9);
                    String g10 = this.f25829d.f28011b.g(str6);
                    if (!TextUtils.isEmpty(str)) {
                        str4 = str5;
                    } else {
                        str4 = str6;
                    }
                    new za.e(g10, str4, str9, str10, (List) hashMap.get(str9)).execute();
                }
            } catch (Throwable th2) {
                cursor.close();
                throw th2;
            }
        }
    }

    @NonNull
    private x3 m1(long j10, @NonNull z3 z3Var, long j11) {
        String str;
        u3 u3Var;
        if (j10 > 0) {
            z3Var.w(j10);
        }
        a4 P1 = P1(z3Var.g());
        String str2 = "";
        if (P1 == null) {
            str = str2;
        } else {
            str = P1.a();
        }
        if (P1 != null) {
            str2 = P1.h();
        }
        if (j11 != -1) {
            u3Var = this.f25829d.f28016g.b0(j11);
        } else {
            u3Var = this.f25829d.f28016g.X(j10);
        }
        x3 x3Var = new x3(z3Var, str, u3Var);
        x3Var.n(str2);
        return x3Var;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean m2(long j10, String str) {
        Cursor l10 = K().l("SELECT * FROM messages WHERE serverSequence=? AND timeStamp=? AND dialogId=?", -7, Long.valueOf(j10), str);
        if (l10 != null) {
            try {
                if (l10.moveToFirst()) {
                    return Boolean.TRUE;
                }
                l10.close();
            } finally {
                l10.close();
            }
        }
        return Boolean.FALSE;
    }

    /* access modifiers changed from: private */
    public q7.d n1(String str, z3.b bVar, int i10) {
        ContentValues contentValues = new ContentValues();
        StringBuilder sb2 = new StringBuilder();
        contentValues.put("status", Integer.valueOf(bVar.ordinal()));
        String[] strArr = {String.valueOf(str), String.valueOf(bVar.ordinal()), String.valueOf(i10), String.valueOf(-1)};
        sb2.append("dialogId");
        sb2.append(" =? AND ");
        sb2.append("(");
        sb2.append("status");
        sb2.append(" < ? ");
        sb2.append(" OR ");
        sb2.append("status");
        sb2.append(" == ");
        sb2.append(z3.b.OFFLINE.ordinal());
        sb2.append(")");
        sb2.append(" AND ");
        sb2.append("serverSequence");
        sb2.append(" <=? AND ");
        sb2.append("serverSequence");
        sb2.append(" >? ");
        return new q7.d(contentValues, sb2.toString(), strArr);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n2(z3.b bVar, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", Integer.valueOf(bVar.ordinal()));
        int p10 = K().p(contentValues, "dialogId = ? ", new String[]{str});
        u7.c.f17176a.a("AmsMessages", String.format(Locale.ENGLISH, "Updated %d messages on DB with state %s", new Object[]{Integer.valueOf(p10), bVar}));
        b3(str);
    }

    /* access modifiers changed from: private */
    public h o1(String str, int[] iArr, z3.b bVar, int i10, ContentValues contentValues, StringBuilder sb2, String[] strArr, List<Integer> list) {
        contentValues.put("status", Integer.valueOf(bVar.ordinal()));
        strArr[0] = String.valueOf(str);
        strArr[1] = String.valueOf(bVar.ordinal());
        sb2.append("dialogId");
        sb2.append(" =? AND ");
        sb2.append("status");
        sb2.append(" <?  AND ");
        sb2.append("serverSequence");
        sb2.append(" in (");
        TreeSet treeSet = new TreeSet();
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11 + 2] = String.valueOf(iArr[i11]);
            sb2.append("?");
            if (list.contains(Integer.valueOf(iArr[i11]))) {
                treeSet.add(Integer.valueOf(iArr[i11]));
            }
            if (i11 != i10 - 1) {
                sb2.append(",");
            }
        }
        sb2.append(")");
        return new h(str, treeSet, bVar, -1, (a) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(boolean z10) {
        if (z10) {
            E1().q();
        } else {
            E1().o();
        }
    }

    private void o3(boolean z10, String str, int i10, int i11) {
        long O1 = O1(str, i10);
        long O12 = O1(str, i11);
        if (O1 > O12) {
            long j10 = O12;
            O12 = O1;
            O1 = j10;
        }
        if (z10) {
            u7.c.f17176a.a("AmsMessages", "updateMessages first notification event. onQueryMessagesResult ");
            E1().e(O1, O12);
            return;
        }
        u7.c.f17176a.a("AmsMessages", "updateMessages NOT first notification event. onUpdateMessages ");
        E1().a(O1, O12);
    }

    private void p1() {
        if (this.f25827b) {
            this.f25827b = false;
            E1().i();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void p2(long j10, long j11) {
        z3 B1 = B1(j10);
        if (B1 == null) {
            B1 = C1(j11);
        }
        E1().r(m1(j10, B1, j11));
        return null;
    }

    @NonNull
    private StringBuilder q1() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("select ");
        sb2.append("messages");
        sb2.append("._id, serverSequence,text,contentType,dialogId,type,status,");
        sb2.append("messages");
        sb2.append(".eventId,");
        sb2.append("messages");
        sb2.append(".");
        sb2.append("encryptVer");
        sb2.append(" AS ");
        sb2.append("message_encryptVer");
        sb2.append(",");
        sb2.append("users");
        sb2.append(".");
        sb2.append("encryptVer");
        sb2.append(" AS ");
        sb2.append("user_encryptVer");
        sb2.append(",");
        sb2.append("nickname");
        sb2.append(",");
        sb2.append("messages");
        sb2.append(".originatorId,timeStamp,messages.encryptVer,");
        sb2.append("description,firstName,lastName,phoneNumber,userType,email,profileImage,coverImage from ");
        sb2.append("messages");
        sb2.append(" left join ");
        sb2.append("dialogs");
        sb2.append(" on ");
        sb2.append("messages");
        sb2.append(".");
        sb2.append("dialogId");
        sb2.append("=");
        sb2.append("dialogs");
        sb2.append(".");
        sb2.append("dialog_id");
        sb2.append(" left join ");
        sb2.append("users");
        sb2.append(" on ");
        sb2.append("messages");
        sb2.append(".");
        sb2.append("originatorId");
        sb2.append("=");
        sb2.append("users");
        sb2.append(".");
        sb2.append("originatorId");
        return sb2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void q2(z3 z3Var) {
        try {
            String[] strArr = {String.valueOf(-5), "KEY_WELCOME_DIALOG_ID"};
            if (K().p(n7.g.a(s1(z3Var)), "serverSequence =? AND dialogId =?", strArr) > 0) {
                K2(z3Var, (String) null);
            }
        } catch (Exception e10) {
            u7.c.f17176a.e("AmsMessages", r7.a.ERR_00000153, "Exception updating last outbound message", e10);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public ContentValues r1(z3 z3Var) {
        ContentValues s12 = s1(z3Var);
        s12.put("eventId", z3Var.c());
        return s12;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void r2(String str, long j10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("dialogId", str);
        int p10 = K().p(contentValues, "_id=? ", new String[]{String.valueOf(j10)});
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsMessages", "updateMessageDialogServerIdAndTime , rowId to update = " + j10 + ", updated = " + p10);
        s2(j10);
        return null;
    }

    /* access modifiers changed from: private */
    public ContentValues s1(z3 z3Var) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("serverSequence", Integer.valueOf(z3Var.h()));
        contentValues.put("dialogId", z3Var.b());
        contentValues.put("encryptVer", Integer.valueOf(n7.f.n().ordinal()));
        contentValues.put("text", z3Var.e());
        contentValues.put("contentType", z3Var.a());
        contentValues.put(SessionDescription.ATTR_TYPE, Integer.valueOf(z3Var.t().ordinal()));
        contentValues.put("status", Integer.valueOf(z3Var.s().ordinal()));
        contentValues.put("timeStamp", Long.valueOf(z3Var.i()));
        contentValues.put("originatorId", z3Var.g());
        contentValues.put(TtmlNode.TAG_METADATA, z3Var.f());
        return contentValues;
    }

    private void s3(String str, long j10) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsMessages", "Reorder masked message for offline message: " + str);
        ContentValues contentValues = new ContentValues();
        contentValues.put("timeStamp", Long.valueOf(j10));
        String[] strArr = {str + "-mm"};
        int p10 = K().p(contentValues, "eventId = ?", strArr);
        cVar.a("AmsMessages", "Reordering of masked message finished. Rows count: " + p10 + ", args: " + Arrays.toString(strArr));
    }

    /* access modifiers changed from: private */
    @NonNull
    public ContentValues t1(z3 z3Var, Cursor cursor, boolean z10) {
        z3 M1 = M1(cursor);
        ContentValues contentValues = new ContentValues();
        if (M1.i() >= z3Var.i() || !z10) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsMessages", "Skip update message timestamp, old val: " + M1.i() + " , new val: " + z3Var.i());
        } else {
            contentValues.put("timeStamp", Long.valueOf(z3Var.i()));
            u7.c.f17176a.a("AmsMessages", "Start updating message timestamp. Event id: " + z3Var.c() + "\nUpdate message timestamp, old val: " + M1.i() + " , new val: " + z3Var.i());
        }
        if (z3Var.s().ordinal() == M1.s().ordinal() || !z3.b.validChange(M1.s(), z3Var.s())) {
            u7.c cVar2 = u7.c.f17176a;
            cVar2.a("AmsMessages", "Skip update message state, old val: " + z3Var.s() + " , new val: " + M1.s());
        } else {
            contentValues.put("status", Integer.valueOf(z3Var.s().ordinal()));
        }
        if (z3Var.h() != M1.h()) {
            contentValues.put("serverSequence", Integer.valueOf(z3Var.h()));
        } else {
            u7.c cVar3 = u7.c.f17176a;
            cVar3.a("AmsMessages", "Skip update message server sequence, old val: " + z3Var.h() + " , new val: " + M1.h());
        }
        if (z3Var.h() == -4 && !z3Var.e().equals(M1.e())) {
            contentValues.put("text", z3Var.e());
        }
        return contentValues;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(z3.b bVar, long j10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", Integer.valueOf(bVar.ordinal()));
        int p10 = K().p(contentValues, "_id=? ", new String[]{String.valueOf(j10)});
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsMessages", "updateMessageState , rowId to update = " + j10 + ", updated = " + p10);
        s2(j10);
    }

    private void t3(long j10, @Nullable String str) {
        Cursor i10;
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.valueOf(9223372036854775805L));
        arrayList.add(String.valueOf(-4));
        String str2 = "timeStamp = ? AND serverSequence = ?";
        if (str != null) {
            str2 = str2 + " AND eventId = ?";
            arrayList.add(str + "-wm");
        }
        String[] strArr = {"eventId"};
        String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
        try {
            i10 = K().i(strArr, str2, strArr2, (String) null, (String) null, (String) null);
            if (i10 != null) {
                if (i10.moveToFirst()) {
                    if (i10.getCount() >= 1) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("timeStamp", Long.valueOf(j10));
                        String string = i10.getString(i10.getColumnIndex("eventId"));
                        if (K().p(contentValues, str2, strArr2) > 0) {
                            E1().t(string, j10);
                        }
                        i10.close();
                        return;
                    }
                }
            }
            if (i10 != null) {
                i10.close();
                return;
            }
            return;
        } catch (Throwable th2) {
            u7.c.f17176a.b("AmsMessages", "Failed to update offline message", th2);
            return;
        }
        throw th;
    }

    private Cursor u1(String str) {
        return K().l("SELECT * FROM conversations WHERE conversation_id =? LIMIT 1", str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(z3.b bVar, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", Integer.valueOf(bVar.ordinal()));
        int p10 = K().p(contentValues, "eventId=?", new String[]{str});
        u7.c.f17176a.a("AmsMessages", String.format(Locale.ENGLISH, "Updated %d messages on DB with state %s, eventId: %s", new Object[]{Integer.valueOf(p10), bVar, str}));
        h3(str);
    }

    /* access modifiers changed from: private */
    public synchronized List<Integer> v1(String str, int[] iArr) {
        Cursor l10;
        try {
            l10 = K().l("SELECT serverSequence FROM messages WHERE dialogId = \"" + str + "\" AND " + SessionDescription.ATTR_TYPE + " = " + z3.c.CONTROLLER_SYSTEM.ordinal() + " AND " + "serverSequence" + " IN (" + Q1(iArr) + ")", new Object[0]);
            if (!l10.moveToFirst() || l10.getCount() <= 0) {
                List<Integer> emptyList = Collections.emptyList();
                l10.close();
                return emptyList;
            }
            ArrayList arrayList = new ArrayList();
            do {
                arrayList.add(Integer.valueOf(l10.getInt(0)));
            } while (l10.moveToNext());
            l10.close();
            return arrayList;
        } catch (Exception e10) {
            u7.c.f17176a.q("AmsMessages", "getDBMessagesFromController produces error", e10);
            return Collections.emptyList();
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void v2(String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("dialogId", str);
        synchronized (this.f25837l) {
            int p10 = K().p(contentValues, "dialogId =? ", new String[]{str2});
            b3(str);
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsMessages", "updateMessagesConversationServerID , updatedRows = " + p10);
        }
        return null;
    }

    private String w1(String str, int i10) {
        Cursor l10 = K().l("SELECT eventId FROM messages WHERE dialogId =? AND serverSequence =? ", str, Integer.valueOf(i10));
        String str2 = null;
        if (l10 != null) {
            try {
                if (l10.moveToFirst()) {
                    str2 = l10.getString(l10.getColumnIndex("eventId"));
                }
            } finally {
                l10.close();
            }
        }
        return str2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(ArrayList arrayList, z3.b bVar) {
        if (arrayList == null || arrayList.isEmpty()) {
            u7.c.f17176a.a("AmsMessages", "updateMessagesState - Skip updated messages , eventID is empty. messageState = " + bVar);
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", Integer.valueOf(bVar.ordinal()));
        StringBuilder sb2 = new StringBuilder(" IN (?");
        for (int i10 = 1; i10 < arrayList.size(); i10++) {
            sb2.append(",?");
        }
        sb2.append(")");
        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        u7.c.f17176a.a("AmsMessages", String.format(Locale.ENGLISH, "Updated %d messages on DB with state %s, eventId: %s", new Object[]{Integer.valueOf(K().p(contentValues, "eventId" + sb2.toString(), strArr)), bVar, arrayList}));
        for (String h32 : strArr) {
            h3(h32);
        }
    }

    /* access modifiers changed from: private */
    public void w3(String str, int i10, long j10) {
        z1(i10).g(new z1(this, str, j10, i10)).c();
    }

    /* access modifiers changed from: private */
    @NonNull
    public synchronized Long x1() {
        Cursor P2;
        long j10;
        long j11 = this.f25836k.get();
        if (j11 != Long.MAX_VALUE) {
            return Long.valueOf(j11);
        }
        try {
            P2 = P2();
            if (P2.moveToFirst()) {
                j10 = P2.getLong(P2.getColumnIndex("timeStamp"));
            } else {
                j10 = Long.MAX_VALUE;
            }
            this.f25836k.compareAndSet(Long.MAX_VALUE, j10);
            Long valueOf = Long.valueOf(j10);
            P2.close();
            return valueOf;
        } catch (Exception e10) {
            u7.c.f17176a.l("AmsMessages", u7.b.QUICK_REPLIES, "Receive last message produces error", e10);
            return Long.MAX_VALUE;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(ArrayList arrayList, String str) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            e7.a aVar = (e7.a) it.next();
            j jVar = aVar.f18395d;
            if (jVar == null || jVar.f18032a == j.b.AcceptStatusEvent) {
                u7.c.f17176a.i("AmsMessages", "updateMultipleMessages: Ignore messages with empty or are of type AcceptStatusEvent");
            } else {
                c7.a aVar2 = null;
                c7.a aVar3 = jVar.f18034c;
                if (aVar3 != null) {
                    aVar2 = aVar3;
                }
                if (aVar2 == null || (aVar2.c() == a.C0250a.TEXT && TextUtils.isEmpty(aVar2.a()))) {
                    u7.c cVar = u7.c.f17176a;
                    r7.a aVar4 = r7.a.ERR_0000007C;
                    cVar.d("AmsMessages", aVar4, "updateMultipleMessages: Text message received in query messages is empty :| shouldn't happen! dialogId = " + str + " , sequence = " + aVar.f18392a);
                } else {
                    String valueOf = String.valueOf(aVar.f18392a);
                    ContentValues contentValues = new ContentValues();
                    s9.m a10 = n7.f.f17122g.a();
                    contentValues.put("encryptVer", Integer.valueOf(a10.ordinal()));
                    contentValues.put("text", n7.e.b(a10, aVar2.a()));
                    u7.c cVar2 = u7.c.f17176a;
                    cVar2.a("AmsMessages", "updateMultipleMessages: Updating message with sequence: " + valueOf);
                    K().p(contentValues, "dialogId = ? AND serverSequence = ?", new String[]{str, valueOf});
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public q7.d x3(String str, long j10) {
        String[] strArr = {str + "-wm", str};
        ContentValues contentValues = new ContentValues();
        contentValues.put("timeStamp", Long.valueOf(N1(str, j10)));
        return new q7.d(contentValues, "eventId =? AND dialogId =? ", strArr);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void y2(ArrayList arrayList, String str) {
        if (arrayList == null) {
            return null;
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsMessages", "updateMultipleMessages: Start updating messages for dialogId = " + str);
        o7.g.b(new y1(this, arrayList, str));
        return null;
    }

    /* access modifiers changed from: private */
    public ContentValues y3(ContentValues contentValues, z3 z3Var) {
        ContentValues contentValues2 = new ContentValues(contentValues);
        contentValues2.put("eventId", z3Var.c());
        return contentValues2;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Void z2() {
        return null;
    }

    public void A() {
        this.f25831f = null;
    }

    public o7.e<z3> A1(String str) {
        if (!TextUtils.isEmpty(str)) {
            return new o7.e<>(new n2(this, str));
        }
        u7.c.f17176a.p("AmsMessages", "getMessageByEventId - eventId is empty");
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0063 A[SYNTHETIC, Splitter:B:13:0x0063] */
    @androidx.annotation.Nullable
    /* renamed from: C2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.ArrayList<gb.x3> e2(gb.r2.g r11, java.lang.String r12, int r13, long r14, long r16) {
        /*
            r10 = this;
            r8 = r10
            r0 = r12
            r3 = r13
            u7.c r1 = u7.c.f17176a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Loading "
            r2.append(r4)
            r2.append(r13)
            java.lang.String r4 = " messages by "
            r2.append(r4)
            r4 = r11
            r2.append(r11)
            java.lang.String r2 = r2.toString()
            java.lang.String r5 = "AmsMessages"
            r1.a(r5, r2)
            int[] r1 = gb.r2.e.f25862e
            int r2 = r11.ordinal()
            r1 = r1[r2]
            r2 = 1
            r9 = 0
            if (r1 == r2) goto L_0x0042
            r2 = 2
            if (r1 == r2) goto L_0x003d
            r2 = 3
            if (r1 == r2) goto L_0x0038
            r1 = r9
            goto L_0x004d
        L_0x0038:
            android.database.Cursor r0 = r10.H2(r12, r13)
            goto L_0x004c
        L_0x003d:
            android.database.Cursor r0 = r10.G2(r12, r13)
            goto L_0x004c
        L_0x0042:
            r1 = r10
            r2 = r12
            r3 = r13
            r4 = r14
            r6 = r16
            android.database.Cursor r0 = r1.I2(r2, r3, r4, r6)
        L_0x004c:
            r1 = r0
        L_0x004d:
            sa.j0 r0 = r8.f25829d
            java.lang.String r0 = r0.z()
            sa.n0 r2 = sa.n0.b()
            sa.j0 r2 = r2.a()
            cb.a r2 = r2.f28011b
            boolean r2 = r2.p(r0)
            if (r1 == 0) goto L_0x009b
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ all -> 0x0096 }
            int r3 = r1.getCount()     // Catch:{ all -> 0x0096 }
            r9.<init>(r3)     // Catch:{ all -> 0x0096 }
            boolean r3 = r1.moveToFirst()     // Catch:{ all -> 0x0096 }
            if (r3 == 0) goto L_0x0092
        L_0x0072:
            gb.x3 r3 = new gb.x3     // Catch:{ all -> 0x0096 }
            r3.<init>((android.database.Cursor) r1)     // Catch:{ all -> 0x0096 }
            if (r2 == 0) goto L_0x0089
            int r4 = x7.a.f18884a     // Catch:{ all -> 0x0096 }
            boolean r4 = m7.b.b(r4)     // Catch:{ all -> 0x0096 }
            if (r4 == 0) goto L_0x0089
            gb.x3 r3 = r10.E2(r0, r3)     // Catch:{ all -> 0x0096 }
            r9.add(r3)     // Catch:{ all -> 0x0096 }
            goto L_0x008c
        L_0x0089:
            r9.add(r3)     // Catch:{ all -> 0x0096 }
        L_0x008c:
            boolean r3 = r1.moveToNext()     // Catch:{ all -> 0x0096 }
            if (r3 != 0) goto L_0x0072
        L_0x0092:
            r1.close()
            goto L_0x009b
        L_0x0096:
            r0 = move-exception
            r1.close()
            throw r0
        L_0x009b:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: gb.r2.e2(gb.r2$g, java.lang.String, int, long, long):java.util.ArrayList");
    }

    public o7.e<ArrayList<x3>> E(g gVar, String str, int i10, long j10, long j11) {
        return new o7.e<>(new o2(this, gVar, str, i10, j10, j11));
    }

    public nb.d F1() {
        return this.f25838m;
    }

    public a4 I(String str) {
        return this.f25829d.f28015f.Y(str).d();
    }

    public void J2(a4 a4Var) {
        E1().k(a4Var);
    }

    public void K2(z3 z3Var, @Nullable String str) {
        d4 i10;
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsMessages", "prepareWelcomeMessageMetadata");
        try {
            JSONObject jSONObject = new JSONObject();
            if (z3Var.h() == -5) {
                jSONObject.put(SessionDescription.ATTR_TYPE, "Proactive");
            } else {
                jSONObject.put(SessionDescription.ATTR_TYPE, "WelcomeMessage");
            }
            JSONObject jSONObject2 = new JSONObject();
            if (z3Var.t() == z3.c.AGENT_STRUCTURED_CONTENT) {
                jSONObject2.put(SessionDescription.ATTR_TYPE, "RichContentEvent");
                jSONObject2.put("content", new JSONObject(z3Var.e()));
            } else {
                jSONObject2.put(SessionDescription.ATTR_TYPE, "ContentEvent");
                jSONObject2.put("contentType", "text/plain");
                jSONObject2.put(WebComponentsConstants.StarsWebConstants.MESSAGE, z3Var.e());
            }
            String z10 = this.f25829d.z();
            JSONObject jSONObject3 = null;
            if (str != null && r.E(str)) {
                jSONObject3 = new JSONObject(str);
            } else if (z3Var.h() != -5 && !TextUtils.isEmpty(z10) && (i10 = this.f25829d.f28012c.i(z10)) != null && i10.g()) {
                JSONObject jSONObject4 = new JSONObject(i10.e());
                cVar.a("AmsMessages", "welcomeMessage QuickReply is visible");
                jSONObject3 = jSONObject4;
            }
            if (jSONObject3 != null) {
                jSONObject2.put("quickReplies", jSONObject3);
            }
            jSONObject.put(DataLayer.EVENT_KEY, jSONObject2);
            this.f25829d.W0(jSONObject.toString(), z10);
        } catch (JSONException e10) {
            u7.c.f17176a.e("AmsMessages", r7.a.ERR_0000016B, "Failed to prepare metadata of welcomeMessage", e10);
        }
    }

    public o7.e<Long> L1(String str) {
        if (!TextUtils.isEmpty(str)) {
            return new o7.e<>(new p1(this, str));
        }
        u7.c.f17176a.p("AmsMessages", "getRowIdByEventId - eventId is empty");
        return null;
    }

    public void L2(String str) {
        E1().s(str);
    }

    public o7.e<Void> M2() {
        return new o7.e<>(new u1(this));
    }

    public o7.e<Boolean> N2() {
        return new o7.e<>(new j1(this));
    }

    public void Q2(String str) {
        D2(str);
        o7.g.b(new e2(this, str, (long) m7.b.g(x7.e.sendingMessageTimeoutInMinutes)));
    }

    public void R2(String str, String str2, String str3) {
        o7.g.b(new t1(this, str2, str3, str));
    }

    public o7.e<Boolean> T1(String str) {
        if (!TextUtils.isEmpty(str)) {
            return new o7.e<>(new g2(this, str));
        }
        u7.c.f17176a.p("AmsMessages", "getResolveMessageForDialog - dialogId is empty");
        return null;
    }

    public void T2(v3 v3Var, f7.e eVar) {
        if (v3Var == null) {
            u7.c.f17176a.p("AmsMessages", "form not found!");
        } else {
            new za.e(this.f25829d.f28011b.g(v3Var.j()), v3Var.j(), v3Var.b(), v3Var.a(), v3Var.i(), eVar).execute();
        }
    }

    public void X2(z3 z3Var, n8.b bVar, f.a aVar) {
        E1().d(m1(-1, z3Var, -1), bVar, aVar);
    }

    public void Y2() {
        this.f25839n.e();
    }

    public o7.e<Boolean> Z2(String str, long j10) {
        return new o7.e<>(new h2(this, j10, str));
    }

    public o7.e<Long> a1(z3 z3Var, boolean z10) {
        return new o7.e<>(new w1(this, z3Var, z10));
    }

    public void a3(String str) {
        b3(str);
    }

    public void b(String str) {
        if (m7.b.b(x7.a.lp_pusher_clear_badge_count)) {
            new ab.b(this.f25829d, str, (com.liveperson.infra.g<List<String>, Exception>) null).execute();
        }
    }

    public o7.e<Void> b1(ArrayList<e7.a> arrayList, o3 o3Var, String str, String str2, String str3, String str4, String str5, long j10, boolean z10, boolean z11) {
        return new o7.e<>(new c(arrayList, j10, str4, str, str3, str2, z11, o3Var, z10, str5));
    }

    public void c3(String str, z3.b bVar) {
        o7.g.b(new k1(this, bVar, str));
    }

    public void d3(boolean z10) {
        o7.g.b(new x1(this, z10));
    }

    public boolean e() {
        return this.f25831f != null;
    }

    public void e1() {
    }

    public o7.e<Void> e3(long j10, long j11) {
        return new o7.e<>(new o1(this, j10, j11));
    }

    public o7.e<Integer> f1(String str) {
        return new o7.e<>(new k2(this, str));
    }

    public void f3(boolean z10) {
        E1().l(z10);
    }

    public o7.e<Integer> g1(String str) {
        return new o7.e<>(new l1(this, str));
    }

    public o7.e<Void> g3(z3 z3Var) {
        return new o7.e<>(new b2(this, z3Var));
    }

    public void h1() {
        this.f25829d.W0((String) null, this.f25829d.z());
    }

    public synchronized d4 i(String str) {
        if (this.f25833h == null) {
            this.f25833h = d4.i(str);
        }
        return this.f25833h;
    }

    public o7.e<Void> k3(long j10, String str) {
        return new o7.e<>(new c2(this, str, j10));
    }

    public void l(f fVar, g gVar, String str) {
        this.f25831f = fVar;
        int c10 = fVar.c();
        p1();
        o7.g.b(new m2(this, gVar, str, c10));
    }

    public void l3(long j10) {
        if (j10 < 0) {
            u7.c cVar = u7.c.f17176a;
            cVar.p("AmsMessages", "updateMessageFileChanged cannot be lower than zero! " + j10);
            return;
        }
        o7.g.b(new a2(this, j10));
    }

    public void m() {
        o7.g.b(new s1(this));
    }

    public void m3(long j10, z3.b bVar) {
        o7.g.b(new f2(this, bVar, j10));
    }

    public void n3(String str, z3.b bVar) {
        o7.g.b(new r1(this, bVar, str));
    }

    public o7.e<Void> p3(String str, String str2) {
        return new o7.e<>(new v1(this, str, str2));
    }

    public void q3(ArrayList<String> arrayList, z3.b bVar) {
        o7.g.b(new l2(this, arrayList, bVar));
    }

    public void r() {
        u7.c.f17176a.a("AmsMessages", "resetQuickRepliesMessageHolder: resetting QuickRepliesMessageHolder");
        this.f25833h = null;
    }

    public o7.e<Void> r3(ArrayList<e7.a> arrayList, String str) {
        return new o7.e<>(new q1(this, arrayList, str));
    }

    public o7.e<Void> u3() {
        return new o7.e<>(new n1());
    }

    public void v3(String str, long j10) {
        o7.g.b(new q2(this, j10, str));
    }

    public String x(String str) {
        return this.f25829d.Q(str);
    }

    public o7.e<String> y1() {
        return new o7.e<>(new p2(this));
    }

    public o7.e<z3> z1(int i10) {
        return new o7.e<>(new i2(this, i10));
    }
}
