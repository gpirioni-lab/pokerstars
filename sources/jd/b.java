package jd;

import android.animation.ValueAnimator;
import com.plaid.internal.core.ui_components.PlaidLoadingView;
import java.util.List;

public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f26310a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PlaidLoadingView f26311b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f26312c;

    public /* synthetic */ b(long j10, PlaidLoadingView plaidLoadingView, List list) {
        this.f26310a = j10;
        this.f26311b = plaidLoadingView;
        this.f26312c = list;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        PlaidLoadingView.a(this.f26310a, this.f26311b, this.f26312c, valueAnimator);
    }
}
