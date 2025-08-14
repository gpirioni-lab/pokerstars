package bj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ko.s;

public interface j {

    public interface a {
        @NonNull
        <N extends s> a a(@NonNull Class<N> cls, @Nullable s sVar);

        @NonNull
        j build();
    }

    @Nullable
    <N extends s> s get(@NonNull Class<N> cls);
}
