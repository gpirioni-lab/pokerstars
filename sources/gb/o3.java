package gb;

import android.database.Cursor;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.liveperson.api.response.model.i;
import com.liveperson.api.response.model.k;
import com.liveperson.api.response.model.m;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import f7.a;
import f7.b;
import f7.f;
import f7.g;
import f7.h;
import u7.c;

public class o3 {

    /* renamed from: a  reason: collision with root package name */
    private String f25773a;

    /* renamed from: b  reason: collision with root package name */
    private String f25774b;

    /* renamed from: c  reason: collision with root package name */
    private g f25775c;

    /* renamed from: d  reason: collision with root package name */
    private k.a f25776d;

    /* renamed from: e  reason: collision with root package name */
    private m f25777e;

    /* renamed from: f  reason: collision with root package name */
    private String f25778f;

    /* renamed from: g  reason: collision with root package name */
    private String f25779g;

    /* renamed from: h  reason: collision with root package name */
    private f f25780h;

    /* renamed from: i  reason: collision with root package name */
    private h f25781i;

    /* renamed from: j  reason: collision with root package name */
    private String f25782j;

    /* renamed from: k  reason: collision with root package name */
    private long f25783k;

    /* renamed from: l  reason: collision with root package name */
    private int f25784l;

    /* renamed from: m  reason: collision with root package name */
    private long f25785m;

    /* renamed from: n  reason: collision with root package name */
    private long f25786n;

    /* renamed from: o  reason: collision with root package name */
    private int f25787o;

    /* renamed from: p  reason: collision with root package name */
    private a.C0257a f25788p;

    /* renamed from: q  reason: collision with root package name */
    private int f25789q;

    /* renamed from: r  reason: collision with root package name */
    private b f25790r;

    /* renamed from: s  reason: collision with root package name */
    private k4 f25791s;

    /* renamed from: t  reason: collision with root package name */
    private c4 f25792t;

    public o3(String str, String str2) {
        this.f25777e = new m();
        this.f25781i = h.NORMAL;
        this.f25784l = -1;
        this.f25786n = -1;
        this.f25788p = a.C0257a.NO_VALUE;
        this.f25789q = 0;
        this.f25790r = null;
        this.f25792t = new c4();
        this.f25778f = str;
        this.f25779g = str2;
        this.f25791s = new k4(str);
        this.f25776d = k.a.MESSAGING;
    }

    public static boolean t(b bVar) {
        return bVar == b.TIMEOUT || bVar == b.SYSTEM;
    }

    public void A(b bVar) {
        c cVar = c.f17176a;
        cVar.a("Dialog", "Dialog " + this.f25774b + " prev " + this.f25790r + " new " + bVar);
        this.f25790r = bVar;
    }

    public void B(String str) {
        this.f25773a = str;
    }

    public void C(h hVar) {
        c cVar = c.f17176a;
        cVar.a("Dialog", "Setting conversation ttr type: " + hVar);
        this.f25781i = hVar;
    }

    public void D(String str) {
        this.f25774b = str;
    }

    public void E(g gVar) {
        this.f25775c = gVar;
    }

    public void F(long j10) {
        this.f25786n = j10;
    }

    public void G(int i10) {
        if (i10 > this.f25784l) {
            this.f25784l = i10;
        }
    }

    public void H(long j10) {
        this.f25783k = j10;
    }

    public void I(a.C0257a aVar) {
        c cVar = c.f17176a;
        cVar.a("Dialog", "setShowedCSAT:" + aVar);
        this.f25788p = aVar;
    }

    public void J(long j10) {
        this.f25785m = j10;
    }

    public void K(f fVar) {
        if (this.f25780h != fVar) {
            c cVar = c.f17176a;
            u7.b bVar = u7.b.DIALOGS;
            cVar.c("Dialog", bVar, "Changing state from '" + this.f25780h + "' to '" + fVar + "' of dialog: " + this.f25774b);
        }
        this.f25780h = fVar;
    }

    public void L(int i10) {
        this.f25787o = i10;
    }

    public void M(int i10) {
        this.f25789q = i10;
    }

    public String a() {
        return this.f25782j;
    }

    public String b() {
        return this.f25779g;
    }

    public k.a c() {
        return this.f25776d;
    }

    public b d() {
        return this.f25790r;
    }

    public String e() {
        return this.f25773a;
    }

    public boolean equals(Object obj) {
        return ((obj instanceof o3) && ((o3) obj).g().equals(g())) || super.equals(obj);
    }

    public h f() {
        return this.f25781i;
    }

    public String g() {
        return this.f25774b;
    }

    public g h() {
        return this.f25775c;
    }

    public long i() {
        return this.f25786n;
    }

    public int j() {
        return this.f25784l;
    }

    public m k() {
        return this.f25777e;
    }

    public c4 l() {
        return this.f25792t;
    }

    public long m() {
        return this.f25783k;
    }

    public long n() {
        return this.f25785m;
    }

    public f o() {
        return this.f25780h;
    }

    public k4 p() {
        return this.f25791s;
    }

    public String q() {
        return this.f25778f;
    }

    public int r() {
        return this.f25787o;
    }

    public int s() {
        return this.f25789q;
    }

    public String toString() {
        return "Dialog: {conversationId: " + this.f25773a + ", dialogId: " + this.f25774b + ", state: " + this.f25780h + ", type: " + this.f25775c + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    public boolean u() {
        return this.f25780h == f.CLOSE;
    }

    public boolean v() {
        return this.f25780h == f.OPEN;
    }

    public boolean w() {
        f fVar = this.f25780h;
        return fVar == f.OPEN || fVar == f.PENDING;
    }

    public a.C0257a x() {
        c cVar = c.f17176a;
        cVar.a("Dialog", "isShowedCSAT:" + this.f25788p);
        return this.f25788p;
    }

    public void y(String str) {
        this.f25782j = str;
    }

    public void z(k.a aVar) {
        this.f25776d = aVar;
    }

    @Deprecated
    public o3(f3 f3Var) {
        this(f3Var.f25607c, f3Var.f25606b);
        c cVar = c.f17176a;
        cVar.d("Dialog", r7.a.ERR_00000063, "The new UMS is not with us, we're communicating with a legacy UMS");
        this.f25773a = f3Var.f25605a;
        this.f25774b = i.c(f3Var);
        this.f25775c = g.MAIN;
        this.f25776d = k.a.MESSAGING;
        this.f25783k = f3Var.f25610f;
        this.f25780h = f.parse(f3Var.f25609e);
        this.f25781i = f3Var.f25620p;
        this.f25782j = f3Var.c();
        this.f25785m = f3Var.f25616l;
        this.f25787o = f3Var.f25619o;
        this.f25790r = f3Var.f25614j;
        cVar.a("Dialog", "Dialog " + this.f25774b + " reason " + this.f25790r);
        this.f25786n = f3Var.f25615k;
    }

    public o3(Cursor cursor) {
        this(cursor.getString(cursor.getColumnIndex("target_id")), cursor.getString(cursor.getColumnIndex(com.liveperson.infra.i.KEY_BRAND_ID)));
        this.f25773a = cursor.getString(cursor.getColumnIndex("conversation_id"));
        this.f25774b = cursor.getString(cursor.getColumnIndex("dialog_id"));
        this.f25775c = g.parse(cursor.getString(cursor.getColumnIndex("dialog_type")));
        this.f25776d = k.a.parse(cursor.getString(cursor.getColumnIndex("channel_type")));
        this.f25780h = f.values()[cursor.getInt(cursor.getColumnIndex(RemoteConfigConstants.ResponseFieldKey.STATE))];
        this.f25783k = cursor.getLong(cursor.getColumnIndex("request_id"));
        this.f25784l = cursor.getInt(cursor.getColumnIndex("last_server_sequence"));
        this.f25782j = cursor.getString(cursor.getColumnIndex("assigned_agent_id"));
        int i10 = cursor.getInt(cursor.getColumnIndex("ttr_type"));
        if (i10 != -1) {
            this.f25781i = h.values()[i10];
        }
        this.f25788p = a.C0257a.parse(cursor.getInt(cursor.getColumnIndex("csat_status")));
        this.f25786n = cursor.getLong(cursor.getColumnIndex("end_timestamp"));
        int i11 = cursor.getInt(cursor.getColumnIndex("close_reason"));
        if (i11 != -1) {
            this.f25790r = b.values()[i11];
        }
        c cVar = c.f17176a;
        cVar.a("Dialog", "Dialog " + this.f25774b + " reason " + this.f25790r + " closeReasonInt " + this.f25790r);
        this.f25787o = cursor.getInt(cursor.getColumnIndex("unread_msg_count"));
        this.f25785m = cursor.getLong(cursor.getColumnIndex("start_timestamp"));
        this.f25789q = cursor.getInt(cursor.getColumnIndex("concurrent_requests_counter"));
    }

    public o3(i iVar, f3 f3Var) {
        this(f3Var.f25607c, f3Var.f25606b);
        if (iVar.f18030n) {
            this.f25780h = f.OPEN;
        } else {
            this.f25780h = f.CLOSE;
        }
        this.f25777e = iVar.f18023g;
        this.f25773a = iVar.f18021e;
        this.f25774b = iVar.f18020d;
        this.f25775c = iVar.f18024h;
        this.f25776d = iVar.f18040a;
        this.f25790r = iVar.f18031o;
        c cVar = c.f17176a;
        cVar.a("Dialog", "Dialog " + this.f25774b + " reason " + this.f25790r);
        this.f25780h = iVar.f18018b;
        this.f25783k = f3Var.f25610f;
        this.f25781i = f3Var.f25620p;
        this.f25782j = f3Var.c();
        this.f25785m = iVar.f18027k;
        this.f25786n = iVar.f18029m;
        this.f25787o = f3Var.f25619o;
    }
}
