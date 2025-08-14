package gb;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bb.u;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.liveperson.api.response.model.k;
import com.liveperson.infra.i;
import f7.a;
import f7.f;
import f7.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import o7.e;
import o7.g;
import s9.a0;
import sa.j0;

public class z0 extends o7.a implements ya.b {

    /* renamed from: b  reason: collision with root package name */
    protected final j0 f25982b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private o3 f25983c;

    /* renamed from: d  reason: collision with root package name */
    private String f25984d;

    /* renamed from: e  reason: collision with root package name */
    private Map<String, o3> f25985e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    private HashSet<Integer> f25986f = new HashSet<>();

    /* renamed from: g  reason: collision with root package name */
    private final nb.b f25987g;

    class a implements e.b<Integer> {

        /* renamed from: a  reason: collision with root package name */
        String f25988a = "target_id=? and state=?";

        /* renamed from: b  reason: collision with root package name */
        String[] f25989b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f25990c;

        a(String str) {
            this.f25990c = str;
            this.f25989b = new String[]{str, String.valueOf(f.CLOSE.ordinal())};
        }

        /* renamed from: b */
        public Integer a() {
            return Integer.valueOf(z0.this.K().m(this.f25988a, this.f25989b));
        }
    }

    class b implements e.b<Integer> {

        /* renamed from: a  reason: collision with root package name */
        String f25992a = "target_id=?";

        /* renamed from: b  reason: collision with root package name */
        String[] f25993b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f25994c;

        b(String str) {
            this.f25994c = str;
            this.f25993b = new String[]{str};
        }

        /* renamed from: b */
        public Integer a() {
            return Integer.valueOf(z0.this.K().m(this.f25992a, this.f25993b));
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f25996a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f25997b;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002e */
        static {
            /*
                com.liveperson.infra.m[] r0 = com.liveperson.infra.m.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f25997b = r0
                r1 = 1
                com.liveperson.infra.m r2 = com.liveperson.infra.m.endConversationDate     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f25997b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.liveperson.infra.m r3 = com.liveperson.infra.m.startConversationDate     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                f7.h[] r2 = f7.h.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f25996a = r2
                f7.h r3 = f7.h.URGENT     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                int[] r1 = f25996a     // Catch:{ NoSuchFieldError -> 0x0038 }
                f7.h r2 = f7.h.NORMAL     // Catch:{ NoSuchFieldError -> 0x0038 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0038 }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x0038 }
            L_0x0038:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: gb.z0.c.<clinit>():void");
        }
    }

    private static class d {

        /* renamed from: a  reason: collision with root package name */
        private static Boolean f25998a;

        /* access modifiers changed from: private */
        public static boolean c() {
            if (f25998a == null) {
                Boolean valueOf = Boolean.valueOf(i.instance.getApplicationContext().getSharedPreferences("LP_COMPATIBILITY", 0).getBoolean("IS_SUPPORTING_DIALOGS", false));
                f25998a = valueOf;
                if (valueOf.booleanValue()) {
                    u7.c.f17176a.c("AmsDialogs", u7.b.DIALOGS, "Communicating with a new UMS, multi-dialog is supported!");
                } else {
                    u7.c.f17176a.c("AmsDialogs", u7.b.DIALOGS, "Communicating with a legacy UMS, multi-dialog is not supported!");
                }
            }
            return f25998a.booleanValue();
        }

        /* access modifiers changed from: private */
        public static void d(Boolean bool) {
            if (c() != bool.booleanValue()) {
                if (bool.booleanValue()) {
                    u7.c.f17176a.c("AmsDialogs", u7.b.DIALOGS, "Communicating with UMS that has multi-dialog support!");
                } else {
                    u7.c.f17176a.c("AmsDialogs", u7.b.DIALOGS, "Communicating with UMS that HAS NO multi-dialog support!");
                }
                f25998a = bool;
                i.instance.getApplicationContext().getSharedPreferences("LP_COMPATIBILITY", 0).edit().putBoolean("IS_SUPPORTING_DIALOGS", bool.booleanValue()).apply();
            }
        }
    }

    public z0(j0 j0Var) {
        super("dialogs");
        this.f25982b = j0Var;
        this.f25987g = new mb.b(this);
    }

    public static ArrayList<o3> A0(f3 f3Var) {
        ArrayList<o3> arrayList = new ArrayList<>();
        com.liveperson.api.response.model.i[] iVarArr = f3Var.f25612h;
        if (iVarArr == null || iVarArr.length == 0) {
            arrayList.add(new o3(f3Var));
        } else {
            for (com.liveperson.api.response.model.i o3Var : iVarArr) {
                arrayList.add(new o3(o3Var, f3Var));
            }
        }
        if (arrayList.size() > 1) {
            u7.c cVar = u7.c.f17176a;
            cVar.n("AmsDialogs", "Before sort: " + arrayList);
            Collections.sort(arrayList, new e0());
            cVar.n("AmsDialogs", "After sort: " + arrayList);
        }
        return arrayList;
    }

    private static void A1(o3 o3Var) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DIALOG_TARGET_ID", o3Var.q());
        bundle.putString("DIALOG_ID", o3Var.g());
        bundle.putInt("KEY_DIALOG_STATE", o3Var.o().ordinal());
        bundle.putString("KEY_DIALOG_ASSIGNED_AGENT", o3Var.a());
        bundle.putInt("KEY_DIALOG_SHOWED_CSAT", o3Var.x().getValue());
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsDialogs", "Sending dialog CSAT update with : " + bundle);
        a0.b("BROADCAST_UPDATE_CSAT_DIALOG", bundle);
    }

    public static HashMap<String, o3> B0(f3 f3Var) {
        ArrayList<o3> A0 = A0(f3Var);
        HashMap<String, o3> hashMap = new HashMap<>(A0.size());
        Iterator<o3> it = A0.iterator();
        while (it.hasNext()) {
            o3 next = it.next();
            hashMap.put(next.g(), next);
        }
        return hashMap;
    }

    private static void B1(o3 o3Var) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DIALOG_TARGET_ID", o3Var.q());
        bundle.putString("DIALOG_ID", o3Var.g());
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsDialogs", "Sending dialog update with : " + bundle);
        a0.b("BROADCAST_UPDATE_NEW_DIALOG_MSG", bundle);
    }

    private static void C1(o3 o3Var) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DIALOG_TARGET_ID", o3Var.q());
        bundle.putString("DIALOG_ID", o3Var.g());
        bundle.putInt("KEY_DIALOG_STATE", o3Var.o().ordinal());
        bundle.putString("KEY_DIALOG_ASSIGNED_AGENT", o3Var.a());
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsDialogs", "Sending dialog update with : " + bundle);
        a0.b("BROADCAST_UPDATE_DIALOG", bundle);
    }

    private static void D1(o3 o3Var) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DIALOG_TARGET_ID", o3Var.q());
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsDialogs", "Sending dialog update with : " + bundle);
        a0.b("BROADCAST_UPDATE_DIALOG_UNREAD_MSG", bundle);
    }

    private static ContentValues E0(o3 o3Var) {
        int i10;
        int i11;
        ContentValues contentValues = new ContentValues();
        contentValues.put("conversation_id", o3Var.e());
        contentValues.put("dialog_id", o3Var.g());
        contentValues.put("dialog_type", o3Var.h().toString());
        contentValues.put("channel_type", o3Var.c().toString());
        contentValues.put(i.KEY_BRAND_ID, o3Var.b());
        contentValues.put("target_id", o3Var.q());
        int i12 = -1;
        if (o3Var.o() != null) {
            i10 = o3Var.o().ordinal();
        } else {
            i10 = -1;
        }
        contentValues.put(RemoteConfigConstants.ResponseFieldKey.STATE, Integer.valueOf(i10));
        if (o3Var.f() != null) {
            i11 = o3Var.f().ordinal();
        } else {
            i11 = -1;
        }
        contentValues.put("ttr_type", Integer.valueOf(i11));
        contentValues.put("assigned_agent_id", o3Var.a());
        contentValues.put("request_id", Long.valueOf(o3Var.m()));
        if (o3Var.d() != null) {
            i12 = o3Var.d().ordinal();
        }
        contentValues.put("close_reason", Integer.valueOf(i12));
        contentValues.put("start_timestamp", Long.valueOf(o3Var.n()));
        contentValues.put("end_timestamp", Long.valueOf(o3Var.i()));
        contentValues.put("last_server_sequence", Integer.valueOf(o3Var.j()));
        contentValues.put("csat_status", Integer.valueOf(o3Var.x().getValue()));
        contentValues.put("unread_msg_count", Integer.valueOf(o3Var.r()));
        return contentValues;
    }

    public static void G1(boolean z10) {
        d.d(Boolean.valueOf(z10));
    }

    private Cursor H0(String str) {
        return K().l("SELECT * FROM dialogs WHERE target_id = ? AND last_server_sequence = -1 AND dialog_id != ? ORDER BY start_timestamp DESC limit 1", str, "OFFLINE_DIALOG");
    }

    private boolean H1(f7.b bVar, String str, long j10, boolean z10) {
        if (!z10) {
            return z10;
        }
        if (!o3.t(bVar)) {
            return o0(str, j10, z10);
        }
        u7.c.f17176a.a("AmsDialogs", "Updating closed dialog. Close Reason = System. do not update UI.");
        return false;
    }

    @Nullable
    public static o3 J0(ArrayList<o3> arrayList) {
        if (arrayList.size() == 0) {
            u7.c.f17176a.d("AmsDialogs", r7.a.ERR_0000008B, "getOpenDialog: Got an empty dialogs list");
            return null;
        }
        ArrayList<T> a10 = s9.f.a(arrayList, new m0());
        if (a10.size() == 0) {
            u7.c.f17176a.d("AmsDialogs", r7.a.ERR_0000008C, "getOpenDialog: Missing open dialog in conversation");
            return null;
        }
        if (a10.size() > 1) {
            u7.c.f17176a.d("AmsDialogs", r7.a.ERR_0000008D, "getOpenDialog: Too many simultaneous open dialogs found in conversation: ");
        }
        return (o3) a10.get(0);
    }

    @NonNull
    private e<Boolean> K0(String str, int i10, int i11, boolean z10, o3 o3Var) {
        return new e<>(new k0(this, i10, i11, str, o3Var, z10));
    }

    public static boolean M0() {
        return d.c();
    }

    private void M1(o3 o3Var, f3 f3Var) {
        int i10;
        o3 f10 = f(o3Var.g());
        if (f10 != null) {
            ContentValues contentValues = new ContentValues();
            f o10 = o3Var.o();
            if (f10.o() != o10) {
                f10.K(o10);
                if (o10 != null) {
                    i10 = o10.ordinal();
                } else {
                    i10 = -1;
                }
                contentValues.put(RemoteConfigConstants.ResponseFieldKey.STATE, Integer.valueOf(i10));
            }
            if (f10.f() != o3Var.f()) {
                f10.C(o3Var.f());
                int i11 = c.f25996a[o3Var.f().ordinal()];
                if (i11 == 1) {
                    this.f25982b.f28021l.g();
                } else if (i11 == 2) {
                    this.f25982b.f28021l.j();
                }
                contentValues.put("ttr_type", Integer.valueOf(o3Var.f().ordinal()));
            }
            long m10 = f10.m();
            long j10 = f3Var.f25610f;
            if (m10 != j10) {
                f10.H(j10);
                contentValues.put("request_id", Long.valueOf(f3Var.f25610f));
            }
            if (!TextUtils.equals(f10.e(), f10.e())) {
                f10.B(o3Var.e());
                contentValues.put("conversation_id", o3Var.e());
            }
            String a10 = o3Var.a();
            if (!TextUtils.equals(f10.a(), a10)) {
                f10.y(a10);
                contentValues.put("assigned_agent_id", a10);
            }
            if (f10.r() != o3Var.r()) {
                f10.L(o3Var.r());
                contentValues.put("unread_msg_count", Integer.valueOf(o3Var.r()));
                D1(f10);
            }
            if (f10.n() != o3Var.n()) {
                f10.J(o3Var.n());
                contentValues.put("start_timestamp", Long.valueOf(o3Var.n()));
            }
            if (contentValues.size() > 0) {
                String g10 = f10.g();
                contentValues.put("dialog_id", g10);
                contentValues.put("dialog_type", f10.h().toString());
                g.b(new s0(this, contentValues, g10, f10));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N0(ContentValues contentValues, o3 o3Var) {
        contentValues.put("dialog_id", o3Var.g());
        contentValues.put("conversation_id", o3Var.e());
        contentValues.put(i.KEY_BRAND_ID, o3Var.b());
        contentValues.put("target_id", o3Var.q());
        contentValues.put(RemoteConfigConstants.ResponseFieldKey.STATE, Integer.valueOf(o3Var.o().ordinal()));
        contentValues.put("ttr_type", Integer.valueOf(o3Var.f().ordinal()));
        contentValues.put("assigned_agent_id", "");
        contentValues.put("request_id", Long.valueOf(o3Var.m()));
        contentValues.put("last_server_sequence", 0L);
        contentValues.put("unread_msg_count", -1);
        contentValues.put("start_timestamp", Long.valueOf(System.currentTimeMillis()));
        K().b(contentValues);
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsDialogs", "create New Pending Dialog - temp ID = " + o3Var.g());
        C1(o3Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O0(String str, String str2, String str3, long j10, long j11) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(i.KEY_BRAND_ID, str);
        contentValues.put("target_id", str);
        contentValues.put("dialog_id", str2);
        contentValues.put("conversation_id", str3);
        contentValues.put(RemoteConfigConstants.ResponseFieldKey.STATE, Integer.valueOf(f.LOCKED.ordinal()));
        contentValues.put("ttr_type", Integer.valueOf(h.NORMAL.ordinal()));
        contentValues.put("assigned_agent_id", "");
        contentValues.put("request_id", -1);
        contentValues.put("last_server_sequence", Long.valueOf(j10));
        contentValues.put("unread_msg_count", -1);
        contentValues.put("start_timestamp", Long.valueOf(j11));
        K().b(contentValues);
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsDialogs", "created dummy dialog for first message- startTime = " + j11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P0(o3 o3Var) {
        K().b(E0(o3Var));
        u7.c cVar = u7.c.f17176a;
        cVar.i("AmsDialogs", "Created new current dialog with ID: " + o3Var.g());
        C1(o3Var);
        B1(o3Var);
    }

    private e<Boolean> P1(String str, int i10, int i11, boolean z10) {
        o3 f10 = f(str);
        if (f10 != null) {
            long j10 = (long) f10.j();
            if (((long) i11) + j10 == ((long) i10)) {
                f10.G(i10);
                u7.c cVar = u7.c.f17176a;
                cVar.a("AmsDialogs", "Got an expected sequence!! last sequence = " + j10 + " gap = " + i11 + ", new current sequence : " + i10);
                t1(i10);
            } else {
                u7.c cVar2 = u7.c.f17176a;
                cVar2.a("AmsDialogs", "Failed! Got an unexpected sequence!! last sequence = " + j10 + " gap = " + i11 + ", new unexpected sequence : " + i10);
                return null;
            }
        }
        return K0(str, i10, i11, z10, f10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void Q0(String str, String str2) {
        K().m("brand_id = ? AND dialog_id = ?", new String[]{str, str2});
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsDialogs", "Finished removing dialog. Dialog: " + this.f25985e.remove(str2));
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int R0(o3 o3Var, o3 o3Var2) {
        return -Long.compare(o3Var.n(), o3Var2.n());
    }

    private boolean R1(o3 o3Var, boolean z10) {
        int j10 = o3Var.j() + 1;
        HashSet hashSet = new HashSet();
        while (this.f25986f.contains(Integer.valueOf(j10))) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsDialogs", "Waited sequence " + j10 + " this is the new last server sequence!");
            hashSet.add(Integer.valueOf(j10));
            o3Var.G(j10);
            j10++;
            z10 = true;
        }
        if (!hashSet.isEmpty()) {
            this.f25986f.removeAll(hashSet);
        }
        return z10;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0050 A[Catch:{ all -> 0x0043, all -> 0x0048, Exception -> 0x0054 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ gb.o3 S0(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 0
            android.database.Cursor r7 = r6.H0(r7)     // Catch:{ Exception -> 0x0054 }
            if (r7 == 0) goto L_0x004d
            boolean r1 = r7.moveToFirst()     // Catch:{ all -> 0x0043 }
            if (r1 == 0) goto L_0x004d
            gb.o3 r1 = r6.q1(r7)     // Catch:{ all -> 0x0043 }
            r6.q(r1)     // Catch:{ all -> 0x0043 }
            bb.u r2 = new bb.u     // Catch:{ all -> 0x0043 }
            sa.j0 r3 = r6.f25982b     // Catch:{ all -> 0x0043 }
            r2.<init>(r3)     // Catch:{ all -> 0x0043 }
            sa.j0 r3 = r6.f25982b     // Catch:{ all -> 0x0043 }
            gb.b0 r3 = r3.f28013d     // Catch:{ all -> 0x0043 }
            java.lang.String r4 = r1.e()     // Catch:{ all -> 0x0043 }
            o7.e r3 = r3.s1(r4)     // Catch:{ all -> 0x0043 }
            java.lang.Object r3 = r3.d()     // Catch:{ all -> 0x0043 }
            gb.e3 r3 = (gb.e3) r3     // Catch:{ all -> 0x0043 }
            sa.j0 r4 = r6.f25982b     // Catch:{ all -> 0x0043 }
            gb.z0 r4 = r4.f28014e     // Catch:{ all -> 0x0043 }
            java.lang.String r5 = r3.c()     // Catch:{ all -> 0x0043 }
            o7.e r4 = r4.o1(r5)     // Catch:{ all -> 0x0043 }
            java.lang.Object r4 = r4.d()     // Catch:{ all -> 0x0043 }
            java.util.ArrayList r4 = (java.util.ArrayList) r4     // Catch:{ all -> 0x0043 }
            r2.s(r3, r4)     // Catch:{ all -> 0x0043 }
            goto L_0x004e
        L_0x0043:
            r1 = move-exception
            r7.close()     // Catch:{ all -> 0x0048 }
            goto L_0x004c
        L_0x0048:
            r7 = move-exception
            r1.addSuppressed(r7)     // Catch:{ Exception -> 0x0054 }
        L_0x004c:
            throw r1     // Catch:{ Exception -> 0x0054 }
        L_0x004d:
            r1 = r0
        L_0x004e:
            if (r7 == 0) goto L_0x0053
            r7.close()     // Catch:{ Exception -> 0x0054 }
        L_0x0053:
            return r1
        L_0x0054:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: gb.z0.S0(java.lang.String):gb.o3");
    }

    private void S1(String str, int i10) {
        g.b(new j0(this, str, i10));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void T0(com.liveperson.infra.g gVar, o3 o3Var) {
        if (o3Var != null) {
            gVar.onSuccess(o3Var);
        } else {
            gVar.onError(new Exception("Dialog not found"));
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean U0(o3 o3Var) {
        return o3Var.v() && o3Var.c() == k.a.MESSAGING;
    }

    private void U1(o3 o3Var) {
        V1(o3Var, o3Var.j());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean V0(int i10, int i11, String str, o3 o3Var, boolean z10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("last_server_sequence", Integer.valueOf(i10));
        String[] strArr = {str};
        int p10 = K().p(contentValues, "dialog_id=? and last_server_sequence+" + i11 + " = " + i10, strArr);
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsDialogs", "update sequence " + i10 + " for " + str + ". gap = " + i11 + ". updated rows = " + p10);
        if (o3Var != null && z10) {
            C1(o3Var);
        }
        if (p10 > 0) {
            return Boolean.TRUE;
        }
        Cursor l10 = K().l("select last_server_sequence from dialogs where dialog_id =?", strArr);
        if (l10.moveToFirst()) {
            int i12 = l10.getInt(l10.getColumnIndex("last_server_sequence"));
            cVar.a("AmsDialogs", "No rows updated! last sequence stored in db : " + i12);
        }
        l10.close();
        return Boolean.FALSE;
    }

    private void V1(o3 o3Var, int i10) {
        g.b(new n0(this, i10, o3Var));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean W0() {
        Cursor l10 = K().l("select * from dialogs where dialog_id = ?", "KEY_WELCOME_DIALOG_ID");
        if (l10 != null) {
            try {
                if (l10.moveToFirst()) {
                    Boolean bool = Boolean.TRUE;
                    l10.close();
                    return bool;
                }
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
        }
        if (l10 != null) {
            l10.close();
        }
        return Boolean.FALSE;
        throw th;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X0(String str) {
        Iterator<o3> it = r1(K().i((String[]) null, "target_id=? and state in (?, ?) order by _id desc limit 1", new String[]{str, String.valueOf(f.OPEN.ordinal()), String.valueOf(f.PENDING.ordinal())}, (String) null, (String) null, (String) null)).iterator();
        while (it.hasNext()) {
            o3 next = it.next();
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsDialogs", "Setting current dialog for " + str + ". dialog id = " + next.g());
            k0(str, next);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y0(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(RemoteConfigConstants.ResponseFieldKey.STATE, Integer.valueOf(f.CLOSE.ordinal()));
        int p10 = K().p(contentValues, "state =? AND brand_id = ?", new String[]{String.valueOf(f.PENDING.ordinal()), str});
        u7.c.f17176a.a("AmsDialogs", String.format(Locale.ENGLISH, "Updated %d pending dialog as Closed on DB", new Object[]{Integer.valueOf(p10)}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o3 Z0(String str) {
        o3 o3Var = this.f25983c;
        if (o3Var != null && o3Var.b().equals(str)) {
            if ((o3Var.o() == f.OPEN || o3Var.o() == f.PENDING) && o3Var.c() == k.a.MESSAGING) {
                return o3Var;
            }
            u7.c.f17176a.d("AmsDialogs", r7.a.ERR_00000089, "queryActiveDialog: Impossible case! The active dialog is not open");
        }
        ArrayList<o3> r12 = r1(K().i((String[]) null, "target_id=? and state in (?, ?) and channel_type =? order by _id desc", new String[]{str, String.valueOf(f.OPEN.ordinal()), String.valueOf(f.PENDING.ordinal()), String.valueOf(k.a.MESSAGING.ordinal())}, (String) null, (String) null, (String) null));
        if (r12.size() == 0) {
            u7.c.f17176a.a("AmsDialogs", "queryActiveDialog: Active dialog not found in DB");
            return null;
        }
        if (r12.size() > 1) {
            u7.c.f17176a.p("AmsDialogs", "queryActiveDialog: More than 1 open dialogs found in DB");
        }
        o3 o3Var2 = r12.get(0);
        this.f25983c = o3Var2;
        return o3Var2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o3 a1(String str) {
        Cursor l10 = K().l("select * from dialogs where dialog_id = ?", str);
        if (l10 != null) {
            return q1(l10);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ArrayList b1(String str) {
        ArrayList<o3> arrayList;
        Cursor l10 = K().l("select * from dialogs where conversation_id = ?", str);
        if (l10 != null) {
            arrayList = r1(l10);
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            return arrayList;
        }
        return new ArrayList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ArrayList c1(String str) {
        return r1(K().i((String[]) null, "conversation_id=? and state in (?, ?) order by _id desc", new String[]{str, String.valueOf(f.OPEN.ordinal()), String.valueOf(f.PENDING.ordinal())}, (String) null, (String) null, (String) null));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void d1(ArrayList arrayList, o3 o3Var, com.liveperson.infra.g gVar, Void voidR) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsDialogs", "Finished updating " + arrayList.size() + " messages for dialog id " + o3Var.g());
        gVar.onSuccess(o3Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o3 e1(o3 o3Var, a.C0257a aVar, boolean z10) {
        o3 q12 = q1(K().i((String[]) null, "dialog_id=?", new String[]{o3Var.g()}, (String) null, (String) null, (String) null));
        if (q12 == null) {
            u7.c cVar = u7.c.f17176a;
            cVar.i("AmsDialogs", "Old dialog " + o3Var.g() + " does not exist in DB. creating new one closed conversation, close reason:" + o3Var.d() + ", close ts:" + o3Var.i());
            K().b(E0(o3Var));
        } else {
            f o10 = q12.o();
            f fVar = f.CLOSE;
            if (o10 != fVar) {
                u7.c.f17176a.a("AmsDialogs", "Closing current dialog.. ");
                q12.K(fVar);
                q12.A(o3Var.d());
                q12.F(o3Var.i());
                q12.y(o3Var.a());
                q12.I(aVar);
                K().p(E0(o3Var), "dialog_id=?", new String[]{String.valueOf(o3Var.g())});
                if (z10) {
                    A1(o3Var);
                }
                e i10 = this.f25982b.f28010a.i(o3Var.b());
                mb.i P = this.f25982b.P();
                if (i10 != null && i10.z() && q12.h() == f7.g.POST_SURVEY && P != null && P.F()) {
                    P.t();
                }
                z1(o3Var, o3Var.a());
            } else {
                if (o3Var.x() != aVar) {
                    o3Var.I(aVar);
                    K().p(E0(o3Var), "dialog_id=?", new String[]{String.valueOf(o3Var.g())});
                }
                if (z10) {
                    A1(o3Var);
                }
                z1(o3Var, o3Var.a());
                return null;
            }
        }
        return o3Var;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o3 f1(o3 o3Var) {
        K().b(E0(o3Var));
        C1(o3Var);
        u7.c.f17176a.a("AmsDialogs", "Finished updating dialog with server id");
        return o3Var;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g1(ContentValues contentValues, String str, o3 o3Var) {
        K().p(contentValues, "dialog_id=?", new String[]{String.valueOf(str)});
        C1(o3Var);
        u7.c cVar = u7.c.f17176a;
        u7.b bVar = u7.b.DIALOGS;
        cVar.c("AmsDialogs", bVar, "Updated new dialog's data in DB. Dialog: " + str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h1(String str, f fVar) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsDialogs", "update new state for dialog in DB: " + str + ", state: " + fVar);
        ContentValues contentValues = new ContentValues();
        contentValues.put(RemoteConfigConstants.ResponseFieldKey.STATE, Integer.valueOf(fVar.ordinal()));
        K().p(contentValues, "dialog_id=?", new String[]{String.valueOf(str)});
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0073  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void i1(java.lang.String r11, int r12) {
        /*
            r10 = this;
            o7.b r0 = r10.K()
            java.lang.String r7 = "concurrent_requests_counter"
            java.lang.String[] r1 = new java.lang.String[]{r7}
            r8 = 1
            java.lang.String[] r3 = new java.lang.String[r8]
            r9 = 0
            r3[r9] = r11
            java.lang.String r2 = "dialog_id = ? "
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
            java.lang.String r3 = "AmsDialogs"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0077 }
            r4.<init>()     // Catch:{ all -> 0x0077 }
            java.lang.String r5 = "update request for dialog in DB: "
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
        throw new UnsupportedOperationException("Method not decompiled: gb.z0.i1(java.lang.String, int):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j1(int i10, o3 o3Var) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("last_server_sequence", Integer.valueOf(i10));
        int p10 = K().p(contentValues, "dialog_id=?", new String[]{o3Var.g()});
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsDialogs", "update sequence in db " + i10 + " for " + o3Var.g() + " without gap. updated rows = " + p10);
        o3Var.G(i10);
        C1(o3Var);
    }

    private void k0(String str, o3 o3Var) {
        if (f(str) != null || o3Var != null) {
            l0(o3Var);
            C1(o3Var);
        }
    }

    private void l0(o3 o3Var) {
        if (!o3Var.u()) {
            F1(o3Var);
        }
        q(o3Var);
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsDialogs", "Putting dialog in dialogs ,ap. Dialog ID: " + o3Var.g() + " targetId: " + o3Var.q());
    }

    private boolean o0(String str, long j10, boolean z10) {
        int g10 = m7.b.g(x7.e.csatSurveyExpirationInMinutes);
        if (g10 == 0) {
            return z10;
        }
        long h10 = this.f25982b.f28010a.h(str);
        long j11 = h10 + j10;
        if (System.currentTimeMillis() - j11 <= TimeUnit.MINUTES.toMillis((long) g10)) {
            return z10;
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsDialogs", "Closing dialog - time expired for CSAT. endTime = " + j11 + " expirationInMinutes = " + g10);
        return false;
    }

    private o3 q1(Cursor cursor) {
        ArrayList<o3> r12 = r1(cursor);
        if (r12.size() == 1) {
            return r12.get(0);
        }
        return null;
    }

    @NonNull
    private static ArrayList<o3> r1(Cursor cursor) {
        ArrayList<o3> arrayList = new ArrayList<>();
        if (cursor != null) {
            try {
                if (cursor.moveToFirst()) {
                    do {
                        arrayList.add(new o3(cursor));
                    } while (cursor.moveToNext());
                }
            } catch (Exception e10) {
                u7.c.f17176a.e("AmsDialogs", r7.a.ERR_0000008A, "Exception while reading Dialogs.", e10);
            } catch (Throwable th2) {
                cursor.close();
                throw th2;
            }
            cursor.close();
        }
        return arrayList;
    }

    private void s1(String str) {
        o3 o3Var = this.f25983c;
        if (o3Var == null || !o3Var.w()) {
            this.f25985e.clear();
            this.f25983c = null;
            u7.c.f17176a.a("AmsDialogs", "removeAllDialogsFromMaps: Removing all dialogs");
            return;
        }
        u7.c cVar = u7.c.f17176a;
        cVar.p("AmsDialogs", "removeAllDialogsFromMaps: current dialog from brand " + str + " is active. Did not remove");
    }

    private void t1(int i10) {
        HashSet hashSet = new HashSet();
        Iterator<Integer> it = this.f25986f.iterator();
        while (it.hasNext()) {
            Integer next = it.next();
            if (next.intValue() <= i10) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("AmsDialogs", "Waited sequence " + next + " deleted after query messages!");
                hashSet.add(next);
            }
        }
        if (!hashSet.isEmpty()) {
            this.f25986f.removeAll(hashSet);
        }
    }

    private void u0(String str, String str2, f fVar, long j10) {
        o3 o3Var = new o3(str, str2);
        o3Var.B("TEMP_CONVERSATION");
        o3Var.D("TEMP_DIALOG");
        o3Var.z(k.a.MESSAGING);
        o3Var.E(f7.g.MAIN);
        o3Var.K(fVar);
        o3Var.C(h.NORMAL);
        o3Var.H(j10);
        l0(o3Var);
        ContentValues contentValues = new ContentValues();
        contentValues.put("dialog_type", o3Var.h().toString());
        g.b(new y0(this, contentValues, o3Var));
    }

    private void u1(String str) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsDialogs", "Removing temp dialog Id: TEMP_DIALOG target Id: " + str);
        o3 o3Var = this.f25983c;
        if (o3Var != null && o3Var.g().equals("TEMP_DIALOG")) {
            u7.b bVar = u7.b.DIALOGS;
            cVar.c("AmsDialogs", bVar, "removeDialog: Cleaning active dialog: " + this.f25983c.g());
            this.f25983c = null;
        }
        k(str, "TEMP_DIALOG");
    }

    private void x1(o3 o3Var, ArrayList<e7.a> arrayList, boolean z10, boolean z11, com.liveperson.infra.g<o3, Exception> gVar) {
        int i10;
        int i11;
        o3 o3Var2 = o3Var;
        ArrayList<e7.a> arrayList2 = arrayList;
        boolean z12 = z11;
        com.liveperson.infra.g<o3, Exception> gVar2 = gVar;
        if (arrayList.size() == 0) {
            u7.c.f17176a.a("AmsDialogs", "No messages in query response.");
            if (o3Var.j() == -1) {
                i11 = 0;
            } else {
                i11 = o3Var.j();
            }
            e<Boolean> P1 = P1(o3Var.g(), i11, 1, z12);
            if (P1 != null) {
                P1.c();
            }
            gVar2.onError(new Exception("Empty results - no messages"));
            return;
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i10 = -1;
                break;
            } else if (arrayList2.get(size).f18392a > -1) {
                i10 = arrayList2.get(size).f18392a;
                break;
            } else {
                size--;
            }
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsDialogs", o3Var.g() + " - Last sequence event received in query messages response: " + i10);
        if (i10 == -1 || i10 < o3Var.j()) {
            cVar.a("AmsDialogs", o3Var.g() + " - didn't receive any new sequence " + i10);
            if (o3Var.u()) {
                this.f25982b.f28012c.r3(arrayList2, o3Var.g()).g(new v0(arrayList2, o3Var2, gVar2)).c();
            } else {
                gVar2.onSuccess(o3Var2);
            }
        } else {
            e<Boolean> P12 = P1(o3Var.g(), i10, i10 - o3Var.j(), z12);
            if (P12 != null) {
                P12.d();
            }
            this.f25982b.f28012c.b1(arrayList, o3Var, this.f25982b.Q(o3Var.q()), o3Var.b(), o3Var.q(), o3Var.g(), o3Var.e(), this.f25982b.f28010a.h(o3Var.b()), z10, z11).c();
            gVar2.onSuccess(o3Var2);
        }
    }

    private static void z1(o3 o3Var, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DIALOG_TARGET_ID", o3Var.q());
        bundle.putString("DIALOG_ID", o3Var.g());
        bundle.putString("KEY_DIALOG_ASSIGNED_AGENT", str);
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsDialogs", "Sending dialog autoClosed update with : " + bundle);
        a0.b("BROADCAST_UPDATE_DIALOG_CLOSED", bundle);
    }

    public e<o3> C0(String str) {
        return new e<>(new q0(this, str));
    }

    public String D0() {
        return this.f25984d;
    }

    public void E1(String str) {
        this.f25984d = str;
    }

    public void F0(String str, com.liveperson.infra.g<o3, Exception> gVar) {
        o3 o3Var = this.f25985e.get(str);
        if (o3Var != null) {
            gVar.onSuccess(o3Var);
        } else {
            n1(str).g(new d0(gVar)).c();
        }
    }

    public void F1(o3 o3Var) {
        if (o3Var != null && !o3Var.c().equals(k.a.COBROWSE)) {
            o3 o3Var2 = this.f25983c;
            if (o3Var2 != null && !o3Var2.g().equals(o3Var.g())) {
                u7.c cVar = u7.c.f17176a;
                u7.b bVar = u7.b.DIALOGS;
                cVar.c("AmsDialogs", bVar, "Setting a new active dialog: " + o3Var.g());
            }
            this.f25985e.put(o3Var.g(), o3Var);
            this.f25983c = o3Var;
        }
    }

    public ArrayList<o3> G0(String str) {
        ArrayList<o3> arrayList = new ArrayList<>();
        if (str == null) {
            return arrayList;
        }
        for (Map.Entry<String, o3> value : this.f25985e.entrySet()) {
            o3 o3Var = (o3) value.getValue();
            if (str.equals(o3Var.e())) {
                arrayList.add(o3Var);
            }
        }
        return arrayList;
    }

    public nb.b I0() {
        return this.f25987g;
    }

    public void I1() {
        for (o3 p10 : this.f25985e.values()) {
            p10.p().q();
        }
    }

    public e<o3> J1(f3 f3Var, o3 o3Var, boolean z10) {
        u7.c cVar = u7.c.f17176a;
        u7.b bVar = u7.b.DIALOGS;
        cVar.c("AmsDialogs", bVar, "updateClosedDialog: Closing dialog: " + o3Var.g());
        f fVar = f.CLOSE;
        o3Var.K(fVar);
        boolean H1 = H1(o3Var.d(), o3Var.q(), o3Var.i(), z10);
        a.C0257a m02 = b0.m0(f3Var, H1);
        o3 o3Var2 = this.f25985e.get(o3Var.g());
        if (o3Var2 != null) {
            if (o3Var2.o() != fVar) {
                cVar.c("AmsDialogs", bVar, "Closing dialog " + o3Var2.g() + ", close reason:" + o3Var.d() + ", close ts:" + o3Var.i());
                o3Var2.p().d();
                o3Var2.A(o3Var.d());
                o3Var2.F(o3Var.i());
                o3Var2.y(o3Var.a());
                o3Var2.K(fVar);
            }
            o3Var2.I(m02);
        }
        o3 o3Var3 = this.f25983c;
        if (o3Var3 != null && o3Var3.g().equals(o3Var.g())) {
            cVar.c("AmsDialogs", bVar, "updateClosedDialog: Cleaning active dialog: " + this.f25983c.g());
            this.f25983c = null;
        }
        return new e<>(new r0(this, o3Var, m02, H1));
    }

    public e<o3> K1(f3 f3Var, boolean z10) {
        return J1(f3Var, A0(f3Var).get(0), z10);
    }

    public e<Boolean> L0() {
        return new e<>(new i0(this));
    }

    public e<o3> L1(f3 f3Var) {
        o3 o3Var;
        if (this.f25982b.P().e()) {
            o3Var = f("OFFLINE_DIALOG");
            o3 f10 = f("TEMP_DIALOG");
            if (o3Var == null) {
                o3Var = f10;
            } else if (f10 != null) {
                o3Var.l().a(f10.l().d());
                f10.l().c();
            }
        } else {
            o3Var = f("TEMP_DIALOG");
        }
        if (o3Var == null) {
            return null;
        }
        k(f3Var.f25607c, "OFFLINE_DIALOG");
        u1(f3Var.f25607c);
        o3Var.K(f.parse(f3Var.f25609e));
        o3Var.J(f3Var.f25616l);
        o3Var.D(com.liveperson.api.response.model.i.c(f3Var));
        o3Var.B(f3Var.f25605a);
        o3Var.C(f3Var.f25620p);
        o3Var.H(f3Var.f25610f);
        o3Var.y(f3Var.c());
        l0(o3Var);
        return new e<>(new l0(this, o3Var));
    }

    public void N1(String str, f fVar) {
        o3 u10 = u();
        if (u10 != null) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsDialogs", "update dialog state, new state = " + fVar);
            u10.K(fVar);
        }
        g.b(new u0(this, str, fVar));
    }

    public void O1(f3 f3Var) {
        Iterator<o3> it = A0(f3Var).iterator();
        while (it.hasNext()) {
            M1(it.next(), f3Var);
        }
    }

    public void Q1(String str, int i10) {
        o3 f10 = f(str);
        if (f10 != null && f10.j() != i10) {
            boolean z10 = false;
            long j10 = (long) f10.j();
            if (1 + j10 == ((long) i10)) {
                f10.G(i10);
                u7.c cVar = u7.c.f17176a;
                cVar.a("AmsDialogs", "Got an expected sequence!! last sequence = " + j10 + " (1) , new current sequence : " + i10);
                z10 = true;
            } else {
                u7.c cVar2 = u7.c.f17176a;
                cVar2.a("AmsDialogs", "Failed! Got an unexpected sequence!! last sequence = " + j10 + " (1),  new unexpected sequence : " + i10);
                this.f25986f.add(Integer.valueOf(i10));
            }
            if (R1(f10, z10)) {
                u7.c cVar3 = u7.c.f17176a;
                cVar3.a("AmsDialogs", "Running update last server sequence in db command. new last sequence = " + f10.j());
                U1(f10);
            }
        }
    }

    public void T1(o3 o3Var, int i10) {
        if (o3Var != null && o3Var.c() == k.a.COBROWSE) {
            V1(o3Var, i10);
        }
    }

    @Nullable
    public o3 f(String str) {
        return this.f25985e.get(str);
    }

    public void k(String str, String str2) {
        o3 o3Var = this.f25985e.get(str2);
        if (o3Var == null || !o3Var.q().equals(str)) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsDialogs", "Dialog not found in cache: " + str2);
            return;
        }
        this.f25985e.remove(str2);
        u7.c cVar2 = u7.c.f17176a;
        cVar2.a("AmsDialogs", "Removed dialog from cache: " + str2);
    }

    public void k1(String str) {
        g.b(new w0(this, str));
    }

    public void l1(String str) {
        o3 o3Var = this.f25983c;
        if (o3Var != null && (o3Var.o() == f.PENDING || o3Var.o() == f.QUEUED)) {
            o3Var.K(f.CLOSE);
            o3Var.F(s9.e.b());
        }
        g.b(new p0(this, str));
    }

    public void m0(String str) {
        o3 f10 = f(str);
        if (f10 != null) {
            int s10 = f10.s() + 1;
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsDialogs", "adding update request in progress for dialog: " + str + ", requests in progress: " + s10);
            f10.M(s10);
        }
        S1(str, 1);
    }

    public e<o3> m1(String str) {
        return new e<>(new h0(this, str));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0053, code lost:
        if (r0 != 2) goto L_0x0074;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean n0(java.lang.String r10) {
        /*
            r9 = this;
            sa.j0 r0 = r9.f25982b
            com.liveperson.infra.d r0 = r0.E()
            com.liveperson.infra.n r1 = r0.d()
            com.liveperson.infra.n r2 = com.liveperson.infra.n.OPEN
            r3 = 0
            if (r1 != r2) goto L_0x0010
            return r3
        L_0x0010:
            android.database.Cursor r10 = r9.H0(r10)
            if (r10 == 0) goto L_0x0079
            int r1 = r10.getCount()
            r2 = 1
            if (r1 != r2) goto L_0x0076
            boolean r1 = r10.moveToFirst()
            if (r1 == 0) goto L_0x0076
            gb.o3 r10 = r9.q1(r10)
            java.lang.String r1 = r10.g()
            java.lang.String r4 = "TEMP_DIALOG"
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L_0x0034
            return r3
        L_0x0034:
            boolean r1 = r0.f()
            if (r1 == 0) goto L_0x0074
            int r1 = r0.c()
            long r4 = (long) r1
            r6 = 86400000(0x5265c00, double:4.2687272E-316)
            long r4 = r4 * r6
            int[] r1 = gb.z0.c.f25997b
            com.liveperson.infra.m r0 = r0.b()
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r2) goto L_0x0056
            r1 = 2
            if (r0 == r1) goto L_0x0064
            goto L_0x0074
        L_0x0056:
            long r0 = r10.i()
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 - r4
            int r8 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r8 >= 0) goto L_0x0064
            r2 = 0
        L_0x0064:
            long r0 = r10.n()
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 - r4
            int r10 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r10 >= 0) goto L_0x0072
            goto L_0x0079
        L_0x0072:
            r3 = r2
            goto L_0x0079
        L_0x0074:
            r3 = 1
            goto L_0x0079
        L_0x0076:
            r10.close()
        L_0x0079:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: gb.z0.n0(java.lang.String):boolean");
    }

    public e<o3> n1(String str) {
        return new e<>(new t0(this, str));
    }

    public e<ArrayList<o3>> o1(String str) {
        return new e<>(new x0(this, str));
    }

    public void p0() {
        for (o3 p10 : this.f25985e.values()) {
            p10.p().f();
        }
        this.f25986f.clear();
        this.f25985e.clear();
        this.f25983c = null;
    }

    public e<ArrayList<o3>> p1(String str) {
        return new e<>(new o0(this, str));
    }

    public void q(o3 o3Var) {
        this.f25985e.put(o3Var.g(), o3Var);
    }

    public e<Integer> q0(String str) {
        s1(str);
        return new e<>(new b(str));
    }

    public e<Integer> r0(String str) {
        s1(str);
        return new e<>(new a(str));
    }

    public void s0() {
        u.r();
    }

    public void t0() {
        o3 o3Var;
        o3 o3Var2 = this.f25983c;
        if (!(o3Var2 == null || (o3Var = this.f25985e.get(o3Var2.g())) == null)) {
            o3Var.K(f.CLOSE);
        }
        this.f25983c = null;
    }

    @Nullable
    public o3 u() {
        o3 o3Var = this.f25983c;
        if (o3Var == null || !o3Var.u()) {
            return o3Var;
        }
        return null;
    }

    public void v0(String str, String str2, String str3, long j10, long j11) {
        g.b(new c0(this, str, str3, str2, j10, j11));
    }

    public void v1(String str) {
        o3 f10 = f(str);
        if (f10 != null) {
            int s10 = f10.s() - 1;
            u7.c.f17176a.a("AmsDialogs", "removing update request for dialog ID: " + str + ", requests in progress: " + s10);
            f10.M(s10);
        }
        S1(str, -1);
    }

    public void w0(o3 o3Var) {
        g.b(new f0(this, o3Var));
    }

    public void w1(String str) {
        o3 f10 = f(str);
        if (f10 != null) {
            f10.p().n();
        }
    }

    public void x0(String str, String str2, long j10) {
        u0(str, str2, f.PENDING, j10);
    }

    public void y0(String str, String str2, long j10) {
        u0(str, str2, f.QUEUED, j10);
    }

    public void y1(@Nullable String str, @NonNull ArrayList<e7.a> arrayList, boolean z10, boolean z11, @NonNull com.liveperson.infra.g<o3, Exception> gVar) {
        o3 f10 = f(str);
        if (f10 == null) {
            o3 d10 = n1(str).d();
            if (d10 != null) {
                x1(d10, arrayList, z10, z11, gVar);
                return;
            }
            return;
        }
        x1(f10, arrayList, z10, z11, gVar);
    }

    public e<Void> z0(String str, String str2) {
        return new e<>(new g0(this, str, str2));
    }
}
