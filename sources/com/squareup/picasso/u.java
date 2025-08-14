package com.squareup.picasso;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.squareup.picasso.a;
import java.io.File;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

public class u {

    /* renamed from: p  reason: collision with root package name */
    static final Handler f32319p = new a(Looper.getMainLooper());
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: q  reason: collision with root package name */
    static volatile u f32320q = null;

    /* renamed from: a  reason: collision with root package name */
    private final d f32321a;

    /* renamed from: b  reason: collision with root package name */
    private final g f32322b;

    /* renamed from: c  reason: collision with root package name */
    private final c f32323c;

    /* renamed from: d  reason: collision with root package name */
    private final List<z> f32324d;

    /* renamed from: e  reason: collision with root package name */
    final Context f32325e;

    /* renamed from: f  reason: collision with root package name */
    final i f32326f;

    /* renamed from: g  reason: collision with root package name */
    final d f32327g;

    /* renamed from: h  reason: collision with root package name */
    final b0 f32328h;

    /* renamed from: i  reason: collision with root package name */
    final Map<Object, a> f32329i;

    /* renamed from: j  reason: collision with root package name */
    final Map<ImageView, h> f32330j;

    /* renamed from: k  reason: collision with root package name */
    final ReferenceQueue<Object> f32331k;

    /* renamed from: l  reason: collision with root package name */
    final Bitmap.Config f32332l;

    /* renamed from: m  reason: collision with root package name */
    boolean f32333m;

    /* renamed from: n  reason: collision with root package name */
    volatile boolean f32334n;

    /* renamed from: o  reason: collision with root package name */
    boolean f32335o;

    static class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 != 3) {
                int i11 = 0;
                if (i10 == 8) {
                    List list = (List) message.obj;
                    int size = list.size();
                    while (i11 < size) {
                        c cVar = (c) list.get(i11);
                        cVar.f32233b.e(cVar);
                        i11++;
                    }
                } else if (i10 == 13) {
                    List list2 = (List) message.obj;
                    int size2 = list2.size();
                    while (i11 < size2) {
                        a aVar = (a) list2.get(i11);
                        aVar.f32193a.r(aVar);
                        i11++;
                    }
                } else {
                    throw new AssertionError("Unknown handler message received: " + message.what);
                }
            } else {
                a aVar2 = (a) message.obj;
                if (aVar2.g().f32334n) {
                    g0.u("Main", "canceled", aVar2.f32194b.d(), "target got garbage collected");
                }
                aVar2.f32193a.a(aVar2.k());
            }
        }
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Context f32336a;

        /* renamed from: b  reason: collision with root package name */
        private j f32337b;

        /* renamed from: c  reason: collision with root package name */
        private ExecutorService f32338c;

        /* renamed from: d  reason: collision with root package name */
        private d f32339d;

        /* renamed from: e  reason: collision with root package name */
        private d f32340e;

        /* renamed from: f  reason: collision with root package name */
        private g f32341f;

        /* renamed from: g  reason: collision with root package name */
        private List<z> f32342g;

        /* renamed from: h  reason: collision with root package name */
        private Bitmap.Config f32343h;

        /* renamed from: i  reason: collision with root package name */
        private boolean f32344i;

        /* renamed from: j  reason: collision with root package name */
        private boolean f32345j;

        public b(@NonNull Context context) {
            if (context != null) {
                this.f32336a = context.getApplicationContext();
                return;
            }
            throw new IllegalArgumentException("Context must not be null.");
        }

        public u a() {
            Context context = this.f32336a;
            if (this.f32337b == null) {
                this.f32337b = new t(context);
            }
            if (this.f32339d == null) {
                this.f32339d = new n(context);
            }
            if (this.f32338c == null) {
                this.f32338c = new w();
            }
            if (this.f32341f == null) {
                this.f32341f = g.f32350a;
            }
            b0 b0Var = new b0(this.f32339d);
            Context context2 = context;
            return new u(context2, new i(context2, this.f32338c, u.f32319p, this.f32337b, this.f32339d, b0Var), this.f32339d, this.f32340e, this.f32341f, this.f32342g, b0Var, this.f32343h, this.f32344i, this.f32345j);
        }

        public b b(@NonNull j jVar) {
            if (jVar == null) {
                throw new IllegalArgumentException("Downloader must not be null.");
            } else if (this.f32337b == null) {
                this.f32337b = jVar;
                return this;
            } else {
                throw new IllegalStateException("Downloader already set.");
            }
        }

        public b c(@NonNull d dVar) {
            if (dVar == null) {
                throw new IllegalArgumentException("Listener must not be null.");
            } else if (this.f32340e == null) {
                this.f32340e = dVar;
                return this;
            } else {
                throw new IllegalStateException("Listener already set.");
            }
        }
    }

    private static class c extends Thread {

        /* renamed from: a  reason: collision with root package name */
        private final ReferenceQueue<Object> f32346a;

        /* renamed from: b  reason: collision with root package name */
        private final Handler f32347b;

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Exception f32348a;

            a(Exception exc) {
                this.f32348a = exc;
            }

            public void run() {
                throw new RuntimeException(this.f32348a);
            }
        }

        c(ReferenceQueue<Object> referenceQueue, Handler handler) {
            this.f32346a = referenceQueue;
            this.f32347b = handler;
            setDaemon(true);
            setName("Picasso-refQueue");
        }

        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    a.C0492a aVar = (a.C0492a) this.f32346a.remove(1000);
                    Message obtainMessage = this.f32347b.obtainMessage();
                    if (aVar != null) {
                        obtainMessage.what = 3;
                        obtainMessage.obj = aVar.f32205a;
                        this.f32347b.sendMessage(obtainMessage);
                    } else {
                        obtainMessage.recycle();
                    }
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e10) {
                    this.f32347b.post(new a(e10));
                    return;
                }
            }
        }
    }

    public interface d {
        void a(u uVar, Uri uri, Exception exc);
    }

    public enum e {
        MEMORY(-16711936),
        DISK(-16776961),
        NETWORK(-65536);
        
        final int debugColor;

        private e(int i10) {
            this.debugColor = i10;
        }
    }

    public enum f {
        LOW,
        NORMAL,
        HIGH
    }

    public interface g {

        /* renamed from: a  reason: collision with root package name */
        public static final g f32350a = new a();

        static class a implements g {
            a() {
            }

            public x a(x xVar) {
                return xVar;
            }
        }

        x a(x xVar);
    }

    u(Context context, i iVar, d dVar, d dVar2, g gVar, List<z> list, b0 b0Var, Bitmap.Config config, boolean z10, boolean z11) {
        int i10;
        this.f32325e = context;
        this.f32326f = iVar;
        this.f32327g = dVar;
        this.f32321a = dVar2;
        this.f32322b = gVar;
        this.f32332l = config;
        if (list != null) {
            i10 = list.size();
        } else {
            i10 = 0;
        }
        ArrayList arrayList = new ArrayList(i10 + 7);
        arrayList.add(new a0(context));
        if (list != null) {
            arrayList.addAll(list);
        }
        arrayList.add(new f(context));
        arrayList.add(new p(context));
        arrayList.add(new g(context));
        arrayList.add(new b(context));
        arrayList.add(new k(context));
        arrayList.add(new s(iVar.f32282d, b0Var));
        this.f32324d = Collections.unmodifiableList(arrayList);
        this.f32328h = b0Var;
        this.f32329i = new WeakHashMap();
        this.f32330j = new WeakHashMap();
        this.f32333m = z10;
        this.f32334n = z11;
        ReferenceQueue<Object> referenceQueue = new ReferenceQueue<>();
        this.f32331k = referenceQueue;
        c cVar = new c(referenceQueue, f32319p);
        this.f32323c = cVar;
        cVar.start();
    }

    private void g(Bitmap bitmap, e eVar, a aVar, Exception exc) {
        if (!aVar.l()) {
            if (!aVar.m()) {
                this.f32329i.remove(aVar.k());
            }
            if (bitmap == null) {
                aVar.c(exc);
                if (this.f32334n) {
                    g0.u("Main", "errored", aVar.f32194b.d(), exc.getMessage());
                }
            } else if (eVar != null) {
                aVar.b(bitmap, eVar);
                if (this.f32334n) {
                    String d10 = aVar.f32194b.d();
                    g0.u("Main", "completed", d10, "from " + eVar);
                }
            } else {
                throw new AssertionError("LoadedFrom cannot be null.");
            }
        }
    }

    public static u i() {
        if (f32320q == null) {
            synchronized (u.class) {
                if (f32320q == null) {
                    Context context = PicassoProvider.f32192a;
                    if (context != null) {
                        f32320q = new b(context).a();
                    } else {
                        throw new IllegalStateException("context == null");
                    }
                }
            }
        }
        return f32320q;
    }

    public static void s(@NonNull u uVar) {
        if (uVar != null) {
            synchronized (u.class) {
                if (f32320q == null) {
                    f32320q = uVar;
                } else {
                    throw new IllegalStateException("Singleton instance already exists.");
                }
            }
            return;
        }
        throw new IllegalArgumentException("Picasso must not be null.");
    }

    /* access modifiers changed from: package-private */
    public void a(Object obj) {
        h remove;
        g0.c();
        a remove2 = this.f32329i.remove(obj);
        if (remove2 != null) {
            remove2.a();
            this.f32326f.c(remove2);
        }
        if ((obj instanceof ImageView) && (remove = this.f32330j.remove((ImageView) obj)) != null) {
            remove.a();
        }
    }

    public void b(@NonNull ImageView imageView) {
        if (imageView != null) {
            a(imageView);
            return;
        }
        throw new IllegalArgumentException("view cannot be null.");
    }

    public void c(@NonNull d0 d0Var) {
        if (d0Var != null) {
            a(d0Var);
            return;
        }
        throw new IllegalArgumentException("target cannot be null.");
    }

    public void d(@NonNull Object obj) {
        g0.c();
        if (obj != null) {
            ArrayList arrayList = new ArrayList(this.f32329i.values());
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar = (a) arrayList.get(i10);
                if (obj.equals(aVar.j())) {
                    a(aVar.k());
                }
            }
            ArrayList arrayList2 = new ArrayList(this.f32330j.values());
            int size2 = arrayList2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                h hVar = (h) arrayList2.get(i11);
                if (obj.equals(hVar.b())) {
                    hVar.a();
                }
            }
            return;
        }
        throw new IllegalArgumentException("Cannot cancel requests with null tag.");
    }

    /* access modifiers changed from: package-private */
    public void e(c cVar) {
        boolean z10;
        a h10 = cVar.h();
        List<a> i10 = cVar.i();
        boolean z11 = true;
        if (i10 == null || i10.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (h10 == null && !z10) {
            z11 = false;
        }
        if (z11) {
            Uri uri = cVar.j().f32364d;
            Exception k10 = cVar.k();
            Bitmap s10 = cVar.s();
            e o10 = cVar.o();
            if (h10 != null) {
                g(s10, o10, h10, k10);
            }
            if (z10) {
                int size = i10.size();
                for (int i11 = 0; i11 < size; i11++) {
                    g(s10, o10, i10.get(i11), k10);
                }
            }
            d dVar = this.f32321a;
            if (dVar != null && k10 != null) {
                dVar.a(this, uri, k10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void f(ImageView imageView, h hVar) {
        if (this.f32330j.containsKey(imageView)) {
            a(imageView);
        }
        this.f32330j.put(imageView, hVar);
    }

    /* access modifiers changed from: package-private */
    public void h(a aVar) {
        Object k10 = aVar.k();
        if (!(k10 == null || this.f32329i.get(k10) == aVar)) {
            a(k10);
            this.f32329i.put(k10, aVar);
        }
        t(aVar);
    }

    /* access modifiers changed from: package-private */
    public List<z> j() {
        return this.f32324d;
    }

    public void k(@Nullable Uri uri) {
        if (uri != null) {
            this.f32327g.c(uri.toString());
        }
    }

    public void l(@Nullable String str) {
        if (str != null) {
            k(Uri.parse(str));
        }
    }

    public y m(int i10) {
        if (i10 != 0) {
            return new y(this, (Uri) null, i10);
        }
        throw new IllegalArgumentException("Resource ID must not be zero.");
    }

    public y n(@Nullable Uri uri) {
        return new y(this, uri, 0);
    }

    public y o(@NonNull File file) {
        if (file == null) {
            return new y(this, (Uri) null, 0);
        }
        return n(Uri.fromFile(file));
    }

    public y p(@Nullable String str) {
        if (str == null) {
            return new y(this, (Uri) null, 0);
        }
        if (str.trim().length() != 0) {
            return n(Uri.parse(str));
        }
        throw new IllegalArgumentException("Path must not be empty.");
    }

    /* access modifiers changed from: package-private */
    public Bitmap q(String str) {
        Bitmap bitmap = this.f32327g.get(str);
        if (bitmap != null) {
            this.f32328h.d();
        } else {
            this.f32328h.e();
        }
        return bitmap;
    }

    /* access modifiers changed from: package-private */
    public void r(a aVar) {
        Bitmap bitmap;
        if (q.shouldReadFromMemoryCache(aVar.f32197e)) {
            bitmap = q(aVar.d());
        } else {
            bitmap = null;
        }
        if (bitmap != null) {
            e eVar = e.MEMORY;
            g(bitmap, eVar, aVar, (Exception) null);
            if (this.f32334n) {
                g0.u("Main", "completed", aVar.f32194b.d(), "from " + eVar);
                return;
            }
            return;
        }
        h(aVar);
        if (this.f32334n) {
            g0.t("Main", "resumed", aVar.f32194b.d());
        }
    }

    /* access modifiers changed from: package-private */
    public void t(a aVar) {
        this.f32326f.h(aVar);
    }

    /* access modifiers changed from: package-private */
    public x u(x xVar) {
        x a10 = this.f32322b.a(xVar);
        if (a10 != null) {
            return a10;
        }
        throw new IllegalStateException("Request transformer " + this.f32322b.getClass().getCanonicalName() + " returned null for " + xVar);
    }
}
