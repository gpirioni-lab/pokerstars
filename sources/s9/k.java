package s9;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import s9.q;
import u7.c;
import x8.f;

public class k extends HandlerThread implements MessageQueue.IdleHandler {

    /* renamed from: a  reason: collision with root package name */
    private volatile Handler f27894a;

    /* renamed from: b  reason: collision with root package name */
    private f f27895b;

    /* renamed from: c  reason: collision with root package name */
    private MessageQueue f27896c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public q f27897d;

    /* renamed from: e  reason: collision with root package name */
    private CountDownLatch f27898e;

    private static class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<k> f27899a;

        a(Looper looper, k kVar) {
            super(looper);
            this.f27899a = new WeakReference<>(kVar);
        }

        public void handleMessage(Message message) {
            k kVar = this.f27899a.get();
            if (kVar != null) {
                kVar.f27897d.a(message);
            }
        }
    }

    public k(String str) {
        this(str, 0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(q qVar) {
        this.f27897d = qVar;
    }

    public void e() {
        try {
            this.f27898e.await();
            this.f27894a.removeCallbacksAndMessages((Object) null);
        } catch (Exception e10) {
            c cVar = c.f17176a;
            cVar.e("DispatchQueue" + getName(), r7.a.ERR_00000006, "Handler is not ready", e10);
        }
    }

    public void f() {
        try {
            this.f27898e.await();
            MessageQueue messageQueue = this.f27896c;
            if (messageQueue != null) {
                messageQueue.removeIdleHandler(this);
            }
            this.f27894a.getLooper().quit();
            quit();
            c cVar = c.f17176a;
            cVar.a("DispatchQueue", "dispose " + Thread.currentThread().getName());
        } catch (Exception e10) {
            c cVar2 = c.f17176a;
            cVar2.e("DispatchQueue" + getName(), r7.a.ERR_00000007, "Handler is not ready", e10);
        }
    }

    public boolean g() {
        try {
            this.f27898e.await();
            if (this.f27894a.getLooper().getThread() == Thread.currentThread()) {
                return true;
            }
            return false;
        } catch (Exception e10) {
            c cVar = c.f17176a;
            cVar.e("DispatchQueue " + getName(), r7.a.ERR_00000008, "Handler latch problem", e10);
            return false;
        }
    }

    public boolean h() {
        return isAlive();
    }

    public void j(Runnable runnable) {
        k(runnable, 0);
    }

    public void k(Runnable runnable, long j10) {
        try {
            this.f27898e.await();
            this.f27894a.postDelayed(runnable, j10);
        } catch (Exception e10) {
            c cVar = c.f17176a;
            cVar.e("DispatchQueue" + getName(), r7.a.ERR_00000003, "Handler is not ready", e10);
        }
    }

    public boolean l(int i10) {
        try {
            this.f27898e.await();
            if (!this.f27894a.hasMessages(i10)) {
                return false;
            }
            this.f27894a.removeMessages(i10);
            return true;
        } catch (Exception e10) {
            c cVar = c.f17176a;
            cVar.e("DispatchQueue" + getName(), r7.a.ERR_00000005, "Handler is not ready", e10);
            return false;
        }
    }

    public void m(Runnable runnable) {
        try {
            this.f27898e.await();
            this.f27894a.removeCallbacks(runnable);
        } catch (Exception e10) {
            c cVar = c.f17176a;
            cVar.e("DispatchQueue" + getName(), r7.a.ERR_00000004, "Handler is not ready", e10);
        }
    }

    public void n(Message message) {
        o(message, 0);
    }

    public void o(Message message, int i10) {
        try {
            this.f27898e.await();
            this.f27894a.sendMessageDelayed(message, (long) i10);
        } catch (Exception e10) {
            c cVar = c.f17176a;
            cVar.e("DispatchQueue" + getName(), r7.a.ERR_00000002, "Handler is not ready", e10);
        }
    }

    /* access modifiers changed from: protected */
    public void onLooperPrepared() {
        if (this.f27895b != null) {
            MessageQueue myQueue = Looper.myQueue();
            this.f27896c = myQueue;
            myQueue.addIdleHandler(this);
        }
        this.f27894a = new a(getLooper(), this);
        this.f27898e.countDown();
    }

    public void p(q qVar) {
        j(new j(this, qVar));
    }

    public boolean queueIdle() {
        f fVar = this.f27895b;
        if (fVar == null) {
            return false;
        }
        fVar.queueIdle();
        return true;
    }

    public k(String str, int i10) {
        this(str, i10, (f) null);
    }

    public k(String str, f fVar) {
        this(str, 0, fVar);
    }

    public k(String str, int i10, f fVar) {
        super(str, i10);
        this.f27894a = null;
        this.f27898e = new CountDownLatch(1);
        this.f27897d = new q.a();
        this.f27895b = fVar;
        start();
    }
}
