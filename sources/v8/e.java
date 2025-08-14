package v8;

import android.util.Pair;
import com.liveperson.infra.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Response;
import s8.d;
import t8.b;
import u7.c;
import z8.f;

public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    private int f18801a = 30000;

    /* renamed from: b  reason: collision with root package name */
    private String f18802b;

    /* renamed from: c  reason: collision with root package name */
    private a f18803c;

    /* renamed from: d  reason: collision with root package name */
    private List<Pair<String, String>> f18804d;

    /* renamed from: e  reason: collision with root package name */
    protected b f18805e;

    /* renamed from: f  reason: collision with root package name */
    protected g f18806f;

    /* renamed from: g  reason: collision with root package name */
    private final List<String> f18807g;

    /* renamed from: h  reason: collision with root package name */
    protected f f18808h;

    public enum a {
        GET,
        HEAD,
        POST,
        PUT
    }

    public e(String str, a aVar, f fVar) {
        this.f18802b = str;
        this.f18803c = aVar;
        ArrayList arrayList = new ArrayList();
        this.f18804d = arrayList;
        arrayList.add(Pair.create("User-Agent", "ANDROID"));
        this.f18808h = fVar;
        this.f18807g = new ArrayList();
    }

    private boolean i(Response response) {
        return response != null && response.isSuccessful();
    }

    public void a(String str, String str2) {
        if (str.equals("User-Agent")) {
            this.f18804d.set(0, Pair.create("User-Agent", str2));
        } else {
            this.f18804d.add(Pair.create(str, str2));
        }
    }

    public List<String> b() {
        return this.f18807g;
    }

    public List<Pair<String, String>> c() {
        return this.f18804d;
    }

    public a d() {
        return this.f18803c;
    }

    public abstract b e();

    public int f() {
        return this.f18801a;
    }

    public f g() {
        return this.f18808h;
    }

    public String h() {
        return this.f18802b;
    }

    public void j(Exception exc) {
        if (exc != null) {
            c cVar = c.f17176a;
            cVar.q("HttpRequest", " Error while sending http request : Error msg: " + exc.getMessage(), exc);
        } else {
            c.f17176a.p("HttpRequest", " Error while sending http request; no exception given");
        }
        g gVar = this.f18806f;
        if (gVar != null) {
            gVar.onError(exc);
        }
    }

    public void k(Response response) {
        try {
            if (i(response)) {
                c cVar = c.f17176a;
                cVar.i("HttpRequest", "onSuccess! " + response.code());
                if (this.f18806f != null) {
                    l(response);
                    return;
                }
                return;
            }
            c cVar2 = c.f17176a;
            cVar2.i("HttpRequest", "onResponseFailure " + response);
            if (this.f18806f != null) {
                j(d.a(response));
            }
        } catch (IOException e10) {
            j(e10);
        }
    }

    /* access modifiers changed from: protected */
    public void l(Response response) throws IOException {
        this.f18806f.onSuccess(response == null ? "" : response.body().string());
    }

    public abstract void m(b bVar);

    public void n(g gVar) {
        this.f18806f = gVar;
    }

    public void o(List<String> list) {
        this.f18807g.clear();
        if (list != null && !list.isEmpty()) {
            this.f18807g.addAll(list);
        }
    }

    public void p(int i10) {
        this.f18801a = i10;
    }

    public void q(f fVar) {
        this.f18808h = fVar;
    }

    public void r(String str) {
        this.f18802b = str;
    }
}
