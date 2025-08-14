package g4;

import android.view.View;
import androidx.privacysandbox.ads.adservices.topics.a;
import g4.i;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\u0010\u001a\u00028\u0000\u0012\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u001a\u0010\u0010\u001a\u00028\u00008\u0016X\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00068\u0016X\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lg4/e;", "Landroid/view/View;", "T", "Lg4/i;", "", "other", "", "equals", "", "hashCode", "", "toString", "b", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "c", "Z", "a", "()Z", "subtractPadding", "<init>", "(Landroid/view/View;Z)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class e<T extends View> implements i<T> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final T f11510b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f11511c;

    public e(@NotNull T t10, boolean z10) {
        this.f11510b = t10;
        this.f11511c = z10;
    }

    public boolean a() {
        return this.f11511c;
    }

    public Object b(@NotNull d<? super g> dVar) {
        return i.b.h(this, dVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            return Intrinsics.a(getView(), eVar.getView()) && a() == eVar.a();
        }
    }

    @NotNull
    public T getView() {
        return this.f11510b;
    }

    public int hashCode() {
        return (getView().hashCode() * 31) + a.a(a());
    }

    @NotNull
    public String toString() {
        return "RealViewSizeResolver(view=" + getView() + ", subtractPadding=" + a() + ')';
    }
}
