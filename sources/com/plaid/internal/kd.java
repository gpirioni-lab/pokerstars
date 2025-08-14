package com.plaid.internal;

import com.google.gson.Gson;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;
import retrofit2.v;
import sk.m;

public final class kd {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f22643e = new a();

    /* renamed from: f  reason: collision with root package name */
    public static volatile kd f22644f;

    /* renamed from: a  reason: collision with root package name */
    public final String f22645a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Map<String, v> f22646b = new LinkedHashMap();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final m f22647c = o.a(new b(this));

    /* renamed from: d  reason: collision with root package name */
    public HttpLoggingInterceptor f22648d;

    public static final class a {
        @NotNull
        public final kd a(boolean z10, String str) {
            kd kdVar = kd.f22644f;
            if (kdVar == null) {
                synchronized (this) {
                    kdVar = kd.f22644f;
                    if (kdVar == null) {
                        kdVar = new kd(z10, str);
                        kd.f22644f = kdVar;
                    }
                }
            }
            return kdVar;
        }
    }

    public static final class b extends t implements Function0<OkHttpClient.Builder> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ kd f22649a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(kd kdVar) {
            super(0);
            this.f22649a = kdVar;
        }

        public Object invoke() {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            kd kdVar = this.f22649a;
            HttpLoggingInterceptor httpLoggingInterceptor = kdVar.f22648d;
            if (httpLoggingInterceptor != null) {
                builder.addNetworkInterceptor(httpLoggingInterceptor);
            }
            builder.addInterceptor(new ld(kdVar));
            builder.readTimeout(10, TimeUnit.MINUTES);
            return builder;
        }
    }

    public kd(boolean z10, String str) {
        this.f22645a = str;
        if (z10) {
            HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor((HttpLoggingInterceptor.Logger) null, 1, (DefaultConstructorMarker) null);
            httpLoggingInterceptor.level(HttpLoggingInterceptor.Level.BODY);
            this.f22648d = httpLoggingInterceptor;
        }
    }

    @NotNull
    public final v a(@NotNull String str, @NotNull md mdVar) {
        uo.a aVar;
        v vVar = this.f22646b.get(str);
        if (vVar != null) {
            return vVar;
        }
        OkHttpClient.Builder builder = (OkHttpClient.Builder) this.f22647c.getValue();
        SocketFactory socketFactory = mdVar.f22859b;
        if (socketFactory != null) {
            builder.socketFactory(socketFactory);
        }
        Gson gson = mdVar.f22858a;
        if (gson == null) {
            aVar = uo.a.f();
        } else {
            aVar = uo.a.g(gson);
        }
        v.b a10 = new v.b().g(((OkHttpClient.Builder) this.f22647c.getValue()).build()).a(new m3());
        a10.c(str);
        a10.b(vo.a.f());
        a10.b(aVar);
        v e10 = a10.e();
        this.f22646b.put(str, e10);
        return e10;
    }
}
