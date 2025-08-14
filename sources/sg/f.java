package sg;

import android.content.Context;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import lg.h;
import lg.k;
import lg.m;
import okhttp3.CookieJar;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import qg.i;

public class f implements d {

    /* renamed from: k  reason: collision with root package name */
    private static final String f39704k = String.format("snowplow/%s android/%s", new Object[]{"andr-4.1.2", Build.VERSION.RELEASE});

    /* renamed from: a  reason: collision with root package name */
    private final String f39705a;

    /* renamed from: b  reason: collision with root package name */
    private final MediaType f39706b;

    /* renamed from: c  reason: collision with root package name */
    private final String f39707c;

    /* renamed from: d  reason: collision with root package name */
    private final g f39708d;

    /* renamed from: e  reason: collision with root package name */
    private final c f39709e;

    /* renamed from: f  reason: collision with root package name */
    private final int f39710f;

    /* renamed from: g  reason: collision with root package name */
    private final String f39711g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f39712h;

    /* renamed from: i  reason: collision with root package name */
    private OkHttpClient f39713i;

    /* renamed from: j  reason: collision with root package name */
    private Uri.Builder f39714j;

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        final String f39715a;

        /* renamed from: b  reason: collision with root package name */
        Context f39716b;

        /* renamed from: c  reason: collision with root package name */
        c f39717c = c.POST;

        /* renamed from: d  reason: collision with root package name */
        EnumSet<m> f39718d = EnumSet.of(m.TLSv1_2);
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public int f39719e = 5;

        /* renamed from: f  reason: collision with root package name */
        OkHttpClient f39720f = null;

        /* renamed from: g  reason: collision with root package name */
        CookieJar f39721g = null;

        /* renamed from: h  reason: collision with root package name */
        String f39722h = null;

        /* renamed from: i  reason: collision with root package name */
        boolean f39723i = false;

        public b(@NonNull String str, @NonNull Context context) {
            this.f39715a = str;
            this.f39716b = context;
        }

        @NonNull
        public f b() {
            return new f(this);
        }

        @NonNull
        public b c(@Nullable OkHttpClient okHttpClient) {
            this.f39720f = okHttpClient;
            return this;
        }

        @NonNull
        public b d(@Nullable CookieJar cookieJar) {
            this.f39721g = cookieJar;
            return this;
        }

        @NonNull
        public b e(@Nullable String str) {
            this.f39722h = str;
            return this;
        }

        @NonNull
        public b f(int i10) {
            this.f39719e = i10;
            return this;
        }

        @NonNull
        public b g(@NonNull c cVar) {
            this.f39717c = cVar;
            return this;
        }

        @NonNull
        public b h(@Nullable boolean z10) {
            this.f39723i = z10;
            return this;
        }

        @NonNull
        public b i(@NonNull EnumSet<m> enumSet) {
            this.f39718d = enumSet;
            return this;
        }
    }

    private Request c(h hVar, String str) {
        this.f39714j.clearQuery();
        HashMap hashMap = (HashMap) hVar.f39724a.getMap();
        for (String str2 : hashMap.keySet()) {
            this.f39714j.appendQueryParameter(str2, (String) hashMap.get(str2));
        }
        Request.Builder builder = new Request.Builder().url(this.f39714j.build().toString()).header("User-Agent", str).get();
        if (this.f39712h) {
            builder.header("SP-Anonymous", StyleConstants.SpecialSymbols.WILD_CARD);
        }
        return builder.build();
    }

    private Request d(h hVar, String str) {
        String uri = this.f39714j.build().toString();
        Request.Builder post = new Request.Builder().url(uri).header("User-Agent", str).post(RequestBody.create(this.f39706b, hVar.f39724a.toString()));
        if (this.f39712h) {
            post.header("SP-Anonymous", StyleConstants.SpecialSymbols.WILD_CARD);
        }
        return post.build();
    }

    private Callable<Integer> e(Request request) {
        return new e(this, request);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Integer f(Request request) throws Exception {
        return Integer.valueOf(g(request));
    }

    private int g(Request request) {
        try {
            i.j(this.f39705a, "Sending request: %s", request);
            TrafficStats.setThreadStatsTag(1);
            Response execute = FirebasePerfOkHttpClient.execute(this.f39713i.newCall(request));
            int code = execute.code();
            execute.body().close();
            return code;
        } catch (IOException e10) {
            i.b(this.f39705a, "Request sending failed: %s", e10.toString());
            return -1;
        }
    }

    @NonNull
    public List<j> a(@NonNull List<h> list) {
        Request request;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (h next : list) {
            String str = next.f39727d;
            if (str == null) {
                str = f39704k;
            }
            if (this.f39709e == c.GET) {
                request = c(next, str);
            } else {
                request = d(next, str);
            }
            arrayList.add(h.f(e(request)));
        }
        i.a(this.f39705a, "Request Futures: %s", Integer.valueOf(arrayList.size()));
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            int i11 = -1;
            try {
                i11 = ((Integer) ((Future) arrayList.get(i10)).get((long) this.f39710f, TimeUnit.SECONDS)).intValue();
            } catch (InterruptedException e10) {
                i.b(this.f39705a, "Request Future was interrupted: %s", e10.getMessage());
            } catch (ExecutionException e11) {
                i.b(this.f39705a, "Request Future failed: %s", e11.getMessage());
            } catch (TimeoutException e12) {
                i.b(this.f39705a, "Request Future had a timeout: %s", e12.getMessage());
            }
            h hVar = list.get(i10);
            List<Long> list2 = hVar.f39725b;
            arrayList2.add(new j(i11, hVar.f39726c, list2));
            if (hVar.f39726c) {
                i.h(this.f39705a, "Request is oversized for emitter event IDs: %s", list2.toString());
            }
        }
        return arrayList2;
    }

    @NonNull
    public c getHttpMethod() {
        return this.f39709e;
    }

    @NonNull
    public Uri getUri() {
        return this.f39714j.clearQuery().build();
    }

    private f(b bVar) {
        this.f39705a = f.class.getSimpleName();
        this.f39706b = MediaType.parse("application/json; charset=utf-8");
        String str = bVar.f39715a;
        Uri parse = Uri.parse(str);
        g gVar = g.HTTPS;
        if (parse.getScheme() == null) {
            str = "https://" + bVar.f39715a;
        } else {
            String scheme = parse.getScheme();
            scheme.hashCode();
            if (scheme.equals("http")) {
                gVar = g.HTTP;
            } else if (!scheme.equals("https")) {
                str = "https://" + bVar.f39715a;
            }
        }
        this.f39707c = str;
        this.f39708d = gVar;
        c cVar = bVar.f39717c;
        this.f39709e = cVar;
        this.f39710f = bVar.f39719e;
        String str2 = bVar.f39722h;
        this.f39711g = str2;
        this.f39712h = bVar.f39723i;
        k kVar = new k(bVar.f39718d);
        g gVar2 = g.HTTP;
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        this.f39714j = buildUpon;
        if (cVar == c.GET) {
            buildUpon.appendPath(CmcdHeadersFactory.OBJECT_TYPE_INIT_SEGMENT);
        } else if (str2 == null) {
            buildUpon.appendEncodedPath("com.snowplowanalytics.snowplow/tp2");
        } else {
            buildUpon.appendEncodedPath(str2);
        }
        OkHttpClient okHttpClient = bVar.f39720f;
        if (okHttpClient == null) {
            OkHttpClient.Builder sslSocketFactory = new OkHttpClient.Builder().sslSocketFactory(kVar.a(), kVar.b());
            TimeUnit timeUnit = TimeUnit.SECONDS;
            OkHttpClient.Builder readTimeout = sslSocketFactory.connectTimeout(15, timeUnit).readTimeout(15, timeUnit);
            CookieJar cookieJar = bVar.f39721g;
            this.f39713i = readTimeout.cookieJar(cookieJar == null ? new b(bVar.f39716b) : cookieJar).build();
            return;
        }
        this.f39713i = okHttpClient;
    }
}
