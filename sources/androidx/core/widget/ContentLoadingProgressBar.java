package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class ContentLoadingProgressBar extends ProgressBar {

    /* renamed from: a  reason: collision with root package name */
    long f4883a = -1;

    /* renamed from: b  reason: collision with root package name */
    boolean f4884b = false;

    /* renamed from: c  reason: collision with root package name */
    boolean f4885c = false;

    /* renamed from: d  reason: collision with root package name */
    boolean f4886d = false;

    /* renamed from: e  reason: collision with root package name */
    private final Runnable f4887e = new f(this);

    /* renamed from: f  reason: collision with root package name */
    private final Runnable f4888f = new g(this);

    public ContentLoadingProgressBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c() {
        this.f4884b = false;
        this.f4883a = -1;
        setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.f4885c = false;
        if (!this.f4886d) {
            this.f4883a = System.currentTimeMillis();
            setVisibility(0);
        }
    }

    private void e() {
        removeCallbacks(this.f4887e);
        removeCallbacks(this.f4888f);
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        e();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
    }
}
