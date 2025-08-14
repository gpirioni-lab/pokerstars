package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi
public final class b3 extends m0 {

    /* renamed from: d  reason: collision with root package name */
    private final Object f2162d;

    /* renamed from: e  reason: collision with root package name */
    private final s1 f2163e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Rect f2164f;

    /* renamed from: g  reason: collision with root package name */
    private final int f2165g;

    /* renamed from: h  reason: collision with root package name */
    private final int f2166h;

    b3(v1 v1Var, s1 s1Var) {
        this(v1Var, (Size) null, s1Var);
    }

    @NonNull
    public s1 G0() {
        return this.f2163e;
    }

    public void U(@Nullable Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, getWidth(), getHeight())) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.f2162d) {
            this.f2164f = rect;
        }
    }

    public int getHeight() {
        return this.f2166h;
    }

    public int getWidth() {
        return this.f2165g;
    }

    @NonNull
    public Rect t0() {
        synchronized (this.f2162d) {
            if (this.f2164f == null) {
                Rect rect = new Rect(0, 0, getWidth(), getHeight());
                return rect;
            }
            Rect rect2 = new Rect(this.f2164f);
            return rect2;
        }
    }

    public b3(@NonNull v1 v1Var, @Nullable Size size, @NonNull s1 s1Var) {
        super(v1Var);
        this.f2162d = new Object();
        if (size == null) {
            this.f2165g = super.getWidth();
            this.f2166h = super.getHeight();
        } else {
            this.f2165g = size.getWidth();
            this.f2166h = size.getHeight();
        }
        this.f2163e = s1Var;
    }
}
