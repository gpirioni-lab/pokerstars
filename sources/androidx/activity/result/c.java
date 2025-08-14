package androidx.activity.result;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import androidx.core.app.f;

public abstract class c<I> {
    public void a(@SuppressLint({"UnknownNullness"}) I i10) {
        b(i10, (f) null);
    }

    public abstract void b(@SuppressLint({"UnknownNullness"}) I i10, @Nullable f fVar);

    public abstract void c();
}
