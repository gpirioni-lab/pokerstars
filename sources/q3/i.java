package q3;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.annotation.RequiresApi;
import androidx.work.impl.constraints.trackers.ConstraintTracker;
import androidx.work.p;
import kotlin.Metadata;
import o3.b;
import org.jetbrains.annotations.NotNull;
import s3.k;
import s3.o;
import t3.c;

@RequiresApi
@Metadata(bv = {}, d1 = {"\u00001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\n\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00028VX\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lq3/i;", "Landroidx/work/impl/constraints/trackers/ConstraintTracker;", "Lo3/b;", "", "g", "h", "Landroid/net/ConnectivityManager;", "f", "Landroid/net/ConnectivityManager;", "connectivityManager", "q3/i$a", "Lq3/i$a;", "networkCallback", "j", "()Lo3/b;", "initialState", "Landroid/content/Context;", "context", "Lt3/c;", "taskExecutor", "<init>", "(Landroid/content/Context;Lt3/c;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class i extends ConstraintTracker<b> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final ConnectivityManager f13872f = ((ConnectivityManager) c().getSystemService("connectivity"));
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final a f13873g = new a(this);

    @Metadata(bv = {}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"q3/i$a", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "capabilities", "", "onCapabilitiesChanged", "onLost", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f13874a;

        a(i iVar) {
            this.f13874a = iVar;
        }

        public void onCapabilitiesChanged(@NotNull Network network, @NotNull NetworkCapabilities networkCapabilities) {
            p e10 = p.e();
            String b10 = j.f13875a;
            e10.a(b10, "Network capabilities changed: " + networkCapabilities);
            i iVar = this.f13874a;
            iVar.f(j.c(iVar.f13872f));
        }

        public void onLost(@NotNull Network network) {
            p.e().a(j.f13875a, "Network connection lost");
            i iVar = this.f13874a;
            iVar.f(j.c(iVar.f13872f));
        }
    }

    public i(@NotNull Context context, @NotNull c cVar) {
        super(context, cVar);
    }

    public void g() {
        try {
            p.e().a(j.f13875a, "Registering network callback");
            o.a(this.f13872f, this.f13873g);
        } catch (IllegalArgumentException e10) {
            p.e().d(j.f13875a, "Received exception while registering network callback", e10);
        } catch (SecurityException e11) {
            p.e().d(j.f13875a, "Received exception while registering network callback", e11);
        }
    }

    public void h() {
        try {
            p.e().a(j.f13875a, "Unregistering network callback");
            k.c(this.f13872f, this.f13873g);
        } catch (IllegalArgumentException e10) {
            p.e().d(j.f13875a, "Received exception while unregistering network callback", e10);
        } catch (SecurityException e11) {
            p.e().d(j.f13875a, "Received exception while unregistering network callback", e11);
        }
    }

    @NotNull
    /* renamed from: j */
    public b d() {
        return j.c(this.f13872f);
    }
}
