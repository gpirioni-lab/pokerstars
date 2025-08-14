package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    private final DataSetObservable f7216a = new DataSetObservable();

    /* renamed from: b  reason: collision with root package name */
    private DataSetObserver f7217b;

    public abstract void b(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj);

    @Deprecated
    public void c(@NonNull View view) {
    }

    public void d(@NonNull ViewGroup viewGroup) {
        c(viewGroup);
    }

    public abstract int e();

    public int f(@NonNull Object obj) {
        return -1;
    }

    @Nullable
    public CharSequence g(int i10) {
        return null;
    }

    public float h(int i10) {
        return 1.0f;
    }

    @NonNull
    public abstract Object i(@NonNull ViewGroup viewGroup, int i10);

    public abstract boolean j(@NonNull View view, @NonNull Object obj);

    public void k() {
        synchronized (this) {
            DataSetObserver dataSetObserver = this.f7217b;
            if (dataSetObserver != null) {
                dataSetObserver.onChanged();
            }
        }
        this.f7216a.notifyChanged();
    }

    public void l(@NonNull DataSetObserver dataSetObserver) {
        this.f7216a.registerObserver(dataSetObserver);
    }

    public void m(@Nullable Parcelable parcelable, @Nullable ClassLoader classLoader) {
    }

    @Nullable
    public Parcelable n() {
        return null;
    }

    @Deprecated
    public void o(@NonNull View view, int i10, @NonNull Object obj) {
    }

    public void p(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        o(viewGroup, i10, obj);
    }

    /* access modifiers changed from: package-private */
    public void q(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f7217b = dataSetObserver;
        }
    }

    @Deprecated
    public void r(@NonNull View view) {
    }

    public void s(@NonNull ViewGroup viewGroup) {
        r(viewGroup);
    }

    public void t(@NonNull DataSetObserver dataSetObserver) {
        this.f7216a.unregisterObserver(dataSetObserver);
    }
}
