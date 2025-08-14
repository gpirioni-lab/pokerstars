package o0;

import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Objects;

@RequiresApi
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final c f13115a;

    @RequiresApi
    /* renamed from: o0.a$a  reason: collision with other inner class name */
    private static class C0184a implements c {

        /* renamed from: a  reason: collision with root package name */
        private final InputConfiguration f13116a;

        C0184a(@NonNull Object obj) {
            this.f13116a = (InputConfiguration) obj;
        }

        @Nullable
        public Object a() {
            return this.f13116a;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            return Objects.equals(this.f13116a, ((c) obj).a());
        }

        public int hashCode() {
            return this.f13116a.hashCode();
        }

        @NonNull
        public String toString() {
            return this.f13116a.toString();
        }
    }

    @RequiresApi
    private static final class b extends C0184a {
        b(@NonNull Object obj) {
            super(obj);
        }
    }

    private interface c {
        @Nullable
        Object a();
    }

    private a(@NonNull c cVar) {
        this.f13115a = cVar;
    }

    @Nullable
    public static a b(@Nullable Object obj) {
        int i10;
        if (obj == null || (i10 = Build.VERSION.SDK_INT) < 23) {
            return null;
        }
        if (i10 >= 31) {
            return new a(new b(obj));
        }
        return new a(new C0184a(obj));
    }

    @Nullable
    public Object a() {
        return this.f13115a.a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        return this.f13115a.equals(((a) obj).f13115a);
    }

    public int hashCode() {
        return this.f13115a.hashCode();
    }

    @NonNull
    public String toString() {
        return this.f13115a.toString();
    }
}
