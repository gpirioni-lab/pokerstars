package k6;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import n6.k;

public abstract class c<T> implements h<T> {

    /* renamed from: a  reason: collision with root package name */
    private final int f11867a;

    /* renamed from: b  reason: collision with root package name */
    private final int f11868b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private com.bumptech.glide.request.c f11869c;

    public c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public void a(@Nullable Drawable drawable) {
    }

    public final void d(@NonNull g gVar) {
    }

    public final void e(@Nullable com.bumptech.glide.request.c cVar) {
        this.f11869c = cVar;
    }

    public void f(@Nullable Drawable drawable) {
    }

    public final void g(@NonNull g gVar) {
        gVar.c(this.f11867a, this.f11868b);
    }

    @Nullable
    public final com.bumptech.glide.request.c getRequest() {
        return this.f11869c;
    }

    public void onDestroy() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public c(int i10, int i11) {
        if (k.r(i10, i11)) {
            this.f11867a = i10;
            this.f11868b = i11;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i10 + " and height: " + i11);
    }
}
