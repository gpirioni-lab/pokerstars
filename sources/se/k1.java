package se;

import java.util.Timer;
import java.util.TimerTask;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

public final class k1<O> {

    /* renamed from: a  reason: collision with root package name */
    private final long f28242a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function0<O> f28243b;

    /* renamed from: c  reason: collision with root package name */
    private TimerTask f28244c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private Timer f28245d = new Timer();

    public static final class a extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k1<O> f28246a;

        a(k1<O> k1Var) {
            this.f28246a = k1Var;
        }

        public void run() {
            this.f28246a.b().invoke();
        }
    }

    public k1(long j10, @NotNull Function0<? extends O> function0) {
        this.f28242a = j10;
        this.f28243b = function0;
    }

    public final void a() {
        TimerTask timerTask = this.f28244c;
        if (timerTask != null) {
            timerTask.cancel();
        }
        this.f28245d.cancel();
        this.f28244c = new a(this);
        Timer timer = new Timer();
        this.f28245d = timer;
        timer.schedule(this.f28244c, this.f28242a);
    }

    @NotNull
    public final Function0<O> b() {
        return this.f28243b;
    }
}
