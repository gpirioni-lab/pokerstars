package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.v1;
import java.util.HashSet;
import java.util.Set;

@RequiresApi
public abstract class m0 implements v1 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2537a = new Object();

    /* renamed from: b  reason: collision with root package name */
    protected final v1 f2538b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<a> f2539c = new HashSet();

    public interface a {
        void a(@NonNull v1 v1Var);
    }

    protected m0(@NonNull v1 v1Var) {
        this.f2538b = v1Var;
    }

    @NonNull
    public s1 G0() {
        return this.f2538b.G0();
    }

    @Nullable
    public Image L0() {
        return this.f2538b.L0();
    }

    public void U(@Nullable Rect rect) {
        this.f2538b.U(rect);
    }

    public void a(@NonNull a aVar) {
        synchronized (this.f2537a) {
            this.f2539c.add(aVar);
        }
    }

    /* access modifiers changed from: protected */
    public void b() {
        HashSet<a> hashSet;
        synchronized (this.f2537a) {
            hashSet = new HashSet<>(this.f2539c);
        }
        for (a a10 : hashSet) {
            a10.a(this);
        }
    }

    public void close() {
        this.f2538b.close();
        b();
    }

    public int getFormat() {
        return this.f2538b.getFormat();
    }

    public int getHeight() {
        return this.f2538b.getHeight();
    }

    public int getWidth() {
        return this.f2538b.getWidth();
    }

    @NonNull
    public v1.a[] m0() {
        return this.f2538b.m0();
    }

    @NonNull
    public Rect t0() {
        return this.f2538b.t0();
    }
}
