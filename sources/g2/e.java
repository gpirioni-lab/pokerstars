package g2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.p;
import androidx.core.provider.g;
import androidx.core.util.i;
import g2.a;
import java.nio.ByteBuffer;

public class e extends a.c {

    /* renamed from: i  reason: collision with root package name */
    private static final a f11478i = new a();

    public static class a {
        public Typeface a(@NonNull Context context, @NonNull g.b bVar) throws PackageManager.NameNotFoundException {
            return g.a(context, (CancellationSignal) null, new g.b[]{bVar});
        }

        public g.a b(@NonNull Context context, @NonNull androidx.core.provider.e eVar) throws PackageManager.NameNotFoundException {
            return g.b(context, (CancellationSignal) null, eVar);
        }

        public void c(@NonNull Context context, @NonNull ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    private static class b implements a.f {

        /* renamed from: a  reason: collision with root package name */
        private final Context f11479a;

        /* renamed from: b  reason: collision with root package name */
        private final androidx.core.provider.e f11480b;

        /* renamed from: c  reason: collision with root package name */
        private final a f11481c;

        /* renamed from: d  reason: collision with root package name */
        private final Object f11482d = new Object();

        /* renamed from: e  reason: collision with root package name */
        private Handler f11483e;

        /* renamed from: f  reason: collision with root package name */
        private HandlerThread f11484f;

        /* renamed from: g  reason: collision with root package name */
        a.g f11485g;

        /* renamed from: h  reason: collision with root package name */
        private ContentObserver f11486h;

        /* renamed from: i  reason: collision with root package name */
        private Runnable f11487i;

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a.g f11488a;

            a(a.g gVar) {
                this.f11488a = gVar;
            }

            public void run() {
                b bVar = b.this;
                bVar.f11485g = this.f11488a;
                bVar.c();
            }
        }

        b(@NonNull Context context, @NonNull androidx.core.provider.e eVar, @NonNull a aVar) {
            i.h(context, "Context cannot be null");
            i.h(eVar, "FontRequest cannot be null");
            this.f11479a = context.getApplicationContext();
            this.f11480b = eVar;
            this.f11481c = aVar;
        }

        private void b() {
            this.f11485g = null;
            ContentObserver contentObserver = this.f11486h;
            if (contentObserver != null) {
                this.f11481c.c(this.f11479a, contentObserver);
                this.f11486h = null;
            }
            synchronized (this.f11482d) {
                this.f11483e.removeCallbacks(this.f11487i);
                HandlerThread handlerThread = this.f11484f;
                if (handlerThread != null) {
                    handlerThread.quit();
                }
                this.f11483e = null;
                this.f11484f = null;
            }
        }

        private g.b d() {
            try {
                g.a b10 = this.f11481c.b(this.f11479a, this.f11480b);
                if (b10.c() == 0) {
                    g.b[] b11 = b10.b();
                    if (b11 != null && b11.length != 0) {
                        return b11[0];
                    }
                    throw new RuntimeException("fetchFonts failed (empty result)");
                }
                throw new RuntimeException("fetchFonts failed (" + b10.c() + ")");
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }

        @RequiresApi
        public void a(@NonNull a.g gVar) {
            i.h(gVar, "LoaderCallback cannot be null");
            synchronized (this.f11482d) {
                if (this.f11483e == null) {
                    HandlerThread handlerThread = new HandlerThread("emojiCompat", 10);
                    this.f11484f = handlerThread;
                    handlerThread.start();
                    this.f11483e = new Handler(this.f11484f.getLooper());
                }
                this.f11483e.post(new a(gVar));
            }
        }

        /* access modifiers changed from: package-private */
        @RequiresApi
        public void c() {
            if (this.f11485g != null) {
                try {
                    g.b d10 = d();
                    int b10 = d10.b();
                    if (b10 == 2) {
                        synchronized (this.f11482d) {
                        }
                    }
                    if (b10 == 0) {
                        Typeface a10 = this.f11481c.a(this.f11479a, d10);
                        ByteBuffer f10 = p.f(this.f11479a, (CancellationSignal) null, d10.d());
                        if (f10 != null) {
                            this.f11485g.b(g.b(a10, f10));
                            b();
                            return;
                        }
                        throw new RuntimeException("Unable to open file.");
                    }
                    throw new RuntimeException("fetchFonts result is not OK. (" + b10 + ")");
                } catch (Throwable th2) {
                    this.f11485g.a(th2);
                    b();
                }
            }
        }
    }

    public e(@NonNull Context context, @NonNull androidx.core.provider.e eVar) {
        super(new b(context, eVar, f11478i));
    }
}
