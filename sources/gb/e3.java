package gb;

import android.database.Cursor;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.liveperson.api.response.model.i;
import f7.a;
import f7.b;
import f7.c;
import f7.h;
import java.util.ArrayList;
import java.util.List;

public class e3 {

    /* renamed from: a  reason: collision with root package name */
    private String f25557a;

    /* renamed from: b  reason: collision with root package name */
    private List<String> f25558b;

    /* renamed from: c  reason: collision with root package name */
    private String f25559c;

    /* renamed from: d  reason: collision with root package name */
    private String f25560d;

    /* renamed from: e  reason: collision with root package name */
    private c f25561e;

    /* renamed from: f  reason: collision with root package name */
    private h f25562f;

    /* renamed from: g  reason: collision with root package name */
    private long f25563g;

    /* renamed from: h  reason: collision with root package name */
    private int f25564h;

    /* renamed from: i  reason: collision with root package name */
    private long f25565i;

    /* renamed from: j  reason: collision with root package name */
    private long f25566j;

    /* renamed from: k  reason: collision with root package name */
    private int f25567k;

    /* renamed from: l  reason: collision with root package name */
    private a.C0257a f25568l;

    /* renamed from: m  reason: collision with root package name */
    private int f25569m;

    /* renamed from: n  reason: collision with root package name */
    private b f25570n;

    /* renamed from: o  reason: collision with root package name */
    private k4 f25571o;

    public e3(String str, String str2) {
        this.f25562f = h.NORMAL;
        this.f25564h = -1;
        this.f25566j = -1;
        this.f25568l = a.C0257a.NO_VALUE;
        this.f25569m = 0;
        this.f25570n = null;
        this.f25558b = new ArrayList();
        this.f25559c = str;
        this.f25560d = str2;
        this.f25571o = new k4(str);
    }

    public String a() {
        return this.f25560d;
    }

    public b b() {
        return this.f25570n;
    }

    public String c() {
        return this.f25557a;
    }

    public h d() {
        return this.f25562f;
    }

    public long e() {
        return this.f25566j;
    }

    public int f() {
        return this.f25564h;
    }

    public long g() {
        return this.f25563g;
    }

    public long h() {
        return this.f25565i;
    }

    public c i() {
        return this.f25561e;
    }

    public k4 j() {
        return this.f25571o;
    }

    public String k() {
        return this.f25559c;
    }

    public int l() {
        return this.f25567k;
    }

    public int m() {
        return this.f25569m;
    }

    public boolean n() {
        return this.f25561e == c.OPEN;
    }

    public a.C0257a o() {
        u7.c cVar = u7.c.f17176a;
        cVar.a("Conversation", "isShowedCSAT:" + this.f25568l);
        return this.f25568l;
    }

    public void p(b bVar) {
        this.f25570n = bVar;
    }

    public void q(String str) {
        this.f25557a = str;
    }

    public void r(h hVar) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("Conversation", "Setting conversation ttr type: " + hVar);
        this.f25562f = hVar;
    }

    public void s(long j10) {
        this.f25566j = j10;
    }

    public void t(long j10) {
        this.f25563g = j10;
    }

    public void u(a.C0257a aVar) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("Conversation", "setShowedCSAT:" + aVar);
        this.f25568l = aVar;
    }

    public void v(long j10) {
        this.f25565i = j10;
    }

    public void w(c cVar) {
        this.f25561e = cVar;
    }

    public void x(int i10) {
        this.f25567k = i10;
    }

    public void y(int i10) {
        this.f25569m = i10;
    }

    public e3(f3 f3Var) {
        this(f3Var.f25607c, f3Var.f25606b);
        this.f25557a = f3Var.f25605a;
        for (i iVar : f3Var.f25612h) {
            this.f25558b.add(iVar.f18020d);
        }
        this.f25563g = f3Var.f25610f;
        this.f25561e = f3Var.f25609e;
        this.f25562f = f3Var.f25620p;
        this.f25565i = f3Var.f25616l;
        this.f25567k = f3Var.f25619o;
        this.f25570n = f3Var.f25614j;
        this.f25566j = f3Var.f25615k;
    }

    public e3(Cursor cursor) {
        this(cursor.getString(cursor.getColumnIndex("target_id")), cursor.getString(cursor.getColumnIndex(com.liveperson.infra.i.KEY_BRAND_ID)));
        this.f25557a = cursor.getString(cursor.getColumnIndex("conversation_id"));
        this.f25561e = c.parse(cursor.getInt(cursor.getColumnIndex(RemoteConfigConstants.ResponseFieldKey.STATE)));
        this.f25563g = cursor.getLong(cursor.getColumnIndex("request_id"));
        int i10 = cursor.getInt(cursor.getColumnIndex("ttr_type"));
        if (i10 != -1) {
            this.f25562f = h.values()[i10];
        }
        this.f25568l = a.C0257a.parse(cursor.getInt(cursor.getColumnIndex("csat_status")));
        this.f25566j = cursor.getLong(cursor.getColumnIndex("end_timestamp"));
        int i11 = cursor.getInt(cursor.getColumnIndex("close_reason"));
        if (i11 != -1) {
            this.f25570n = b.values()[i11];
        }
        this.f25567k = cursor.getInt(cursor.getColumnIndex("unread_msg_count"));
        this.f25565i = cursor.getLong(cursor.getColumnIndex("start_timestamp"));
        this.f25569m = cursor.getInt(cursor.getColumnIndex("concurrent_requests_counter"));
    }
}
