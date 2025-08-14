package androidx.work;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;

public interface s {
    @SuppressLint({"SyntheticAccessor"})

    /* renamed from: a  reason: collision with root package name */
    public static final b.c f7733a = new b.c();
    @SuppressLint({"SyntheticAccessor"})

    /* renamed from: b  reason: collision with root package name */
    public static final b.C0116b f7734b = new b.C0116b();

    public static abstract class b {

        public static final class a extends b {

            /* renamed from: a  reason: collision with root package name */
            private final Throwable f7735a;

            public a(@NonNull Throwable th2) {
                this.f7735a = th2;
            }

            @NonNull
            public Throwable a() {
                return this.f7735a;
            }

            @NonNull
            public String toString() {
                return "FAILURE (" + this.f7735a.getMessage() + ")";
            }
        }

        /* renamed from: androidx.work.s$b$b  reason: collision with other inner class name */
        public static final class C0116b extends b {
            @NonNull
            public String toString() {
                return "IN_PROGRESS";
            }

            private C0116b() {
            }
        }

        public static final class c extends b {
            @NonNull
            public String toString() {
                return "SUCCESS";
            }

            private c() {
            }
        }

        b() {
        }
    }
}
