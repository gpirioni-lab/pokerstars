package mb;

import com.liveperson.infra.g;
import gb.n3;
import gb.u3;
import gb.x3;
import gb.z3;
import kotlin.Metadata;
import lb.k;
import n8.b;
import org.jetbrains.annotations.NotNull;
import sa.j0;
import x7.a;
import x7.e;
import x8.o;

@Metadata(bv = {}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b/\u00100J*\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0018\u00010\u0004H\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016J \u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00188\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010!\u001a\u00020\u00188\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR\u0014\u0010$\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010#R\u0014\u0010'\u001a\u00020\u00028VX\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u00188VX\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u001bR\u0014\u0010+\u001a\u00020\u00188VX\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u001bR\u0014\u0010.\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00061"}, d2 = {"Lmb/c;", "Lnb/c;", "", "dialogId", "Lcom/liveperson/infra/g;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "callback", "", "a", "", "requestId", "j", "brandId", "Ln8/b;", "welcomeMessage", "b", "Lgb/x3;", "message", "d", "Lsa/j0;", "Lsa/j0;", "mMessaging", "", "Z", "i", "()Z", "g", "(Z)V", "isSubscribedToActiveDialog", "c", "h", "isFullySynced", "Lgb/n3;", "Lgb/n3;", "mConversationUtils", "k", "()Ljava/lang/String;", "currentBrandId", "e", "isOfflineModeEnabled", "f", "isOfflineWelcomeMessageEnabled", "l", "()I", "offlineModePCSBehavior", "<init>", "(Lsa/j0;)V", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class c implements nb.c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final j0 f27051a;

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f27052b;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f27053c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final n3 f27054d;

    public c(@NotNull j0 j0Var) {
        this.f27051a = j0Var;
        this.f27054d = new n3(j0Var);
    }

    public void a(@NotNull String str, g<Integer, Exception> gVar) {
        this.f27051a.u(k(), str, gVar);
    }

    public void b(@NotNull String str, @NotNull String str2, @NotNull b bVar) {
        this.f27054d.D(str, bVar, str2, z3.b.OFFLINE);
    }

    public boolean c() {
        return this.f27053c;
    }

    public void d(@NotNull x3 x3Var) {
        z3 j10 = x3Var.j();
        u3 f10 = x3Var.f();
        if (f10 == null) {
            this.f27051a.G0(j10.c(), j10.b(), j10.t(), true);
        } else {
            this.f27051a.F0(j10.c(), j10.b(), f10.c(), j10.t(), true);
        }
    }

    public boolean e() {
        return m7.b.b(a.f18885f);
    }

    public boolean f() {
        return m7.b.b(a.lp_is_offline_welcome_message_enabled);
    }

    public void g(boolean z10) {
        this.f27052b = z10;
    }

    public void h(boolean z10) {
        this.f27053c = z10;
    }

    public boolean i() {
        return this.f27052b;
    }

    public void j(long j10) {
        String k10 = k();
        k kVar = new k(this.f27051a, k10, k10, "TEMP_CONVERSATION", "TEMP_DIALOG");
        kVar.k(j10);
        this.f27051a.f28013d.y0(Long.valueOf(j10));
        o.c().j(kVar);
    }

    @NotNull
    public String k() {
        return this.f27051a.z();
    }

    public int l() {
        return m7.b.g(e.lp_offline_messages_for_pcs_behavior);
    }
}
