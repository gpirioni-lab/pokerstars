package b1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;

@RequiresApi
public abstract class m1 {

    /* renamed from: a  reason: collision with root package name */
    private final s f7870a;

    /* renamed from: b  reason: collision with root package name */
    private final y0 f7871b;

    @RequiresApi
    public static final class a extends m1 {

        /* renamed from: c  reason: collision with root package name */
        private final t f7872c;

        /* renamed from: d  reason: collision with root package name */
        private final int f7873d;

        /* renamed from: e  reason: collision with root package name */
        private final Throwable f7874e;

        a(@NonNull s sVar, @NonNull y0 y0Var, @NonNull t tVar, int i10, @Nullable Throwable th2) {
            super(sVar, y0Var);
            this.f7872c = tVar;
            this.f7873d = i10;
            this.f7874e = th2;
        }

        @NonNull
        static String g(int i10) {
            switch (i10) {
                case 0:
                    return "ERROR_NONE";
                case 1:
                    return "ERROR_UNKNOWN";
                case 2:
                    return "ERROR_FILE_SIZE_LIMIT_REACHED";
                case 3:
                    return "ERROR_INSUFFICIENT_STORAGE";
                case 4:
                    return "ERROR_SOURCE_INACTIVE";
                case 5:
                    return "ERROR_INVALID_OUTPUT_OPTIONS";
                case 6:
                    return "ERROR_ENCODING_FAILED";
                case 7:
                    return "ERROR_RECORDER_ERROR";
                case 8:
                    return "ERROR_NO_VALID_DATA";
                default:
                    return "Unknown(" + i10 + ")";
            }
        }

        public int h() {
            return this.f7873d;
        }

        public boolean i() {
            return this.f7873d != 0;
        }
    }

    @RequiresApi
    public static final class b extends m1 {
        b(@NonNull s sVar, @NonNull y0 y0Var) {
            super(sVar, y0Var);
        }
    }

    @RequiresApi
    public static final class c extends m1 {
        c(@NonNull s sVar, @NonNull y0 y0Var) {
            super(sVar, y0Var);
        }
    }

    @RequiresApi
    public static final class d extends m1 {
        d(@NonNull s sVar, @NonNull y0 y0Var) {
            super(sVar, y0Var);
        }
    }

    m1(@NonNull s sVar, @NonNull y0 y0Var) {
        this.f7870a = (s) i.g(sVar);
        this.f7871b = (y0) i.g(y0Var);
    }

    @NonNull
    static a a(@NonNull s sVar, @NonNull y0 y0Var, @NonNull t tVar) {
        return new a(sVar, y0Var, tVar, 0, (Throwable) null);
    }

    @NonNull
    static a b(@NonNull s sVar, @NonNull y0 y0Var, @NonNull t tVar, int i10, @Nullable Throwable th2) {
        boolean z10;
        if (i10 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.b(z10, "An error type is required.");
        return new a(sVar, y0Var, tVar, i10, th2);
    }

    @NonNull
    static b d(@NonNull s sVar, @NonNull y0 y0Var) {
        return new b(sVar, y0Var);
    }

    @NonNull
    static c e(@NonNull s sVar, @NonNull y0 y0Var) {
        return new c(sVar, y0Var);
    }

    @NonNull
    static d f(@NonNull s sVar, @NonNull y0 y0Var) {
        return new d(sVar, y0Var);
    }

    @NonNull
    public s c() {
        return this.f7870a;
    }
}
