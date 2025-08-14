package androidx.camera.view;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.o3;
import androidx.camera.view.PreviewView;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

@RequiresApi
abstract class l {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    Size f3125a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    FrameLayout f3126b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final f f3127c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f3128d = false;

    interface a {
        void a();
    }

    l(@NonNull FrameLayout frameLayout, @NonNull f fVar) {
        this.f3126b = frameLayout;
        this.f3127c = fVar;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Bitmap a() {
        Bitmap c10 = c();
        if (c10 == null) {
            return null;
        }
        return this.f3127c.a(c10, new Size(this.f3126b.getWidth(), this.f3126b.getHeight()), this.f3126b.getLayoutDirection());
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract View b();

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract Bitmap c();

    /* access modifiers changed from: package-private */
    public abstract void d();

    /* access modifiers changed from: package-private */
    public abstract void e();

    /* access modifiers changed from: package-private */
    public void f() {
        this.f3128d = true;
        h();
    }

    /* access modifiers changed from: package-private */
    public abstract void g(@NonNull o3 o3Var, @Nullable a aVar);

    /* access modifiers changed from: package-private */
    public void h() {
        View b10 = b();
        if (b10 != null && this.f3128d) {
            this.f3127c.q(new Size(this.f3126b.getWidth(), this.f3126b.getHeight()), this.f3126b.getLayoutDirection(), b10);
        }
    }

    /* access modifiers changed from: package-private */
    public abstract void i(@NonNull Executor executor, @NonNull PreviewView.e eVar);

    /* access modifiers changed from: package-private */
    @NonNull
    public abstract ListenableFuture<Void> j();
}
