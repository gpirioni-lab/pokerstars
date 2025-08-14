package com.urbanairship.images;

import android.content.Context;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.AirshipExecutors;
import com.urbanairship.CancelableOperation;
import com.urbanairship.UALog;
import com.urbanairship.util.ImageUtils;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.concurrent.Executor;

abstract class e {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f37380a = AirshipExecutors.threadPoolExecutor();

    /* renamed from: b  reason: collision with root package name */
    private final Handler f37381b = new Handler(Looper.getMainLooper());

    /* renamed from: c  reason: collision with root package name */
    private final ImageRequestOptions f37382c;

    /* renamed from: d  reason: collision with root package name */
    private final a f37383d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final WeakReference<ImageView> f37384e;

    /* renamed from: f  reason: collision with root package name */
    private final Context f37385f;

    /* renamed from: g  reason: collision with root package name */
    private final CancelableOperation f37386g = new CancelableOperation();

    /* renamed from: h  reason: collision with root package name */
    private final ColorDrawable f37387h;

    /* renamed from: i  reason: collision with root package name */
    private ViewTreeObserver.OnPreDrawListener f37388i;

    /* renamed from: j  reason: collision with root package name */
    private int f37389j;

    /* renamed from: k  reason: collision with root package name */
    private int f37390k;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        public boolean onPreDraw() {
            ImageView imageView = (ImageView) e.this.f37384e.get();
            if (imageView == null) {
                return true;
            }
            imageView.getViewTreeObserver().removeOnPreDrawListener(this);
            if (!imageView.getViewTreeObserver().isAlive()) {
                return true;
            }
            if (imageView.getHeight() == 0 && imageView.getWidth() == 0) {
                e.this.m(imageView, false);
                return true;
            }
            e.this.g();
            return true;
        }
    }

    e(@NonNull Context context, @NonNull a aVar, @NonNull ImageView imageView, @NonNull ImageRequestOptions imageRequestOptions) {
        this.f37385f = context;
        this.f37383d = aVar;
        this.f37382c = imageRequestOptions;
        this.f37384e = new WeakReference<>(imageView);
        this.f37387h = new ColorDrawable(androidx.core.content.a.getColor(context, 17170445));
    }

    private boolean e(Drawable drawable) {
        ImageView imageView = this.f37384e.get();
        if (drawable == null || imageView == null || this.f37386g.isCancelled()) {
            return false;
        }
        this.f37381b.post(new d(this, drawable, imageView));
        return true;
    }

    @Nullable
    private Drawable h() throws IOException {
        ImageUtils.DrawableResult fetchScaledDrawable;
        this.f37383d.c();
        if (this.f37384e.get() == null || this.f37382c.getUrl() == null || (fetchScaledDrawable = ImageUtils.fetchScaledDrawable(this.f37385f, new URL(this.f37382c.getUrl()), this.f37389j, this.f37390k, this.f37382c.getZeroWidthFallback(), this.f37382c.getZeroHeightFallback())) == null) {
            return null;
        }
        this.f37383d.a(i(), fetchScaledDrawable.drawable, fetchScaledDrawable.bytes);
        return fetchScaledDrawable.drawable;
    }

    @NonNull
    private String i() {
        if (this.f37382c.getUrl() == null) {
            return "";
        }
        return this.f37382c.getUrl() + ",size(" + this.f37389j + "x" + this.f37390k + ")";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(Drawable drawable, ImageView imageView) {
        try {
            TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{this.f37387h, drawable});
            imageView.setImageDrawable(transitionDrawable);
            transitionDrawable.startTransition(200);
            if (Build.VERSION.SDK_INT >= 28 && (drawable instanceof AnimatedImageDrawable)) {
                ((AnimatedImageDrawable) drawable).start();
            }
        } catch (Exception e10) {
            UALog.w(e10, "ImageRequest failed! Unable to apply drawable.", new Object[0]);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(Drawable drawable, ImageView imageView) {
        if (!this.f37386g.isCancelled()) {
            m(imageView, e(drawable));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(ImageView imageView) {
        if (!this.f37386g.isCancelled()) {
            try {
                Drawable h10 = h();
                if (h10 != null) {
                    this.f37386g.addOnRun(new c(this, h10, imageView));
                    this.f37386g.run();
                }
            } catch (Exception e10) {
                UALog.d(e10, "Unable to fetch bitmap", new Object[0]);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void f() {
        ImageView imageView = this.f37384e.get();
        if (!(imageView == null || this.f37388i == null)) {
            imageView.getViewTreeObserver().removeOnPreDrawListener(this.f37388i);
            this.f37384e.clear();
        }
        this.f37386g.cancel();
    }

    /* access modifiers changed from: package-private */
    public void g() {
        if (!this.f37386g.isCancelled()) {
            ImageView imageView = this.f37384e.get();
            if (imageView == null) {
                m((ImageView) null, false);
                return;
            }
            this.f37389j = imageView.getWidth();
            int height = imageView.getHeight();
            this.f37390k = height;
            if (this.f37389j == 0 && height == 0) {
                this.f37388i = new a();
                imageView.getViewTreeObserver().addOnPreDrawListener(this.f37388i);
                return;
            }
            Drawable b10 = this.f37383d.b(i());
            if (b10 != null) {
                imageView.setImageDrawable(b10);
                m(imageView, true);
                return;
            }
            if (this.f37382c.getPlaceHolder() != 0) {
                imageView.setImageResource(this.f37382c.getPlaceHolder());
            } else {
                imageView.setImageDrawable((Drawable) null);
            }
            this.f37380a.execute(new b(this, imageView));
        }
    }

    /* access modifiers changed from: package-private */
    public abstract void m(@Nullable ImageView imageView, boolean z10);
}
