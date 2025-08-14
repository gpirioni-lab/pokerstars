package b1;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@RequiresApi
public class v {

    /* renamed from: a  reason: collision with root package name */
    public static final v f7957a;

    /* renamed from: b  reason: collision with root package name */
    public static final v f7958b;

    /* renamed from: c  reason: collision with root package name */
    public static final v f7959c;

    /* renamed from: d  reason: collision with root package name */
    public static final v f7960d;

    /* renamed from: e  reason: collision with root package name */
    public static final v f7961e;

    /* renamed from: f  reason: collision with root package name */
    public static final v f7962f;

    /* renamed from: g  reason: collision with root package name */
    static final v f7963g = b.e(-1, "NONE");

    /* renamed from: h  reason: collision with root package name */
    private static final Set<v> f7964h;

    /* renamed from: i  reason: collision with root package name */
    private static final List<v> f7965i;

    @AutoValue
    static abstract class b extends v {
        b() {
            super();
        }

        @NonNull
        static b e(int i10, @NonNull String str) {
            return new i(i10, str);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract String c();

        /* access modifiers changed from: package-private */
        public abstract int d();
    }

    static {
        b e10 = b.e(4, "SD");
        f7957a = e10;
        b e11 = b.e(5, "HD");
        f7958b = e11;
        b e12 = b.e(6, "FHD");
        f7959c = e12;
        b e13 = b.e(8, "UHD");
        f7960d = e13;
        b e14 = b.e(0, "LOWEST");
        f7961e = e14;
        b e15 = b.e(1, "HIGHEST");
        f7962f = e15;
        f7964h = new HashSet(Arrays.asList(new v[]{e14, e15, e10, e11, e12, e13}));
        f7965i = Arrays.asList(new v[]{e13, e12, e11, e10});
    }

    static boolean a(@NonNull v vVar) {
        return f7964h.contains(vVar);
    }

    @NonNull
    static List<v> b() {
        return new ArrayList(f7965i);
    }

    private v() {
    }
}
