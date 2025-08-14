package s8;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import b9.h;
import com.liveperson.infra.l;
import java.io.IOException;
import java.util.ArrayList;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import s9.s0;
import v8.e;

public class c {

    class a implements Callback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z8.c f18790a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f18791b;

        a(z8.c cVar, e eVar) {
            this.f18790a = cVar;
            this.f18791b = eVar;
        }

        public void onFailure(@NonNull Call call, @NonNull IOException iOException) {
            u7.c.f17176a.q("HttpHandler", "onFailure ", iOException);
            z8.c cVar = this.f18790a;
            if (cVar != null) {
                cVar.b();
            }
            this.f18791b.j(iOException);
        }

        public void onResponse(@NonNull Call call, @NonNull Response response) {
            u7.c cVar = u7.c.f17176a;
            cVar.i("HttpHandler", "onResponse from URL: " + response.request().url());
            z8.c cVar2 = this.f18790a;
            if (cVar2 != null) {
                cVar2.c();
            }
            this.f18791b.k(response);
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18792a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                v8.e$a[] r0 = v8.e.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f18792a = r0
                v8.e$a r1 = v8.e.a.GET     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f18792a     // Catch:{ NoSuchFieldError -> 0x001d }
                v8.e$a r1 = v8.e.a.HEAD     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f18792a     // Catch:{ NoSuchFieldError -> 0x0028 }
                v8.e$a r1 = v8.e.a.POST     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f18792a     // Catch:{ NoSuchFieldError -> 0x0033 }
                v8.e$a r1 = v8.e.a.PUT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: s8.c.b.<clinit>():void");
        }
    }

    /* renamed from: s8.c$c  reason: collision with other inner class name */
    private static class C0266c {
        public static Request a(e eVar) {
            Object obj;
            Request.Builder builder = new Request.Builder();
            builder.url(eVar.h());
            int i10 = b.f18792a[eVar.d().ordinal()];
            if (i10 == 1) {
                builder.get();
            } else if (i10 == 2) {
                builder.head();
            } else if (i10 == 3) {
                builder.post(b(eVar));
            } else if (i10 == 4) {
                builder.put(b(eVar));
            }
            if (!eVar.c().isEmpty()) {
                for (Pair next : eVar.c()) {
                    u7.c cVar = u7.c.f17176a;
                    cVar.a("HttpHandler", "header.first " + ((String) next.first) + " header.second " + ((String) next.second));
                    Object obj2 = next.first;
                    if (!(obj2 == null || (obj = next.second) == null)) {
                        builder.addHeader((String) obj2, (String) obj);
                    }
                }
            }
            builder.addHeader("LP-timeout", String.valueOf(eVar.f()));
            return builder.build();
        }

        @NonNull
        private static RequestBody b(e eVar) {
            t8.b e10 = eVar.e();
            if (e10 == null) {
                return RequestBody.create((MediaType) null, new byte[0]);
            }
            MediaType parse = MediaType.parse(e10.getContentType());
            if (e10.a()) {
                return RequestBody.create(parse, (String) e10.get());
            }
            return RequestBody.create(parse, (byte[]) e10.get());
        }
    }

    private static Runnable b(e eVar) {
        return new b(eVar);
    }

    public static void c() {
        u8.a.b();
    }

    public static void d(e eVar) {
        e(eVar, 0);
    }

    public static void e(e eVar, long j10) {
        s0.b(b(eVar), j10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void f(e eVar) {
        String str;
        Request a10 = C0266c.a(eVar);
        u7.c cVar = u7.c.f17176a;
        cVar.i("HttpHandler", "URL: " + a10.url().host());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Sending http request: ");
        sb2.append(a10.url());
        if (eVar.b() != null) {
            str = "with Pinning Keys " + cVar.m(TextUtils.join(",", eVar.b()));
        } else {
            str = " with no Pinning Keys";
        }
        sb2.append(str);
        cVar.a("HttpHandler", sb2.toString());
        if (!l.a()) {
            cVar.p("HttpHandler", "No network connection.");
            eVar.j(new Exception("No network connection."));
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b9.a(z8.a.URL_FULL.getValue(), new h.a(eVar.h())));
        arrayList.add(new b9.a(z8.a.METHOD.getValue(), new h.a(eVar.d().name())));
        u8.a.d(a10, eVar.b(), new a(z8.b.f18967a.b(eVar.g(), arrayList), eVar));
    }
}
