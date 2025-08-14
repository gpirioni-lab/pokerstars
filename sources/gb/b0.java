package gb;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bb.u;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.liveperson.infra.i;
import f7.a;
import f7.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import o7.e;
import o7.g;
import s9.a0;
import s9.m;
import sa.j0;
import x8.o;

public class b0 extends o7.a implements ya.a {

    /* renamed from: b  reason: collision with root package name */
    protected final j0 f25467b;

    /* renamed from: c  reason: collision with root package name */
    private final w7.b f25468c;

    /* renamed from: d  reason: collision with root package name */
    private Map<String, e3> f25469d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private Map<String, e3> f25470e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    private s9.j0<Long> f25471f = new s9.j0<>();

    /* renamed from: g  reason: collision with root package name */
    private u f25472g;

    /* renamed from: h  reason: collision with root package name */
    private HashSet<String> f25473h = new HashSet<>();

    /* renamed from: i  reason: collision with root package name */
    private final nb.a f25474i;

    class a implements e.b<Integer> {

        /* renamed from: a  reason: collision with root package name */
        String f25475a = "target_id=? and state=?";

        /* renamed from: b  reason: collision with root package name */
        String[] f25476b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f25477c;

        a(String str) {
            this.f25477c = str;
            this.f25476b = new String[]{str, String.valueOf(f7.c.CLOSE.ordinal())};
        }

        /* renamed from: b */
        public Integer a() {
            return Integer.valueOf(b0.this.K().m(this.f25475a, this.f25476b));
        }
    }

    class b implements e.b<Integer> {

        /* renamed from: a  reason: collision with root package name */
        String f25479a = "target_id=?";

        /* renamed from: b  reason: collision with root package name */
        String[] f25480b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f25481c;

        b(String str) {
            this.f25481c = str;
            this.f25480b = new String[]{str};
        }

        /* renamed from: b */
        public Integer a() {
            return Integer.valueOf(b0.this.K().m(this.f25479a, this.f25480b));
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f25483a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                f7.h[] r0 = f7.h.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f25483a = r0
                f7.h r1 = f7.h.URGENT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f25483a     // Catch:{ NoSuchFieldError -> 0x001d }
                f7.h r1 = f7.h.NORMAL     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: gb.b0.c.<clinit>():void");
        }
    }

    public b0(j0 j0Var) {
        super("conversations");
        this.f25467b = j0Var;
        this.f25472g = new u(j0Var);
        this.f25468c = w7.b.e();
        this.f25474i = new mb.a(this);
    }

    private static ContentValues A0(e3 e3Var) {
        int i10;
        int i11;
        ContentValues contentValues = new ContentValues();
        contentValues.put("conversation_id", e3Var.c());
        contentValues.put(i.KEY_BRAND_ID, e3Var.a());
        contentValues.put("target_id", e3Var.k());
        int i12 = -1;
        if (e3Var.i() != null) {
            i10 = e3Var.i().ordinal();
        } else {
            i10 = -1;
        }
        contentValues.put(RemoteConfigConstants.ResponseFieldKey.STATE, Integer.valueOf(i10));
        if (e3Var.d() != null) {
            i11 = e3Var.d().ordinal();
        } else {
            i11 = -1;
        }
        contentValues.put("ttr_type", Integer.valueOf(i11));
        contentValues.put("request_id", Long.valueOf(e3Var.g()));
        if (e3Var.b() != null) {
            i12 = e3Var.b().ordinal();
        }
        contentValues.put("close_reason", Integer.valueOf(i12));
        contentValues.put("start_timestamp", Long.valueOf(e3Var.h()));
        contentValues.put("end_timestamp", Long.valueOf(e3Var.e()));
        contentValues.put("csat_status", Integer.valueOf(e3Var.o().getValue()));
        contentValues.put("unread_msg_count", Integer.valueOf(e3Var.l()));
        return contentValues;
    }

    private static void A1(e3 e3Var, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("CONVERSATION_TARGET_ID", e3Var.k());
        bundle.putString("CONVERSATION_ID", e3Var.c());
        bundle.putString("CONVERSATION_ASSIGNED_AGENT", str);
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConversations", "Sending Conversation autoClosed update with : " + bundle);
        a0.b("BROADCAST_UPDATE_CONVERSATION_CLOSED", bundle);
    }

    private static void C1(e3 e3Var, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("CONVERSATION_TARGET_ID", e3Var.k());
        bundle.putString("CONVERSATION_ID", e3Var.c());
        bundle.putInt("CONVERSATION_STATE", e3Var.i().ordinal());
        bundle.putString("CONVERSATION_ASSIGNED_AGENT", str);
        bundle.putInt("CONVERSATION_SHOWED_CSAT", e3Var.o().getValue());
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConversations", "Sending Conversation CSAT update with : " + bundle);
        a0.b("BROADCAST_UPDATE_CSAT_CONVERSATION", bundle);
    }

    private e3 D0(String str) {
        String c10;
        e3 e3Var = this.f25469d.get(str);
        if (!(e3Var == null || (c10 = e3Var.c()) == null || this.f25470e.get(c10) != null)) {
            this.f25470e.put(c10, e3Var);
        }
        return e3Var;
    }

    private static void D1(e3 e3Var) {
        Bundle bundle = new Bundle();
        bundle.putString("CONVERSATION_TARGET_ID", e3Var.k());
        bundle.putString("CONVERSATION_ID", e3Var.c());
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConversations", "Sending Conversation update with : " + bundle);
        a0.b("BROADCAST_UPDATE_NEW_CONVERSATION_MSG", bundle);
    }

    private e3 E0(String str) {
        e3 e3Var = this.f25470e.get(str);
        if (e3Var == null) {
            for (Map.Entry<String, e3> value : this.f25469d.entrySet()) {
                e3 e3Var2 = (e3) value.getValue();
                if (str.equals(e3Var2.c())) {
                    this.f25470e.put(str, e3Var2);
                    return e3Var2;
                }
            }
        }
        return e3Var;
    }

    private static void E1(e3 e3Var) {
        Bundle bundle = new Bundle();
        bundle.putString("CONVERSATION_TARGET_ID", e3Var.k());
        bundle.putString("CONVERSATION_ID", e3Var.c());
        bundle.putInt("CONVERSATION_STATE", e3Var.i().ordinal());
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConversations", "Sending Conversation update with : " + bundle);
        a0.b("BROADCAST_UPDATE_CONVERSATION", bundle);
    }

    private static void F1(e3 e3Var) {
        Bundle bundle = new Bundle();
        bundle.putString("CONVERSATION_TARGET_ID", e3Var.k());
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConversations", "Sending Conversation update with : " + bundle);
        a0.b("BROADCAST_UPDATE_UNREAD_MSG", bundle);
    }

    private void G1(String str, e3 e3Var) {
        if (F0(str) != null || e3Var != null) {
            i0(str, e3Var);
            E1(e3Var);
        }
    }

    private void I1(String str, Set<String> set) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConversations", "setUMSConversationIdSet size: " + set.size());
        w7.b.e().o("KEY_UMS_CONVERSATION_SET", str, set);
    }

    private boolean K1(f7.b bVar, String str, long j10, boolean z10) {
        if (!z10) {
            return z10;
        }
        if (!o3.t(bVar)) {
            return n0(str, j10, true);
        }
        u7.c.f17176a.a("AmsConversations", "Updating closed conversation. Close Reason = System. do not update UI.");
        return false;
    }

    private Set<String> M0(String str) {
        return w7.b.e().h("KEY_UMS_CONVERSATION_SET", str, new HashSet());
    }

    private e<List<e3>> N0(String str, String str2) {
        return new e<>(new s(this, str, str2));
    }

    private void P1(e3 e3Var) {
        if (e3Var != null && e3Var.n()) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsConversations", "updateConversationIdInPreferences: conversationId: " + e3Var.c());
            w7.b.e().n("latest_open_conversation_id", e3Var.a(), n7.e.b(m.VERSION_1, e3Var.c()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S0(e3 e3Var) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(i.KEY_BRAND_ID, e3Var.a());
        contentValues.put("target_id", e3Var.k());
        contentValues.put("conversation_id", e3Var.c());
        contentValues.put(RemoteConfigConstants.ResponseFieldKey.STATE, Integer.valueOf(e3Var.i().ordinal()));
        contentValues.put("ttr_type", Integer.valueOf(e3Var.d().ordinal()));
        contentValues.put("request_id", Long.valueOf(e3Var.g()));
        contentValues.put("unread_msg_count", -1);
        contentValues.put("start_timestamp", Long.valueOf(System.currentTimeMillis()));
        K().b(contentValues);
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConversations", "create New Pending Conversation - tempID = " + e3Var.c());
        E1(e3Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T0(String str, String str2, long j10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(i.KEY_BRAND_ID, str);
        contentValues.put("target_id", str);
        contentValues.put("conversation_id", str2);
        contentValues.put(RemoteConfigConstants.ResponseFieldKey.STATE, Integer.valueOf(f7.c.LOCKED.ordinal()));
        contentValues.put("ttr_type", Integer.valueOf(h.NORMAL.ordinal()));
        contentValues.put("request_id", -1);
        contentValues.put("unread_msg_count", -1);
        contentValues.put("start_timestamp", Long.valueOf(j10));
        K().b(contentValues);
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConversations", "created dummy conversation for first message- startTime = " + j10);
    }

    private void T1(String str, int i10) {
        g.b(new v(this, str, i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U0(e3 e3Var, f3 f3Var) {
        K().b(A0(e3Var));
        u7.c cVar = u7.c.f17176a;
        cVar.i("AmsConversations", "Create new current conversation - conversation Id = " + f3Var.f25605a);
        E1(e3Var);
        D1(e3Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void V0() {
        K().m("conversation_id=?", new String[]{"TEMP_CONVERSATION"});
        u7.c.f17176a.a("AmsConversations", "Finished removing temp conversation");
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e3 W0(String str) {
        e3 e3Var = this.f25469d.get(str);
        if (e3Var == null) {
            return t1(K().i((String[]) null, "target_id=? and state in (?, ?) order by _id desc limit 1", new String[]{str, String.valueOf(f7.c.OPEN.ordinal()), String.valueOf(f7.c.PENDING.ordinal())}, (String) null, (String) null, (String) null));
        } else if (e3Var.i() == f7.c.OPEN || e3Var.i() == f7.c.PENDING) {
            return e3Var;
        } else {
            return null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e3 X0(String str, String str2) {
        e3 e3Var = this.f25470e.get(str);
        if (e3Var != null) {
            return e3Var;
        }
        return t1(K().i((String[]) null, "target_id=? and conversation_id=? ", new String[]{str2, str}, (String) null, (String) null, (String) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List Y0(String str) {
        Cursor l10 = K().l("select * from conversations where brand_id = ? and concurrent_requests_counter > 0 ", str);
        if (l10 != null) {
            try {
                ArrayList arrayList = new ArrayList(l10.getCount());
                while (l10.moveToNext()) {
                    arrayList.add(new e3(l10));
                }
                l10.close();
                return arrayList;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
        } else if (l10 == null) {
            return null;
        } else {
            l10.close();
            return null;
        }
        throw th;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List Z0(String str, String str2) {
        Cursor l10 = K().l("SELECT * FROM conversations WHERE brand_id = ?  AND state = " + f7.c.CLOSE.ordinal() + " AND " + "conversation_id" + " IN ( ? )", str, str2);
        if (l10 != null) {
            try {
                ArrayList arrayList = new ArrayList(l10.getCount());
                while (l10.moveToNext()) {
                    arrayList.add(new e3(l10));
                }
                l10.close();
                return arrayList;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
        } else if (l10 == null) {
            return null;
        } else {
            l10.close();
            return null;
        }
        throw th;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a1(String str) {
        e3 t12 = t1(K().i((String[]) null, "target_id=? and state in (?, ?) order by _id desc limit 1", new String[]{str, String.valueOf(f7.c.OPEN.ordinal()), String.valueOf(f7.c.PENDING.ordinal())}, (String) null, (String) null, (String) null));
        if (t12 != null) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsConversations", "Setting current conversation for " + str + ". conversation id = " + t12.c());
            G1(str, t12);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b1(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(RemoteConfigConstants.ResponseFieldKey.STATE, Integer.valueOf(f7.c.CLOSE.ordinal()));
        int p10 = K().p(contentValues, "state =? AND brand_id = ?", new String[]{String.valueOf(f7.c.PENDING.ordinal()), str});
        u7.c.f17176a.a("AmsConversations", String.format(Locale.ENGLISH, "Updated %d pending conversation as Closed on DB", new Object[]{Integer.valueOf(p10)}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c1(String str) {
        String str2;
        String str3;
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConversations", "notifyClosedConversationFromDB");
        Cursor l10 = K().l("select * from conversations where end_timestamp = ( SELECT MAX ( end_timestamp ) from  conversations where brand_id = ? and state = ? )", str, Integer.valueOf(f7.c.CLOSE.ordinal()));
        if (l10 != null) {
            try {
                e3 t12 = t1(l10);
                if (t12 != null) {
                    cVar.a("AmsConversations", "notifyClosedConversationFromDB : " + t12.c());
                    cVar.a("AmsConversations", "notifyClosedConversationFromDB conversation.isShowedCSAT(): " + t12.o());
                    o3 u10 = this.f25467b.f28014e.u();
                    if (u10 == null) {
                        ArrayList<o3> G0 = this.f25467b.f28014e.G0(t12.c());
                        if (G0.size() != 0) {
                            u10 = G0.get(0);
                        }
                    }
                    if (u10 != null) {
                        str2 = u10.a();
                    } else {
                        str2 = "";
                    }
                    e3 d10 = z0(str).d();
                    if (d10 == null || !d10.n()) {
                        str3 = null;
                    } else {
                        str3 = d10.c();
                    }
                    if (str3 == null || str3.equals(t12.c())) {
                        if (t12.o() == a.C0257a.NOT_SHOWN) {
                            cVar.a("AmsConversations", "notifyClosedConversationFromDB : " + t12.c());
                            if (K1(t12.b(), str, t12.e(), true)) {
                                C1(t12, str2);
                            }
                        }
                        A1(t12, str2);
                    } else {
                        return;
                    }
                }
                l10.close();
            } finally {
                l10.close();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e3 d1(String str) {
        Cursor l10 = K().l("select * from conversations where conversation_id = ?", str);
        if (l10 != null) {
            return t1(l10);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e1(String str, int i10) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConversations", "update request for conversation in DB: " + str + ", numUpdateInProgress: " + i10);
        ContentValues contentValues = new ContentValues();
        contentValues.put("concurrent_requests_counter", Integer.valueOf(i10));
        K().p(contentValues, "conversation_id=?", new String[]{String.valueOf(str)});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f1(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("csat_status", Integer.valueOf(a.C0257a.SHOWN.getValue()));
        K().p(contentValues, "conversation_id=?", new String[]{String.valueOf(str)});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e3 g1(f3 f3Var, a.C0257a aVar, boolean z10) {
        e3 t12 = t1(K().i((String[]) null, "conversation_id=?", new String[]{f3Var.f25605a}, (String) null, (String) null, (String) null));
        if (t12 == null) {
            u7.c cVar = u7.c.f17176a;
            cVar.i("AmsConversations", "Old conversation " + f3Var.f25605a + " does not exist in DB. creating new one closed conversation, close reason:" + f3Var.f25614j + ", close ts:" + f3Var.f25615k);
            t12 = new e3(f3Var);
            t12.q(f3Var.f25605a);
            t12.r(f3Var.f25620p);
            t12.p(f3Var.f25614j);
            t12.s(f3Var.f25615k);
            t12.w(f7.c.CLOSE);
            t12.u(aVar);
            K().b(A0(t12));
            if (f3Var.f25622r == u.g.UMS) {
                u1(t12);
            }
        } else {
            String c10 = f3Var.c();
            f7.c i10 = t12.i();
            f7.c cVar2 = f7.c.CLOSE;
            if (i10 != cVar2) {
                u7.c.f17176a.a("AmsConversations", "Closing current conversation.. ");
                t12.w(cVar2);
                t12.p(f3Var.f25614j);
                t12.s(f3Var.f25615k);
                t12.u(aVar);
                K().p(A0(t12), "conversation_id=?", new String[]{String.valueOf(t12.c())});
                if (z10) {
                    C1(t12, c10);
                }
                A1(t12, c10);
                u1(t12);
            } else {
                if (t12.o() != aVar) {
                    t12.u(aVar);
                    K().p(A0(t12), "conversation_id=?", new String[]{String.valueOf(t12.c())});
                }
                if (z10) {
                    C1(t12, c10);
                }
                A1(t12, c10);
                return null;
            }
        }
        return t12;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h1(String str, f7.c cVar) {
        u7.c cVar2 = u7.c.f17176a;
        cVar2.a("AmsConversations", "update new state for conversation in DB: " + str + ", state: " + cVar);
        ContentValues contentValues = new ContentValues();
        contentValues.put(RemoteConfigConstants.ResponseFieldKey.STATE, Integer.valueOf(cVar.ordinal()));
        K().p(contentValues, "conversation_id=?", new String[]{String.valueOf(str)});
    }

    private void i0(String str, e3 e3Var) {
        this.f25469d.put(str, e3Var);
        this.f25470e.put(e3Var.c(), e3Var);
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConversations", "Putting conversation in ConversationMap. Conversation Id: " + e3Var.c() + " targetId: " + e3Var.k());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i1(ContentValues contentValues, f3 f3Var, e3 e3Var) {
        K().p(contentValues, "conversation_id=?", new String[]{String.valueOf(f3Var.f25605a)});
        E1(e3Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e3 j1(e3 e3Var) {
        K().b(A0(e3Var));
        E1(e3Var);
        u7.c.f17176a.a("AmsConversations", "Finished updating conversation with server id");
        return e3Var;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0073  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void k1(java.lang.String r11, int r12) {
        /*
            r10 = this;
            o7.b r0 = r10.K()
            java.lang.String r7 = "concurrent_requests_counter"
            java.lang.String[] r1 = new java.lang.String[]{r7}
            r8 = 1
            java.lang.String[] r3 = new java.lang.String[r8]
            r9 = 0
            r3[r9] = r11
            java.lang.String r2 = "conversation_id = ? "
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r0 = r0.i(r1, r2, r3, r4, r5, r6)
            if (r0 == 0) goto L_0x002a
            boolean r1 = r0.moveToFirst()     // Catch:{ all -> 0x0077 }
            if (r1 == 0) goto L_0x002a
            int r1 = r0.getColumnIndex(r7)     // Catch:{ all -> 0x0077 }
            int r1 = r0.getInt(r1)     // Catch:{ all -> 0x0077 }
            goto L_0x002b
        L_0x002a:
            r1 = 0
        L_0x002b:
            u7.c r2 = u7.c.f17176a     // Catch:{ all -> 0x0077 }
            java.lang.String r3 = "AmsConversations"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0077 }
            r4.<init>()     // Catch:{ all -> 0x0077 }
            java.lang.String r5 = "update request for conversation in DB: "
            r4.append(r5)     // Catch:{ all -> 0x0077 }
            r4.append(r11)     // Catch:{ all -> 0x0077 }
            java.lang.String r5 = ", requests in progress: "
            r4.append(r5)     // Catch:{ all -> 0x0077 }
            r4.append(r1)     // Catch:{ all -> 0x0077 }
            java.lang.String r5 = " added value = "
            r4.append(r5)     // Catch:{ all -> 0x0077 }
            r4.append(r12)     // Catch:{ all -> 0x0077 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x0077 }
            r2.a(r3, r4)     // Catch:{ all -> 0x0077 }
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch:{ all -> 0x0077 }
            r2.<init>()     // Catch:{ all -> 0x0077 }
            int r1 = r1 + r12
            java.lang.Integer r12 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0077 }
            r2.put(r7, r12)     // Catch:{ all -> 0x0077 }
            o7.b r12 = r10.K()     // Catch:{ all -> 0x0077 }
            java.lang.String r1 = "conversation_id=?"
            java.lang.String[] r3 = new java.lang.String[r8]     // Catch:{ all -> 0x0077 }
            java.lang.String r11 = java.lang.String.valueOf(r11)     // Catch:{ all -> 0x0077 }
            r3[r9] = r11     // Catch:{ all -> 0x0077 }
            r12.p(r2, r1, r3)     // Catch:{ all -> 0x0077 }
            if (r0 == 0) goto L_0x0076
            r0.close()
        L_0x0076:
            return
        L_0x0077:
            r11 = move-exception
            if (r0 == 0) goto L_0x0082
            r0.close()     // Catch:{ all -> 0x007e }
            goto L_0x0082
        L_0x007e:
            r12 = move-exception
            r11.addSuppressed(r12)
        L_0x0082:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: gb.b0.k1(java.lang.String, int):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l1(h hVar, e3 e3Var) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("ttr_type", Integer.valueOf(hVar.ordinal()));
        K().p(contentValues, "conversation_id=?", new String[]{String.valueOf(e3Var.c())});
    }

    public static a.C0257a m0(f3 f3Var, boolean z10) {
        a.C0257a aVar = a.C0257a.NOT_SHOWN;
        if (!z10) {
            return a.C0257a.NO_NEED_TO_SHOW;
        }
        f7.a aVar2 = f3Var.f25613i;
        if (aVar2 != null) {
            return aVar2.b();
        }
        return aVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m1(List list) {
        if (list != null && list.size() != 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                e3 e3Var = (e3) it.next();
                if (e3Var != null) {
                    u1(e3Var);
                }
            }
        }
    }

    private boolean n0(String str, long j10, boolean z10) {
        int g10 = m7.b.g(x7.e.csatSurveyExpirationInMinutes);
        if (g10 == 0) {
            return z10;
        }
        long h10 = this.f25467b.f28010a.h(str);
        long j11 = h10 + j10;
        if (System.currentTimeMillis() - j11 <= TimeUnit.MINUTES.toMillis((long) g10)) {
            return z10;
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConversations", "Closing conversation- time expired for CSAT. endTime = " + j11 + " expirationInMinutes = " + g10);
        return false;
    }

    private void r0(String str, String str2, f7.c cVar, long j10) {
        e3 e3Var = new e3(str, str2);
        e3Var.q("TEMP_CONVERSATION");
        e3Var.w(cVar);
        e3Var.r(h.NORMAL);
        e3Var.t(j10);
        i0(str, e3Var);
        g.b(new w(this, e3Var));
    }

    private static e3 t1(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            if (cursor.moveToFirst()) {
                return new e3(cursor);
            }
            cursor.close();
            return null;
        } finally {
            cursor.close();
        }
    }

    private void v1(String str) {
        if (O0(str)) {
            u7.c cVar = u7.c.f17176a;
            cVar.p("AmsConversations", "removeAllConversationsFromMaps: current conversation from brand " + str + " is active. Did not remove");
            return;
        }
        e3 e3Var = this.f25469d.get(str);
        if (e3Var != null) {
            String c10 = e3Var.c();
            this.f25470e.remove(c10);
            u7.c cVar2 = u7.c.f17176a;
            cVar2.a("AmsConversations", "removeAllConversationsFromMaps: Removing conversation ID" + c10);
            this.f25469d.remove(str);
            cVar2.a("AmsConversations", "Removed conversations of targetId: " + str);
        }
    }

    private void w1(String str) {
        e3 e3Var = this.f25469d.get(str);
        if (e3Var != null && e3Var.c().equals("TEMP_CONVERSATION")) {
            this.f25469d.remove(str);
        }
        this.f25470e.remove("TEMP_CONVERSATION");
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConversations", "Removing temp conversation Id: TEMP_CONVERSATION targetId: " + str);
    }

    public e3 B0(String str) {
        return F0(str);
    }

    public void B1(String str) {
        o.c().k(new kb.b(this.f25467b.f28011b.g(str)));
    }

    public e<e3> C0(String str, String str2) {
        return new e<>(new t(this, str2, str));
    }

    public e3 F0(String str) {
        String c10;
        e3 e3Var = this.f25469d.get(str);
        if (!(e3Var == null || (c10 = e3Var.c()) == null || this.f25470e.get(c10) != null)) {
            this.f25470e.put(c10, e3Var);
        }
        return e3Var;
    }

    public String G0(String str) {
        return n7.e.a(m.VERSION_1, w7.b.e().i("latest_open_conversation_id", str, ""));
    }

    public int H0() {
        return w7.b.e().f("SITE_SETTING_DATA_MASKING_PREFERENCE_KEY", "appLevelPreferences", -1);
    }

    public synchronized void H1(String str, boolean z10) {
        this.f25468c.k("FAILED_TO_FETCH_CONVERSATION_FIRST_TIME", str, z10);
    }

    public u.g I0(long j10) {
        int H0 = H0();
        if (H0 == 0) {
            return u.g.INCA;
        }
        if (H0 == -1) {
            return u.g.UMS;
        }
        if (s9.e.b() - j10 >= ((long) H0) * 60 * 1000) {
            return u.g.INCA;
        }
        return u.g.UMS;
    }

    public e3 J0(String str) {
        Cursor l10 = K().l("select * from conversations where target_id = ? and state = ? order by end_timestamp DESC limit 1", str, Integer.valueOf(f7.c.CLOSE.ordinal()));
        if (l10 == null || !l10.moveToFirst()) {
            return null;
        }
        try {
            if (l10.getCount() == 1) {
                return new e3(l10);
            }
            l10.close();
            return null;
        } finally {
            l10.close();
        }
    }

    public void J1(String str, int i10) {
        e3 B0 = B0(str);
        if (B0 != null) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsConversations", "adding update request in progress for conversation: " + str + ", requests in progress: " + i10);
            B0.y(i10);
        }
        g.b(new n(this, str, i10));
    }

    public e<List<e3>> K0(String str) {
        return new e<>(new p(this, str));
    }

    public nb.a L0() {
        return this.f25474i;
    }

    public void L1(String str) {
        e3 F0 = F0(str);
        if (F0 != null) {
            F0.j().p(str);
        }
    }

    public void M1() {
        for (e3 j10 : this.f25469d.values()) {
            j10.j().q();
        }
    }

    public void N1(String str, String str2) {
        e3 F0 = F0(str);
        if (F0 != null && str2.equals(F0.c())) {
            F0.u(a.C0257a.SHOWN);
        }
        g.b(new k(this, str2));
    }

    public boolean O0(String str) {
        e3 F0 = F0(str);
        if (F0 == null || F0.i() != f7.c.OPEN) {
            return false;
        }
        return true;
    }

    public e<e3> O1(f3 f3Var, boolean z10) {
        e3 F0 = F0(f3Var.f25607c);
        boolean K1 = K1(f3Var.f25614j, f3Var.f25606b, f3Var.f25615k, z10);
        a.C0257a m02 = m0(f3Var, K1);
        if (F0 != null && f3Var.f25605a.equals(F0.c())) {
            f7.c i10 = F0.i();
            f7.c cVar = f7.c.CLOSE;
            if (i10 != cVar) {
                u7.c cVar2 = u7.c.f17176a;
                cVar2.i("AmsConversations", "Closing conversation " + f3Var.f25605a + ", close reason:" + f3Var.f25614j + ", close ts:" + f3Var.f25615k);
                F0.w(cVar);
                F0.j().d();
                F0.p(f3Var.f25614j);
                F0.s(f3Var.f25615k);
            }
            F0.u(m02);
        }
        return new e<>(new u(this, f3Var, m02, K1));
    }

    public boolean P0(String str) {
        Cursor l10;
        try {
            boolean z10 = true;
            l10 = K().l("SELECT state FROM conversations WHERE conversation_id = ?  LIMIT 1", str);
            if (!(l10.moveToFirst() && l10.getCount() == 1 && f7.c.parse(l10.getInt(0)) == f7.c.OPEN)) {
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

    public synchronized boolean Q0(String str) {
        return this.f25468c.d("FAILED_TO_FETCH_CONVERSATION_FIRST_TIME", str, false);
    }

    public void Q1(String str, String str2, f7.c cVar) {
        e3 B0 = B0(str);
        if (B0 != null) {
            u7.c cVar2 = u7.c.f17176a;
            cVar2.a("AmsConversations", "update conversation state, new state = " + cVar);
            B0.w(cVar);
        }
        g.b(new y(this, str2, cVar));
    }

    public boolean R0(String str) {
        return this.f25473h.contains(str);
    }

    public void R1(f3 f3Var) {
        int i10;
        e3 F0 = F0(f3Var.f25607c);
        ContentValues contentValues = new ContentValues();
        f7.c i11 = F0.i();
        f7.c cVar = f3Var.f25609e;
        if (i11 != cVar) {
            F0.w(cVar);
            f7.c cVar2 = f3Var.f25609e;
            if (cVar2 != null) {
                i10 = cVar2.ordinal();
            } else {
                i10 = -1;
            }
            contentValues.put(RemoteConfigConstants.ResponseFieldKey.STATE, Integer.valueOf(i10));
        }
        h d10 = F0.d();
        h hVar = f3Var.f25620p;
        if (d10 != hVar) {
            F0.r(hVar);
            int i12 = c.f25483a[f3Var.f25620p.ordinal()];
            if (i12 == 1) {
                this.f25467b.f28021l.g();
            } else if (i12 == 2) {
                this.f25467b.f28021l.j();
            }
            contentValues.put("ttr_type", Integer.valueOf(f3Var.f25620p.ordinal()));
        }
        long g10 = F0.g();
        long j10 = f3Var.f25610f;
        if (g10 != j10) {
            F0.t(j10);
            contentValues.put("request_id", Long.valueOf(f3Var.f25610f));
        }
        if (!TextUtils.equals(F0.c(), F0.c())) {
            F0.q(f3Var.f25605a);
            contentValues.put("conversation_id", f3Var.f25605a);
        }
        int l10 = F0.l();
        int i13 = f3Var.f25619o;
        if (l10 != i13) {
            F0.x(i13);
            contentValues.put("unread_msg_count", Integer.valueOf(f3Var.f25619o));
            F1(F0);
        }
        long h10 = F0.h();
        long j11 = f3Var.f25616l;
        if (h10 != j11) {
            F0.v(j11);
            contentValues.put("start_timestamp", Long.valueOf(f3Var.f25616l));
        }
        if (contentValues.size() > 0) {
            g.b(new x(this, contentValues, f3Var, F0));
        }
    }

    public e<e3> S1(f3 f3Var) {
        e3 e3Var;
        if (this.f25467b.P().e()) {
            e3Var = E0("OFFLINE_CONVERSATION");
            if (e3Var == null) {
                e3Var = E0("TEMP_CONVERSATION");
            }
        } else {
            e3Var = E0("TEMP_CONVERSATION");
        }
        if (e3Var == null) {
            return null;
        }
        w1(f3Var.f25607c);
        e3Var.w(f3Var.f25609e);
        e3Var.r(f3Var.f25620p);
        e3Var.t(f3Var.f25610f);
        e3Var.q(f3Var.f25605a);
        i0(f3Var.f25607c, e3Var);
        P1(e3Var);
        return new e<>(new i(this, e3Var));
    }

    public void U1(String str, h hVar, long j10) {
        e3 F0 = F0(str);
        if (F0 != null) {
            F0.j().s(str, j10);
            if (hVar != F0.d()) {
                F0.r(hVar);
                g.b(new a0(this, hVar, F0));
            }
        }
    }

    public void V1(String str) {
        HashSet hashSet = new HashSet(M0(str));
        if (hashSet.size() != 0) {
            N0(str, rb.a.a(hashSet, ", ")).g(new q(this)).c();
        }
    }

    public void j(e3 e3Var) {
        this.f25470e.put(e3Var.c(), e3Var);
    }

    public void j0(String str, String str2) {
        HashSet hashSet = new HashSet(M0(str));
        boolean add = hashSet.add(str2);
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConversations", "addUMSConversationId - result = " + add + " - conversationId: " + str2);
        if (add) {
            I1(str, hashSet);
        }
    }

    public void k0(String str) {
        e3 B0 = B0(str);
        if (B0 != null) {
            int m10 = B0.m() + 1;
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsConversations", "adding update request in progress for conversation: " + str + ", requests in progress: " + m10);
            B0.y(m10);
        }
        T1(str, 1);
    }

    public long l0(String str, long j10, long j11, long j12, long j13) {
        e3 F0 = F0(str);
        if (F0 != null) {
            return F0.j().c(str, j10, j11, j12, j13);
        }
        return -1;
    }

    public void n1(String str) {
        g.b(new z(this, str));
    }

    public void o(String str, String str2) {
        e3 e3Var = this.f25470e.get(str2);
        if (e3Var == null || !e3Var.k().equals(str)) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsConversations", "Conversation not found in cache: " + str2);
            return;
        }
        this.f25470e.remove(str2);
        u7.c cVar2 = u7.c.f17176a;
        cVar2.a("AmsConversations", "Removed conversation from cache: " + str2);
    }

    public void o0() {
        for (e3 j10 : this.f25469d.values()) {
            j10.j().f();
        }
        for (e3 j11 : this.f25470e.values()) {
            j11.j().f();
        }
        this.f25469d.clear();
        this.f25470e.clear();
    }

    public void o1(String str) {
        e3 F0 = F0(str);
        if (F0 != null && (F0.i() == f7.c.PENDING || F0.i() == f7.c.QUEUED)) {
            F0.w(f7.c.CLOSE);
            F0.s(System.currentTimeMillis());
        }
        g.b(new m(this, str));
    }

    @Nullable
    public e3 p(@NonNull String str) {
        return this.f25470e.get(str);
    }

    public e<Integer> p0(String str) {
        v1(str);
        return new e<>(new b(str));
    }

    public void p1(String str) {
        g.b(new r(this, str));
    }

    public e<Integer> q0(String str) {
        v1(str);
        return new e<>(new a(str));
    }

    public void q1() {
        a0.a("BROADCAST_CONVERSATION_FRAGMENT_CLOSED");
        this.f25467b.f28021l.s();
    }

    public void r1(String str) {
        e3 D0 = D0(str);
        if (D0 != null) {
            D0.j().r(str);
        }
    }

    public void s0(String str, String str2, long j10) {
        g.b(new g(this, str, str2, j10));
    }

    public e<e3> s1(String str) {
        return new e<>(new o(this, str));
    }

    public e3 t0(f3 f3Var) {
        e3 e3Var = new e3(f3Var);
        i0(f3Var.f25607c, e3Var);
        P1(e3Var);
        g.b(new j(this, e3Var, f3Var));
        return e3Var;
    }

    public void u0(String str, String str2, long j10) {
        r0(str, str2, f7.c.PENDING, j10);
    }

    public void u1(e3 e3Var) {
        if (this.f25467b.f28013d.I0(e3Var.e()) == u.g.INCA) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsConversations", "refreshClosedConversation id: " + e3Var.c());
            this.f25473h.add(e3Var.c());
            this.f25472g.G(e3Var);
        }
    }

    public void v0(String str, String str2, long j10) {
        r0(str, str2, f7.c.QUEUED, j10);
    }

    public e<Void> w0() {
        return new e<>(new l(this));
    }

    @Nullable
    public Long x0() {
        return this.f25471f.b();
    }

    public void x1(String str, String str2) {
        HashSet hashSet = new HashSet(M0(str));
        if (hashSet.size() > 0) {
            boolean remove = hashSet.remove(str2);
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsConversations", "removeUMSConversationId - result = " + remove + " - conversationId: " + str2);
            if (remove) {
                I1(str, hashSet);
            }
        }
    }

    public void y0(Long l10) {
        this.f25471f.a(l10);
    }

    public void y1(String str) {
        this.f25473h.remove(str);
        e3 B0 = B0(str);
        if (B0 != null) {
            int m10 = B0.m() - 1;
            u7.c.f17176a.a("AmsConversations", "removing update request for conversation: " + str + ", requests in progress: " + m10);
            B0.y(m10);
        }
        T1(str, -1);
    }

    public e<e3> z0(String str) {
        return new e<>(new h(this, str));
    }

    public void z1(String str) {
        e3 F0 = F0(str);
        if (F0 != null) {
            F0.j().n();
        }
    }
}
