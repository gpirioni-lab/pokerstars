package ag;

import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.pokerstars.mf.c;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.v0;
import com.urbanairship.remotedata.RemoteData;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import tf.q;

public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e f29169a = new e();

    static final class a extends t implements Function1<ValueAnimator, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ long f29170l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ long f29171m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ BigDecimal f29172n;

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ WeakReference<TextView> f29173o;

        /* renamed from: p  reason: collision with root package name */
        final /* synthetic */ e1 f29174p;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(long j10, long j11, BigDecimal bigDecimal, WeakReference<TextView> weakReference, e1 e1Var) {
            super(1);
            this.f29170l = j10;
            this.f29171m = j11;
            this.f29172n = bigDecimal;
            this.f29173o = weakReference;
            this.f29174p = e1Var;
        }

        /* access modifiers changed from: private */
        public static final void c(long j10, BigDecimal bigDecimal, WeakReference weakReference, e1 e1Var, ValueAnimator valueAnimator) {
            BigDecimal bigDecimal2 = bigDecimal;
            long longValue = j10 + bigDecimal.multiply(new BigDecimal(valueAnimator.getAnimatedValue().toString())).longValue();
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                textView.setText(f1.l(longValue, e1Var, q.f39874p0.c().A(), 0, (q) null, false, 56, (Object) null));
            }
        }

        public final void b(@NotNull ValueAnimator valueAnimator) {
            valueAnimator.setDuration(this.f29170l);
            valueAnimator.setInterpolator(new DecelerateInterpolator());
            valueAnimator.addUpdateListener(new d(this.f29171m, this.f29172n, this.f29173o, this.f29174p));
            valueAnimator.start();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ValueAnimator) obj);
            return Unit.f39065a;
        }
    }

    public static final class b extends v0 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final c f29175a = new c();

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f29176b;

        static final class a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f29177l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(Function0<Unit> function0) {
                super(0);
                this.f29177l = function0;
            }

            public final void invoke() {
                this.f29177l.invoke();
            }
        }

        b(Function0<Unit> function0) {
            this.f29176b = function0;
        }

        public void f(@NotNull o3 o3Var) {
            c.b(this.f29175a, 0, new a(this.f29176b), 1, (Object) null);
        }
    }

    private e() {
    }

    public static final void a(@NotNull TextView textView, @NotNull String str, long j10, long j11) {
        Long l10;
        long j12;
        boolean z10;
        Object tag = textView.getTag();
        if (tag instanceof Long) {
            l10 = (Long) tag;
        } else {
            l10 = null;
        }
        if (l10 != null) {
            j12 = l10.longValue();
        } else {
            j12 = j10;
        }
        if (textView.getTag() == null || j12 != j10) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            BigDecimal bigDecimal = new BigDecimal(j10 - j12);
            e1 a10 = e1.Companion.a(str);
            f29169a.c(new WeakReference(textView), j11, j12, bigDecimal, a10).invoke(ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}));
            textView.setTag(Long.valueOf(j10));
        }
    }

    public static /* synthetic */ void b(TextView textView, String str, long j10, long j11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j11 = RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS;
        }
        a(textView, str, j10, j11);
    }

    private final Function1<ValueAnimator, Unit> c(WeakReference<TextView> weakReference, long j10, long j11, BigDecimal bigDecimal, e1 e1Var) {
        return new a(j10, j11, bigDecimal, weakReference, e1Var);
    }

    @NotNull
    public final v0 d(@NotNull Function0<Unit> function0) {
        return new b(function0);
    }
}
