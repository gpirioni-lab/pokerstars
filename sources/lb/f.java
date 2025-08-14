package lb;

import b7.b;
import b7.l;
import com.liveperson.api.response.model.h;
import f7.e;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public class f extends b<l.b, f> {

    /* renamed from: d  reason: collision with root package name */
    private String f26514d;

    /* renamed from: e  reason: collision with root package name */
    private String f26515e;

    /* renamed from: f  reason: collision with root package name */
    private e f26516f;

    /* renamed from: g  reason: collision with root package name */
    private l.c f26517g = l.c.AcceptStatusEvent;

    /* renamed from: h  reason: collision with root package name */
    private List<Integer> f26518h;

    /* renamed from: i  reason: collision with root package name */
    private h f26519i = null;

    class a extends x8.a<l.b, f> {
        a() {
        }

        public String a() {
            return "ms.PublishEventResponse";
        }

        /* access modifiers changed from: protected */
        /* renamed from: i */
        public boolean f(l.b bVar) {
            return true;
        }

        /* access modifiers changed from: protected */
        /* renamed from: j */
        public l.b h(JSONObject jSONObject) throws JSONException {
            return new l.b(jSONObject);
        }
    }

    public f(String str, String str2, String str3, e eVar, List<Integer> list) {
        super(str);
        this.f26514d = str2;
        this.f26515e = str3;
        this.f26516f = eVar;
        this.f26518h = list;
    }

    /* access modifiers changed from: protected */
    public String e() {
        int[] iArr = new int[this.f26518h.size()];
        int i10 = 0;
        for (Integer intValue : this.f26518h) {
            iArr[i10] = intValue.intValue();
            i10++;
        }
        return new l(this.f26514d, this.f26515e, this.f26517g, this.f26516f.name(), iArr, this.f26519i).c(f());
    }

    /* access modifiers changed from: protected */
    public String g() {
        return "DeliveryStatusUpdateRequest";
    }

    /* access modifiers changed from: protected */
    public x8.a<l.b, f> h() {
        return new a();
    }

    public void l(h hVar) {
        this.f26519i = hVar;
    }
}
