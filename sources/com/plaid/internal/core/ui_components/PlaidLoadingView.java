package com.plaid.internal.core.ui_components;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.res.h;
import com.plaid.link.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0014B'\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t¨\u0006\u0015"}, d2 = {"Lcom/plaid/internal/core/ui_components/PlaidLoadingView;", "Landroid/widget/FrameLayout;", "", "text", "", "setText", "Lcom/plaid/internal/core/ui_components/PlaidLoadingView$a;", "color", "setProgressColor", "Landroid/view/View$OnClickListener;", "listener", "setClickListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "a", "ui-components_release"}, k = 1, mv = {1, 6, 0})
public final class PlaidLoadingView extends FrameLayout {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f21979e = 0;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final ProgressBar f21980a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final ProgressBar f21981b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f21982c;

    /* renamed from: d  reason: collision with root package name */
    public ObjectAnimator f21983d;

    public enum a {
        Blue(R.color.plaid_blue_800),
        Green(R.color.plaid_green_800),
        Yellow(R.color.plaid_yellow_800),
        Red(R.color.plaid_red_800),
        Purple(R.color.plaid_purple_800);
        
        @NotNull
        public static final C0325a Companion = null;

        /* renamed from: a  reason: collision with root package name */
        public final int f21985a;

        /* renamed from: com.plaid.internal.core.ui_components.PlaidLoadingView$a$a  reason: collision with other inner class name */
        public static final class C0325a {
        }

        /* access modifiers changed from: public */
        static {
            Companion = new C0325a();
        }

        /* access modifiers changed from: public */
        a(int i10) {
            this.f21985a = i10;
        }

        public final int getColorResId() {
            return this.f21985a;
        }
    }

    public static final class b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PlaidLoadingView f21986a;

        public b(PlaidLoadingView plaidLoadingView) {
            this.f21986a = plaidLoadingView;
        }

        public void onAnimationCancel(Animator animator) {
            this.f21986a.setVisibility(8);
        }

        public void onAnimationEnd(Animator animator) {
            this.f21986a.setVisibility(8);
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationStart(Animator animator) {
            this.f21986a.setVisibility(0);
        }
    }

    public PlaidLoadingView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
    }

    public PlaidLoadingView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PlaidLoadingView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final void a(int i10, int i11, long j10, long j11, List<String> list, ProgressBar progressBar) {
        ObjectAnimator objectAnimator = this.f21983d;
        if (objectAnimator != null) {
            objectAnimator.end();
        }
        ObjectAnimator ofInt = ObjectAnimator.ofInt(progressBar, "progress", new int[]{i10, i11});
        ofInt.setStartDelay(j10);
        ofInt.setDuration(j11);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addListener(new b(this));
        if (true ^ list.isEmpty()) {
            ofInt.addUpdateListener(new jd.b(j11 / ((long) list.size()), this, list));
        }
        this.f21983d = ofInt;
        ofInt.start();
    }

    public final void setClickListener(View.OnClickListener onClickListener) {
        setOnClickListener(onClickListener);
    }

    public final void setProgressColor(a aVar) {
        if (aVar != null) {
            this.f21981b.setIndeterminateTintList(ColorStateList.valueOf(h.d(getResources(), aVar.getColorResId(), getContext().getTheme())));
        }
    }

    public final void setText(CharSequence charSequence) {
        this.f21982c.setText(charSequence);
    }

    public PlaidLoadingView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        View.inflate(context, R.layout.plaid_loading, this);
        this.f21980a = (ProgressBar) findViewById(R.id.background_progress);
        this.f21981b = (ProgressBar) findViewById(R.id.indeterminate_progress);
        this.f21982c = (TextView) findViewById(R.id.text);
    }

    public static final void a(long j10, PlaidLoadingView plaidLoadingView, List list, ValueAnimator valueAnimator) {
        plaidLoadingView.setText((CharSequence) list.get(m.g((int) (valueAnimator.getCurrentPlayTime() / j10), list.size() - 1)));
    }
}
