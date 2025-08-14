package s5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.f;

public interface d<T> {

    public interface a<T> {
        void c(@NonNull Exception exc);

        void f(@Nullable T t10);
    }

    @NonNull
    Class<T> a();

    void b();

    void cancel();

    void d(@NonNull f fVar, @NonNull a<? super T> aVar);

    @NonNull
    r5.a e();
}
