package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.NetworkInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.squareup.picasso.u;
import java.io.IOException;
import okio.c0;

public abstract class z {

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final u.e f32411a;

        /* renamed from: b  reason: collision with root package name */
        private final Bitmap f32412b;

        /* renamed from: c  reason: collision with root package name */
        private final c0 f32413c;

        /* renamed from: d  reason: collision with root package name */
        private final int f32414d;

        public a(@NonNull Bitmap bitmap, @NonNull u.e eVar) {
            this((Bitmap) g0.e(bitmap, "bitmap == null"), (c0) null, eVar, 0);
        }

        @Nullable
        public Bitmap a() {
            return this.f32412b;
        }

        /* access modifiers changed from: package-private */
        public int b() {
            return this.f32414d;
        }

        @NonNull
        public u.e c() {
            return this.f32411a;
        }

        @Nullable
        public c0 d() {
            return this.f32413c;
        }

        public a(@NonNull c0 c0Var, @NonNull u.e eVar) {
            this((Bitmap) null, (c0) g0.e(c0Var, "source == null"), eVar, 0);
        }

        a(@Nullable Bitmap bitmap, @Nullable c0 c0Var, @NonNull u.e eVar, int i10) {
            if ((bitmap != null) != (c0Var == null ? false : true)) {
                this.f32412b = bitmap;
                this.f32413c = c0Var;
                this.f32411a = (u.e) g0.e(eVar, "loadedFrom == null");
                this.f32414d = i10;
                return;
            }
            throw new AssertionError();
        }
    }

    static void a(int i10, int i11, int i12, int i13, BitmapFactory.Options options, x xVar) {
        int i14;
        double floor;
        if (i13 > i11 || i12 > i10) {
            if (i11 == 0) {
                floor = Math.floor((double) (((float) i12) / ((float) i10)));
            } else if (i10 == 0) {
                floor = Math.floor((double) (((float) i13) / ((float) i11)));
            } else {
                int floor2 = (int) Math.floor((double) (((float) i13) / ((float) i11)));
                int floor3 = (int) Math.floor((double) (((float) i12) / ((float) i10)));
                if (xVar.f32372l) {
                    i14 = Math.max(floor2, floor3);
                } else {
                    i14 = Math.min(floor2, floor3);
                }
            }
            i14 = (int) floor;
        } else {
            i14 = 1;
        }
        options.inSampleSize = i14;
        options.inJustDecodeBounds = false;
    }

    static void b(int i10, int i11, BitmapFactory.Options options, x xVar) {
        a(i10, i11, options.outWidth, options.outHeight, options, xVar);
    }

    static BitmapFactory.Options d(x xVar) {
        boolean z10;
        boolean c10 = xVar.c();
        if (xVar.f32379s != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        BitmapFactory.Options options = null;
        if (c10 || z10 || xVar.f32378r) {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = c10;
            boolean z11 = xVar.f32378r;
            options.inInputShareable = z11;
            options.inPurgeable = z11;
            if (z10) {
                options.inPreferredConfig = xVar.f32379s;
            }
        }
        return options;
    }

    static boolean g(BitmapFactory.Options options) {
        return options != null && options.inJustDecodeBounds;
    }

    public abstract boolean c(x xVar);

    /* access modifiers changed from: package-private */
    public int e() {
        return 0;
    }

    @Nullable
    public abstract a f(x xVar, int i10) throws IOException;

    /* access modifiers changed from: package-private */
    public boolean h(boolean z10, NetworkInfo networkInfo) {
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean i() {
        return false;
    }
}
