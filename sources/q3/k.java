package q3;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import androidx.work.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o3.b;
import org.jetbrains.annotations.NotNull;
import t3.c;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001a\u0010\u0010\u001a\u00020\u000b8VX\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00028VX\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001a"}, d2 = {"Lq3/k;", "Lq3/e;", "Lo3/b;", "Landroid/content/Intent;", "intent", "", "j", "Landroid/net/ConnectivityManager;", "g", "Landroid/net/ConnectivityManager;", "connectivityManager", "Landroid/content/IntentFilter;", "i", "()Landroid/content/IntentFilter;", "getIntentFilter$annotations", "()V", "intentFilter", "k", "()Lo3/b;", "initialState", "Landroid/content/Context;", "context", "Lt3/c;", "taskExecutor", "<init>", "(Landroid/content/Context;Lt3/c;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class k extends e<b> {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final ConnectivityManager f13876g = ((ConnectivityManager) c().getSystemService("connectivity"));

    public k(@NotNull Context context, @NotNull c cVar) {
        super(context, cVar);
    }

    @NotNull
    public IntentFilter i() {
        return new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
    }

    public void j(@NotNull Intent intent) {
        if (Intrinsics.a(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE")) {
            p.e().a(j.f13875a, "Network broadcast received");
            f(j.c(this.f13876g));
        }
    }

    @NotNull
    /* renamed from: k */
    public b d() {
        return j.c(this.f13876g);
    }
}
