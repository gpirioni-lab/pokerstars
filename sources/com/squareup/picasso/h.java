package com.squareup.picasso;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;

class h implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    private final y f32276a;
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    final WeakReference<ImageView> f32277b;
    @VisibleForTesting

    /* renamed from: c  reason: collision with root package name */
    e f32278c;

    h(y yVar, ImageView imageView, e eVar) {
        this.f32276a = yVar;
        this.f32277b = new WeakReference<>(imageView);
        this.f32278c = eVar;
        imageView.addOnAttachStateChangeListener(this);
        if (imageView.getWindowToken() != null) {
            onViewAttachedToWindow(imageView);
        }
    }

    /* access modifiers changed from: package-private */
    public void a() {
        this.f32276a.d();
        this.f32278c = null;
        ImageView imageView = this.f32277b.get();
        if (imageView != null) {
            this.f32277b.clear();
            imageView.removeOnAttachStateChangeListener(this);
            ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public Object b() {
        return this.f32276a.j();
    }

    public boolean onPreDraw() {
        ImageView imageView = this.f32277b.get();
        if (imageView == null) {
            return true;
        }
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        int width = imageView.getWidth();
        int height = imageView.getHeight();
        if (width > 0 && height > 0) {
            imageView.removeOnAttachStateChangeListener(this);
            viewTreeObserver.removeOnPreDrawListener(this);
            this.f32277b.clear();
            this.f32276a.y().t(width, height).l(imageView, this.f32278c);
        }
        return true;
    }

    public void onViewAttachedToWindow(View view) {
        view.getViewTreeObserver().addOnPreDrawListener(this);
    }

    public void onViewDetachedFromWindow(View view) {
        view.getViewTreeObserver().removeOnPreDrawListener(this);
    }
}
