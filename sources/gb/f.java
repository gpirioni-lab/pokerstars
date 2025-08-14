package gb;

import u7.b;
import u7.c;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private static long f25573a;

    /* renamed from: b  reason: collision with root package name */
    private static long f25574b;

    /* renamed from: c  reason: collision with root package name */
    private static long f25575c;

    /* renamed from: d  reason: collision with root package name */
    private static long f25576d;

    /* renamed from: e  reason: collision with root package name */
    private static long f25577e;

    /* renamed from: f  reason: collision with root package name */
    private static long f25578f;

    /* renamed from: g  reason: collision with root package name */
    private static long f25579g;

    /* renamed from: h  reason: collision with root package name */
    private static long f25580h;

    /* renamed from: i  reason: collision with root package name */
    private static long f25581i;

    /* renamed from: j  reason: collision with root package name */
    private static long f25582j;

    /* renamed from: k  reason: collision with root package name */
    private static long f25583k;

    /* renamed from: l  reason: collision with root package name */
    private static long f25584l;

    /* renamed from: m  reason: collision with root package name */
    private static long f25585m;

    /* renamed from: n  reason: collision with root package name */
    private static long f25586n;

    /* renamed from: o  reason: collision with root package name */
    private static long f25587o;

    /* renamed from: p  reason: collision with root package name */
    private static long f25588p;

    /* renamed from: q  reason: collision with root package name */
    private static long f25589q;

    /* renamed from: r  reason: collision with root package name */
    private static long f25590r;

    /* renamed from: s  reason: collision with root package name */
    private static long f25591s;

    /* renamed from: t  reason: collision with root package name */
    private static long f25592t;

    /* renamed from: u  reason: collision with root package name */
    private static long f25593u;

    /* renamed from: v  reason: collision with root package name */
    private static long f25594v;

    /* renamed from: w  reason: collision with root package name */
    private static long f25595w;

    /* renamed from: x  reason: collision with root package name */
    private static long f25596x;

    public static void a() {
        f25594v = System.currentTimeMillis();
        c cVar = c.f17176a;
        b bVar = b.LOGIN;
        cVar.c("AmsConnectionAnalytics", bVar, "CloseConnectionTask: task time = " + (f25594v - f25593u) + " millis");
    }

    public static void b() {
        f25593u = System.currentTimeMillis();
    }

    public static void c() {
        f25588p = System.currentTimeMillis();
        c cVar = c.f17176a;
        b bVar = b.LOGIN;
        cVar.c("AmsConnectionAnalytics", bVar, "CollectSDKConfigurationDataTask: task time = " + (f25588p - f25587o) + " millis");
    }

    public static void d() {
        f25587o = System.currentTimeMillis();
    }

    public static void e() {
        f25596x = System.currentTimeMillis();
        c cVar = c.f17176a;
        b bVar = b.LOGIN;
        cVar.c("AmsConnectionAnalytics", bVar, "ConcurrentTasks: task time = " + (f25596x - f25595w) + " millis");
    }

    public static void f() {
        f25595w = System.currentTimeMillis();
    }

    public static void g() {
        f25580h = System.currentTimeMillis();
        c cVar = c.f17176a;
        b bVar = b.LOGIN;
        cVar.c("AmsConnectionAnalytics", bVar, "ConfigurationFetcherTask: task time = " + (f25580h - f25579g) + " millis");
    }

    public static void h() {
        f25579g = System.currentTimeMillis();
    }

    public static void i() {
        f25574b = System.currentTimeMillis();
        c cVar = c.f17176a;
        b bVar = b.LOGIN;
        cVar.c("AmsConnectionAnalytics", bVar, "Connection time overall = " + (f25574b - f25573a) + " millis");
        f25573a = 0;
    }

    public static void j() {
        f25576d = System.currentTimeMillis();
        c cVar = c.f17176a;
        b bVar = b.LOGIN;
        cVar.c("AmsConnectionAnalytics", bVar, "CsdsTask: task time = " + (f25576d - f25575c) + " millis");
    }

    public static void k() {
        f25575c = System.currentTimeMillis();
    }

    public static void l() {
        f25590r = System.currentTimeMillis();
        c cVar = c.f17176a;
        b bVar = b.LOGIN;
        cVar.c("AmsConnectionAnalytics", bVar, "DataBaseTask: task time = " + (f25590r - f25589q) + " millis");
    }

    public static void m() {
        f25589q = System.currentTimeMillis();
    }

    public static void n() {
        f25584l = System.currentTimeMillis();
        c cVar = c.f17176a;
        b bVar = b.LOGIN;
        cVar.c("AmsConnectionAnalytics", bVar, "IdpTask: task time = " + (f25584l - f25583k) + " millis");
    }

    public static void o() {
        f25583k = System.currentTimeMillis();
    }

    public static void p() {
        f25578f = System.currentTimeMillis();
        c cVar = c.f17176a;
        b bVar = b.LOGIN;
        cVar.c("AmsConnectionAnalytics", bVar, "LptagTask: task time = " + (f25578f - f25577e) + " millis");
    }

    public static void q() {
        f25577e = System.currentTimeMillis();
    }

    public static void r() {
        f25592t = System.currentTimeMillis();
        c cVar = c.f17176a;
        b bVar = b.LOGIN;
        cVar.c("AmsConnectionAnalytics", bVar, "OpenSocketTask: task time = " + (f25592t - f25591s) + " millis");
    }

    public static void s() {
        f25591s = System.currentTimeMillis();
    }

    public static void t() {
        f25586n = System.currentTimeMillis();
        c cVar = c.f17176a;
        b bVar = b.LOGIN;
        cVar.c("AmsConnectionAnalytics", bVar, "RemoveOlderImagesTask: task time = " + (f25586n - f25585m) + " millis");
    }

    public static void u() {
        f25585m = System.currentTimeMillis();
    }

    public static void v() {
        f25582j = System.currentTimeMillis();
        c cVar = c.f17176a;
        b bVar = b.LOGIN;
        cVar.c("AmsConnectionAnalytics", bVar, "SiteSettingsFetcherTask: task time = " + (f25582j - f25581i) + " millis");
    }

    public static void w() {
        f25581i = System.currentTimeMillis();
    }

    public static void x() {
        c cVar = c.f17176a;
        b bVar = b.LOGIN;
        cVar.c("AmsConnectionAnalytics", bVar, "OpenSocketTask: socket ready! time since socket opened: " + (System.currentTimeMillis() - f25592t));
    }

    public static void y() {
        f25573a = System.currentTimeMillis();
    }

    public static void z() {
        if (f25573a > 0) {
            c cVar = c.f17176a;
            b bVar = b.LOGIN;
            cVar.c("AmsConnectionAnalytics", bVar, "Disconnecting. tried to connect for " + (f25573a - System.currentTimeMillis()) + " millis");
            f25573a = 0;
            return;
        }
        c cVar2 = c.f17176a;
        b bVar2 = b.LOGIN;
        cVar2.c("AmsConnectionAnalytics", bVar2, "Disconnecting. was connected for " + (System.currentTimeMillis() - f25574b) + " millis");
        f25574b = 0;
    }
}
