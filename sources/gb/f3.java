package gb;

import bb.u;
import com.liveperson.api.response.model.e;
import com.liveperson.api.response.model.f;
import com.liveperson.api.response.model.g;
import com.liveperson.api.response.model.i;
import com.liveperson.api.response.model.m;
import com.liveperson.api.response.model.o;
import com.liveperson.api.response.model.p;
import f7.a;
import f7.b;
import f7.c;
import f7.h;
import java.util.ArrayList;
import java.util.Arrays;

public class f3 implements Comparable<f3> {

    /* renamed from: a  reason: collision with root package name */
    public String f25605a;

    /* renamed from: b  reason: collision with root package name */
    public String f25606b;

    /* renamed from: c  reason: collision with root package name */
    public String f25607c;

    /* renamed from: d  reason: collision with root package name */
    public String f25608d;

    /* renamed from: e  reason: collision with root package name */
    public c f25609e;

    /* renamed from: f  reason: collision with root package name */
    public long f25610f;

    /* renamed from: g  reason: collision with root package name */
    public m f25611g;

    /* renamed from: h  reason: collision with root package name */
    public i[] f25612h;

    /* renamed from: i  reason: collision with root package name */
    public a f25613i;

    /* renamed from: j  reason: collision with root package name */
    public b f25614j;

    /* renamed from: k  reason: collision with root package name */
    public long f25615k;

    /* renamed from: l  reason: collision with root package name */
    public long f25616l;

    /* renamed from: m  reason: collision with root package name */
    public long f25617m;

    /* renamed from: n  reason: collision with root package name */
    public long f25618n;

    /* renamed from: o  reason: collision with root package name */
    public int f25619o;

    /* renamed from: p  reason: collision with root package name */
    public h f25620p;

    /* renamed from: q  reason: collision with root package name */
    public long f25621q;

    /* renamed from: r  reason: collision with root package name */
    public u.g f25622r;

    public f3(c cVar, o oVar, String str) {
        this.f25605a = oVar.f18053a;
        this.f25606b = str;
        this.f25607c = str;
        this.f25608d = d(oVar.f18055c.f18001a);
        p pVar = oVar.f18055c.f18011k;
        this.f25620p = h.valueOf(pVar != null ? pVar.f18056a : "");
        this.f25609e = cVar;
        f fVar = oVar.f18055c;
        this.f25611g = fVar.f18001a;
        this.f25610f = -1;
        this.f25613i = fVar.f18006f;
        this.f25614j = fVar.f18007g;
        this.f25615k = fVar.f18005e;
        this.f25616l = fVar.f18004d;
        this.f25617m = (long) (fVar.f18011k.f18057b * 1000);
        this.f25618n = fVar.f18013m;
        g gVar = fVar.f18012l;
        if (gVar != null) {
            this.f25621q = gVar.f18016b;
        }
        this.f25622r = u.g.UMS;
        i[] iVarArr = fVar.f18008h;
        this.f25612h = iVarArr;
        if (iVarArr == null) {
            u7.c.f17176a.d("ConversationData", r7.a.ERR_00000061, "The data from server did not include any dialog, injecting an inducted dialog from the conversation's data");
            this.f25612h = i.d(this);
        }
        i[] iVarArr2 = this.f25612h;
        if (iVarArr2.length == 1 && iVarArr2[0].f18018b == f7.f.OPEN && this.f25609e == c.CLOSE) {
            this.f25612h = i.d(this);
        }
    }

    private String d(m mVar) {
        String[] strArr = mVar.f18043a;
        if (strArr != null && strArr.length > 0) {
            return strArr[0];
        }
        u7.c cVar = u7.c.f17176a;
        r7.a aVar = r7.a.ERR_00000062;
        cVar.d("ConversationData", aVar, "Failed to retrieve the consumer id for conversation: " + cVar.m(mVar));
        return "";
    }

    /* renamed from: a */
    public int compareTo(f3 f3Var) {
        int i10 = ((this.f25616l - f3Var.f25616l) > 0 ? 1 : ((this.f25616l - f3Var.f25616l) == 0 ? 0 : -1));
        if (i10 < 0) {
            return 1;
        }
        return i10 > 0 ? -1 : 0;
    }

    public String c() {
        m mVar = this.f25611g;
        if (mVar != null) {
            String[] strArr = mVar.f18048f;
            if (strArr.length > 0) {
                return strArr[0];
            }
        }
        if (mVar != null) {
            String[] strArr2 = mVar.f18044b;
            if (strArr2.length > 0) {
                return strArr2[0];
            }
        }
        return "";
    }

    public void g(ArrayList<o3> arrayList) {
        if (arrayList != null && arrayList.size() > 0) {
            int size = arrayList.size();
            i[] iVarArr = new i[size];
            for (int i10 = 0; i10 < size; i10++) {
                iVarArr[i10] = new i(arrayList.get(i10));
            }
            this.f25612h = iVarArr;
        }
    }

    public String toString() {
        return "{ data: {conversationId: " + this.f25605a + ", state: " + this.f25609e + ", dialogs: " + Arrays.toString(this.f25612h) + "} }";
    }

    public f3(e eVar, String str) {
        this.f25605a = eVar.f18009i;
        this.f25606b = str;
        this.f25607c = str;
        this.f25608d = d(eVar.f18001a);
        this.f25620p = h.NORMAL;
        this.f25609e = eVar.a();
        this.f25611g = eVar.f18001a;
        this.f25610f = -1;
        this.f25613i = eVar.f18006f;
        this.f25614j = eVar.f18007g;
        this.f25615k = eVar.f18005e;
        this.f25616l = eVar.f18004d;
        this.f25621q = -1;
        this.f25619o = 0;
        this.f25622r = u.g.INCA;
        this.f25612h = eVar.f18008h;
    }

    public f3(String str, e3 e3Var) {
        this(str, e3Var, (ArrayList<o3>) new ArrayList());
    }

    public f3(String str, e3 e3Var, ArrayList<o3> arrayList) {
        this.f25606b = str;
        this.f25605a = e3Var.c();
        this.f25607c = e3Var.k();
        this.f25620p = h.NORMAL;
        this.f25609e = e3Var.i();
        this.f25610f = -1;
        this.f25614j = e3Var.b();
        this.f25615k = e3Var.e();
        g(arrayList);
    }

    public f3() {
    }
}
