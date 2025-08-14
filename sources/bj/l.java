package bj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ko.s;
import ko.z;

public interface l extends z {

    public interface a {
        void a(@NonNull l lVar, @NonNull s sVar);

        void b(@NonNull l lVar, @NonNull s sVar);
    }

    public interface b {
        @NonNull
        l a(@NonNull g gVar, @NonNull q qVar);

        @NonNull
        <N extends s> b b(@NonNull Class<N> cls, @Nullable c<? super N> cVar);
    }

    public interface c<N extends s> {
        void a(@NonNull l lVar, @NonNull N n10);
    }

    void a(@NonNull s sVar);

    void b(int i10, @Nullable Object obj);

    @NonNull
    t builder();

    void d(@NonNull s sVar);

    int length();

    boolean m(@NonNull s sVar);

    @NonNull
    q n();

    void s(@NonNull s sVar);

    <N extends s> void t(@NonNull N n10, int i10);

    @NonNull
    g v();

    void w();

    void x();
}
