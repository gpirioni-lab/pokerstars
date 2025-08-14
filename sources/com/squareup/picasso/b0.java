package com.squareup.picasso;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

class b0 {

    /* renamed from: a  reason: collision with root package name */
    final HandlerThread f32211a;

    /* renamed from: b  reason: collision with root package name */
    final d f32212b;

    /* renamed from: c  reason: collision with root package name */
    final Handler f32213c;

    /* renamed from: d  reason: collision with root package name */
    long f32214d;

    /* renamed from: e  reason: collision with root package name */
    long f32215e;

    /* renamed from: f  reason: collision with root package name */
    long f32216f;

    /* renamed from: g  reason: collision with root package name */
    long f32217g;

    /* renamed from: h  reason: collision with root package name */
    long f32218h;

    /* renamed from: i  reason: collision with root package name */
    long f32219i;

    /* renamed from: j  reason: collision with root package name */
    long f32220j;

    /* renamed from: k  reason: collision with root package name */
    long f32221k;

    /* renamed from: l  reason: collision with root package name */
    int f32222l;

    /* renamed from: m  reason: collision with root package name */
    int f32223m;

    /* renamed from: n  reason: collision with root package name */
    int f32224n;

    private static class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private final b0 f32225a;

        /* renamed from: com.squareup.picasso.b0$a$a  reason: collision with other inner class name */
        class C0493a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Message f32226a;

            C0493a(Message message) {
                this.f32226a = message;
            }

            public void run() {
                throw new AssertionError("Unhandled stats message." + this.f32226a.what);
            }
        }

        a(Looper looper, b0 b0Var) {
            super(looper);
            this.f32225a = b0Var;
        }

        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                this.f32225a.j();
            } else if (i10 == 1) {
                this.f32225a.k();
            } else if (i10 == 2) {
                this.f32225a.h((long) message.arg1);
            } else if (i10 == 3) {
                this.f32225a.i((long) message.arg1);
            } else if (i10 != 4) {
                u.f32319p.post(new C0493a(message));
            } else {
                this.f32225a.l((Long) message.obj);
            }
        }
    }

    b0(d dVar) {
        this.f32212b = dVar;
        HandlerThread handlerThread = new HandlerThread("Picasso-Stats", 10);
        this.f32211a = handlerThread;
        handlerThread.start();
        g0.i(handlerThread.getLooper());
        this.f32213c = new a(handlerThread.getLooper(), this);
    }

    private static long g(int i10, long j10) {
        return j10 / ((long) i10);
    }

    private void m(Bitmap bitmap, int i10) {
        int j10 = g0.j(bitmap);
        Handler handler = this.f32213c;
        handler.sendMessage(handler.obtainMessage(i10, j10, 0));
    }

    /* access modifiers changed from: package-private */
    public c0 a() {
        return new c0(this.f32212b.a(), this.f32212b.size(), this.f32214d, this.f32215e, this.f32216f, this.f32217g, this.f32218h, this.f32219i, this.f32220j, this.f32221k, this.f32222l, this.f32223m, this.f32224n, System.currentTimeMillis());
    }

    /* access modifiers changed from: package-private */
    public void b(Bitmap bitmap) {
        m(bitmap, 2);
    }

    /* access modifiers changed from: package-private */
    public void c(Bitmap bitmap) {
        m(bitmap, 3);
    }

    /* access modifiers changed from: package-private */
    public void d() {
        this.f32213c.sendEmptyMessage(0);
    }

    /* access modifiers changed from: package-private */
    public void e() {
        this.f32213c.sendEmptyMessage(1);
    }

    /* access modifiers changed from: package-private */
    public void f(long j10) {
        Handler handler = this.f32213c;
        handler.sendMessage(handler.obtainMessage(4, Long.valueOf(j10)));
    }

    /* access modifiers changed from: package-private */
    public void h(long j10) {
        int i10 = this.f32223m + 1;
        this.f32223m = i10;
        long j11 = this.f32217g + j10;
        this.f32217g = j11;
        this.f32220j = g(i10, j11);
    }

    /* access modifiers changed from: package-private */
    public void i(long j10) {
        this.f32224n++;
        long j11 = this.f32218h + j10;
        this.f32218h = j11;
        this.f32221k = g(this.f32223m, j11);
    }

    /* access modifiers changed from: package-private */
    public void j() {
        this.f32214d++;
    }

    /* access modifiers changed from: package-private */
    public void k() {
        this.f32215e++;
    }

    /* access modifiers changed from: package-private */
    public void l(Long l10) {
        this.f32222l++;
        long longValue = this.f32216f + l10.longValue();
        this.f32216f = longValue;
        this.f32219i = g(this.f32222l, longValue);
    }
}
