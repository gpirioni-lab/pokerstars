package bb;

import android.content.Context;
import android.content.Intent;
import bb.u;
import com.liveperson.infra.o;
import java.util.concurrent.BlockingQueue;

public final /* synthetic */ class t implements o.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u.a f20524a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BlockingQueue f20525b;

    public /* synthetic */ t(u.a aVar, BlockingQueue blockingQueue) {
        this.f20524a = aVar;
        this.f20525b = blockingQueue;
    }

    public final void a(Context context, Intent intent) {
        this.f20524a.g(this.f20525b, context, intent);
    }
}
