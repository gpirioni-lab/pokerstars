package nb;

import com.liveperson.infra.g;
import gb.x3;
import kotlin.Metadata;
import n8.b;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J*\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u00060\nj\u0002`\u000b\u0018\u00010\bH&J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH&J \u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H&R\u0014\u0010\u0017\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0014\u0010 \u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010$\u001a\u00020\u00188&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010#R\u001c\u0010'\u001a\u00020\u00188&@&X¦\u000e¢\u0006\f\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010#¨\u0006("}, d2 = {"Lnb/c;", "", "Lgb/x3;", "message", "", "d", "", "dialogId", "Lcom/liveperson/infra/g;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "callback", "a", "", "requestId", "j", "brandId", "Ln8/b;", "welcomeMessage", "b", "k", "()Ljava/lang/String;", "currentBrandId", "", "e", "()Z", "isOfflineModeEnabled", "f", "isOfflineWelcomeMessageEnabled", "l", "()I", "offlineModePCSBehavior", "i", "g", "(Z)V", "isSubscribedToActiveDialog", "c", "h", "isFullySynced", "messaging_release"}, k = 1, mv = {1, 6, 0})
public interface c {
    void a(@NotNull String str, g<Integer, Exception> gVar);

    void b(@NotNull String str, @NotNull String str2, @NotNull b bVar);

    boolean c();

    void d(@NotNull x3 x3Var);

    boolean e();

    boolean f();

    void g(boolean z10);

    void h(boolean z10);

    boolean i();

    void j(long j10);

    @NotNull
    String k();

    int l();
}
