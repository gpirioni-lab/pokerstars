package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;
import java.util.Set;

@RequiresApi
public interface u0 {

    @AutoValue
    public static abstract class a<T> {
        a() {
        }

        @NonNull
        public static <T> a<T> a(@NonNull String str, @NonNull Class<?> cls) {
            return b(str, cls, (Object) null);
        }

        @NonNull
        public static <T> a<T> b(@NonNull String str, @NonNull Class<?> cls, @Nullable Object obj) {
            return new e(str, cls, obj);
        }

        @NonNull
        public abstract String c();

        @Nullable
        public abstract Object d();

        @NonNull
        public abstract Class<T> e();
    }

    public interface b {
        boolean a(@NonNull a<?> aVar);
    }

    public enum c {
        ALWAYS_OVERRIDE,
        REQUIRED,
        OPTIONAL
    }

    @Nullable
    <ValueT> ValueT a(@NonNull a<ValueT> aVar);

    boolean b(@NonNull a<?> aVar);

    @NonNull
    Set<a<?>> c();

    @Nullable
    <ValueT> ValueT d(@NonNull a<ValueT> aVar, @Nullable ValueT valuet);

    @NonNull
    c e(@NonNull a<?> aVar);

    void l(@NonNull String str, @NonNull b bVar);

    @Nullable
    <ValueT> ValueT m(@NonNull a<ValueT> aVar, @NonNull c cVar);

    @NonNull
    Set<c> t(@NonNull a<?> aVar);
}
