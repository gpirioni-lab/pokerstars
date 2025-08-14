package com.pokerstars.mf;

import android.util.Pair;
import android.webkit.JavascriptInterface;
import com.google.gson.JsonArray;
import com.pokerstars.casinog.views.MfWebView;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.h;
import we.j;
import we.p1;

public class q {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f31540f = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<MfWebView> f31541a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private ConcurrentHashMap<String, Pair<Long, e1>> f31542b = new ConcurrentHashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private int f31543c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final Set<String> f31544d = new HashSet();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final v0 f31545e = new c(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    protected final class b {
        public b() {
        }

        /* access modifiers changed from: private */
        public static final void b(q qVar, String str, String[] strArr) {
            qVar.n(str, strArr);
        }

        @JavascriptInterface
        public final void postMessage(String[] strArr) {
            boolean z10;
            String[] strArr2;
            if (strArr != null) {
                try {
                    q qVar = q.this;
                    if (strArr.length == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        if (strArr.length > 1) {
                            strArr2 = (String[]) l.j(strArr, 1, strArr.length);
                        } else {
                            strArr2 = null;
                        }
                        f0.M.post(new r(qVar, strArr[0], strArr2));
                        return;
                    }
                    h.w("Parameters are empty", "postMessage(parameters)", toString());
                } catch (Throwable th2) {
                    WebViewUtils.reportWebViewException(th2, "MfBaseJavaScriptHandler.postMessage()");
                }
            }
        }
    }

    public static final class c extends v0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q f31547a;

        c(q qVar) {
            this.f31547a = qVar;
        }

        public void f(@NotNull o3 o3Var) {
            e1 r10;
            String E = o3Var.E();
            if (E != null && this.f31547a.f31544d.contains(E) && (r10 = o3Var.r()) != null) {
                this.f31547a.p(E, o3Var.t(), r10);
            }
        }
    }

    private final void f() {
        boolean z10;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(this.f31542b);
        if (((long) concurrentHashMap.size()) > 0) {
            this.f31542b = new ConcurrentHashMap<>();
            ArrayList arrayList = new ArrayList(4);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (true) {
                z10 = true;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                Pair pair = (Pair) entry.getValue();
                arrayList.clear();
                arrayList.add((String) entry.getKey());
                if (e1.ALL == pair.second) {
                    arrayList.add("");
                    arrayList.add("");
                } else {
                    arrayList.add(String.valueOf(((Number) pair.first).longValue()));
                    arrayList.add(((e1) pair.second).getCode().toUpperCase(Locale.ROOT));
                }
                JsonArray jsonArray = new JsonArray();
                jsonArray.add((String) arrayList.get(0));
                jsonArray.add((String) arrayList.get(1));
                jsonArray.add((String) arrayList.get(2));
                arrayList2.add(jsonArray);
                arrayList = new ArrayList(3);
            }
            if (arrayList.size() != 0) {
                z10 = false;
            }
            if (!j.f(z10)) {
                arrayList = new ArrayList(2);
            }
            arrayList.add("jackpotupdateex");
            arrayList.add(String.valueOf(arrayList2));
            i(arrayList);
        }
    }

    private final boolean h() {
        return true;
    }

    private final void j(String str) {
        f0.M.post(new p(this, str));
    }

    /* access modifiers changed from: private */
    public static final void k(q qVar, String str) {
        MfWebView g10 = qVar.g();
        if (g10 != null) {
            g10.loadUrl(str);
        }
    }

    private final void l(String str, String[] strArr) {
        boolean z10;
        String n10;
        if (strArr != null) {
            if (strArr.length == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                String str2 = strArr[0];
                if (p1.u(str2) && s1.p(str2) == null && (n10 = s1.n(r.L(str2, "_", "-", false, 4, (Object) null))) != null) {
                    str2 = n10;
                }
                if (p1.u(str2)) {
                    ArrayList arrayList = new ArrayList(6);
                    arrayList.add(str);
                    arrayList.add(str2);
                    o3 p10 = s1.p(str2);
                    if (p10 != null) {
                        String k12 = MfLobbyService.n1().k1(p10, 1);
                        arrayList.add(p1.C(p10.o().k()));
                        arrayList.add(k12);
                        arrayList.add(p10.g());
                        arrayList.add(z2.r("TXTMOB_Go_to_Game", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                    } else {
                        arrayList.add("");
                        arrayList.add("");
                        arrayList.add("");
                        arrayList.add("");
                    }
                    i(arrayList);
                    return;
                }
                return;
            }
            h.w("Parameters are empty", "onGameQuery", toString());
        }
    }

    private final void m(String str, String[] strArr) {
        boolean z10;
        String str2;
        if (strArr != null) {
            int i10 = 0;
            if (strArr.length == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                String C = p1.C(strArr[0]);
                while (i10 < strArr.length) {
                    i10++;
                }
                z2 z2Var = z2.f31909a;
                if (i10 == 0) {
                    str2 = "";
                } else if (i10 == 1) {
                    str2 = z2.r(C, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                } else if (i10 == 2) {
                    str2 = z2.r(C, strArr[1], (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                } else if (i10 != 3) {
                    str2 = z2.r(C, strArr[1], strArr[2], strArr[3], (String) null, (String) null, 48, (Object) null);
                } else {
                    str2 = z2.r(C, strArr[1], strArr[2], (String) null, (String) null, (String) null, 56, (Object) null);
                }
                ArrayList arrayList = new ArrayList(3);
                arrayList.add(str);
                arrayList.add(C);
                arrayList.add(str2);
                i(arrayList);
                return;
            }
            h.w("Parameters are empty", "onLocalizationQuery", toString());
        }
    }

    private final void o(String[] strArr) {
        boolean z10;
        if (strArr != null) {
            if (strArr.length == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                String str = strArr[0];
                long j10 = 0;
                e1 e1Var = e1.ALL;
                if (!r.E(str)) {
                    this.f31544d.add(str);
                    o3 p10 = s1.p(str);
                    if (p10 != null && p10.P()) {
                        j10 = p10.t();
                        e1 r10 = p10.r();
                        if (r10 != null) {
                            s0.i().h(p10.s(), str);
                            e1Var = r10;
                        }
                    }
                }
                p(str, j10, e1Var);
                return;
            }
            h.w("Parameters are empty", "onSubscribe2jackpot", toString());
        }
    }

    /* access modifiers changed from: private */
    public final void p(String str, long j10, e1 e1Var) {
        this.f31542b.put(str, new Pair(Long.valueOf(j10), e1Var));
        int i10 = this.f31543c;
        int i11 = i10 + 1;
        this.f31543c = i11;
        if (i10 != 0) {
            this.f31543c = i11 - 1;
        } else if (!h()) {
            this.f31543c--;
        } else {
            f0.M.postDelayed(new o(this), 2500);
        }
    }

    /* access modifiers changed from: private */
    public static final void q(q qVar) {
        if (qVar.h()) {
            qVar.f();
        }
        qVar.f31543c--;
    }

    public final void e(MfWebView mfWebView) {
        MfWebView g10 = g();
        if (g10 != mfWebView) {
            if (g10 != null) {
                g10.removeJavascriptInterface("Android");
            }
            this.f31541a = new WeakReference<>(mfWebView);
            if (mfWebView != null) {
                mfWebView.addJavascriptInterface(new b(), "Android");
            }
        }
    }

    public final MfWebView g() {
        WeakReference<MfWebView> weakReference = this.f31541a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public final void i(@NotNull ArrayList<String> arrayList) {
        JsonArray Q = w1.Q(arrayList);
        j("javascript:window.hostToComponent(" + Q + ", '*')");
    }

    public boolean n(@NotNull String str, String[] strArr) {
        int hashCode = str.hashCode();
        if (hashCode != -1343002777) {
            if (hashCode != -876232466) {
                if (hashCode == 968591931 && str.equals("game_query")) {
                    l(str, strArr);
                    return true;
                }
            } else if (str.equals("subscribe2jackpot")) {
                o(strArr);
                return true;
            }
        } else if (str.equals("i18n_query")) {
            m(str, strArr);
            return true;
        }
        return false;
    }

    public final void r(MfWebView mfWebView) {
        this.f31541a = new WeakReference<>(mfWebView);
    }
}
