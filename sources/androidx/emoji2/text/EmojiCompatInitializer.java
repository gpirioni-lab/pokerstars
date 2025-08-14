package androidx.emoji2.text;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.os.q;
import androidx.emoji2.text.e;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.f;
import androidx.lifecycle.g;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

public class EmojiCompatInitializer implements e3.a<Boolean> {

    @RequiresApi
    static class a extends e.c {
        protected a(Context context) {
            super(new b(context));
            b(1);
        }
    }

    @RequiresApi
    static class b implements e.g {

        /* renamed from: a  reason: collision with root package name */
        private final Context f5349a;

        class a extends e.h {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ e.h f5350a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ ThreadPoolExecutor f5351b;

            a(e.h hVar, ThreadPoolExecutor threadPoolExecutor) {
                this.f5350a = hVar;
                this.f5351b = threadPoolExecutor;
            }

            public void a(@Nullable Throwable th2) {
                try {
                    this.f5350a.a(th2);
                } finally {
                    this.f5351b.shutdown();
                }
            }

            public void b(@NonNull m mVar) {
                try {
                    this.f5350a.b(mVar);
                } finally {
                    this.f5351b.shutdown();
                }
            }
        }

        b(Context context) {
            this.f5349a = context.getApplicationContext();
        }

        public void a(@NonNull e.h hVar) {
            ThreadPoolExecutor b10 = b.b("EmojiCompatInitializer");
            b10.execute(new f(this, hVar, b10));
        }

        /* access modifiers changed from: package-private */
        /* renamed from: c */
        public void d(@NonNull e.h hVar, @NonNull ThreadPoolExecutor threadPoolExecutor) {
            try {
                j a10 = c.a(this.f5349a);
                if (a10 != null) {
                    a10.c(threadPoolExecutor);
                    a10.a().a(new a(hVar, threadPoolExecutor));
                    return;
                }
                throw new RuntimeException("EmojiCompat font provider not available on this device.");
            } catch (Throwable th2) {
                hVar.a(th2);
                threadPoolExecutor.shutdown();
            }
        }
    }

    static class c implements Runnable {
        c() {
        }

        public void run() {
            try {
                q.a("EmojiCompat.EmojiCompatInitializer.run");
                if (e.h()) {
                    e.b().k();
                }
            } finally {
                q.b();
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public Boolean create(@NonNull Context context) {
        e.g(new a(context));
        b(context);
        return Boolean.TRUE;
    }

    /* access modifiers changed from: package-private */
    @RequiresApi
    public void b(@NonNull Context context) {
        final m lifecycle = ((v) androidx.startup.a.e(context).f(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.a(new g() {
            public /* synthetic */ void onCreate(v vVar) {
                f.a(this, vVar);
            }

            public /* synthetic */ void onDestroy(v vVar) {
                f.b(this, vVar);
            }

            public /* synthetic */ void onPause(v vVar) {
                f.c(this, vVar);
            }

            public void onResume(@NonNull v vVar) {
                EmojiCompatInitializer.this.c();
                lifecycle.d(this);
            }

            public /* synthetic */ void onStart(v vVar) {
                f.e(this, vVar);
            }

            public /* synthetic */ void onStop(v vVar) {
                f.f(this, vVar);
            }
        });
    }

    /* access modifiers changed from: package-private */
    @RequiresApi
    public void c() {
        b.d().postDelayed(new c(), 500);
    }

    @NonNull
    public List<Class<? extends e3.a<?>>> dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
