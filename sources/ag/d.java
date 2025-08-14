package ag;

import ag.e;
import android.animation.ValueAnimator;
import com.pokerstars.mf.e1;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;

public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f29165a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BigDecimal f29166b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ WeakReference f29167c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ e1 f29168d;

    public /* synthetic */ d(long j10, BigDecimal bigDecimal, WeakReference weakReference, e1 e1Var) {
        this.f29165a = j10;
        this.f29166b = bigDecimal;
        this.f29167c = weakReference;
        this.f29168d = e1Var;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        e.a.c(this.f29165a, this.f29166b, this.f29167c, this.f29168d, valueAnimator);
    }
}
