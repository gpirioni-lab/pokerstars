package fj;

import androidx.annotation.NonNull;
import fj.f;
import java.util.List;

public abstract class h {

    public interface a<T> {
        void a(@NonNull List<T> list);
    }

    public abstract void a(int i10, @NonNull a<f.a> aVar);

    public abstract void b(int i10, @NonNull a<f.b> aVar);

    public abstract <T extends Appendable & CharSequence> void c(@NonNull T t10, @NonNull String str);

    public abstract void d();
}
