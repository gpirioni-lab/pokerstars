package androidx.camera.core;

import android.util.Rational;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;

@RequiresApi
public final class x3 {

    /* renamed from: a  reason: collision with root package name */
    private int f2834a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private Rational f2835b;

    /* renamed from: c  reason: collision with root package name */
    private int f2836c;

    /* renamed from: d  reason: collision with root package name */
    private int f2837d;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private int f2838a = 1;

        /* renamed from: b  reason: collision with root package name */
        private final Rational f2839b;

        /* renamed from: c  reason: collision with root package name */
        private final int f2840c;

        /* renamed from: d  reason: collision with root package name */
        private int f2841d = 0;

        public a(@NonNull Rational rational, int i10) {
            this.f2839b = rational;
            this.f2840c = i10;
        }

        @NonNull
        public x3 a() {
            i.h(this.f2839b, "The crop aspect ratio must be set.");
            return new x3(this.f2838a, this.f2839b, this.f2840c, this.f2841d);
        }

        @NonNull
        public a b(int i10) {
            this.f2841d = i10;
            return this;
        }

        @NonNull
        public a c(int i10) {
            this.f2838a = i10;
            return this;
        }
    }

    x3(int i10, @NonNull Rational rational, int i11, int i12) {
        this.f2834a = i10;
        this.f2835b = rational;
        this.f2836c = i11;
        this.f2837d = i12;
    }

    @NonNull
    public Rational a() {
        return this.f2835b;
    }

    public int b() {
        return this.f2837d;
    }

    public int c() {
        return this.f2836c;
    }

    public int d() {
        return this.f2834a;
    }
}
