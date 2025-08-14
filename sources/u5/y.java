package u5;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

class y {

    /* renamed from: a  reason: collision with root package name */
    private boolean f15599a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f15600b = new Handler(Looper.getMainLooper(), new a());

    private static final class a implements Handler.Callback {
        a() {
        }

        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((v) message.obj).a();
            return true;
        }
    }

    y() {
    }

    /* access modifiers changed from: package-private */
    public synchronized void a(v<?> vVar) {
        if (this.f15599a) {
            this.f15600b.obtainMessage(1, vVar).sendToTarget();
        } else {
            this.f15599a = true;
            vVar.a();
            this.f15599a = false;
        }
    }
}
