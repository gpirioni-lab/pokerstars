package b1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;
import b1.f;
import b1.s;
import com.google.auto.value.AutoValue;
import java.io.File;

@RequiresApi
public final class p extends s {

    /* renamed from: b  reason: collision with root package name */
    private final b f7937b;

    @RequiresApi
    public static final class a extends s.a<p, a> {

        /* renamed from: b  reason: collision with root package name */
        private final b.a f7938b;

        public a(@NonNull File file) {
            super(new f.b());
            i.h(file, "File can't be null.");
            b.a aVar = (b.a) this.f7945a;
            this.f7938b = aVar;
            aVar.c(file);
        }

        @NonNull
        public p a() {
            return new p(this.f7938b.b());
        }
    }

    @AutoValue
    static abstract class b extends s.b {

        @AutoValue.Builder
        static abstract class a extends s.b.a<a> {
            a() {
            }

            /* access modifiers changed from: package-private */
            @NonNull
            public abstract b b();

            /* access modifiers changed from: package-private */
            @NonNull
            public abstract a c(@NonNull File file);
        }

        b() {
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract File c();
    }

    p(@NonNull b bVar) {
        super(bVar);
        this.f7937b = bVar;
    }

    @NonNull
    public File c() {
        return this.f7937b.c();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        return this.f7937b.equals(((p) obj).f7937b);
    }

    public int hashCode() {
        return this.f7937b.hashCode();
    }

    @NonNull
    public String toString() {
        return this.f7937b.toString().replaceFirst("FileOutputOptionsInternal", "FileOutputOptions");
    }
}
