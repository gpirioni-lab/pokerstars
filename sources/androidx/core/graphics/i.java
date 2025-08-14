package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.e;
import androidx.core.content.res.e;
import androidx.core.content.res.h;
import androidx.core.provider.g;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private static final o f4509a;

    /* renamed from: b  reason: collision with root package name */
    private static final e<String, Typeface> f4510b = new e<>(16);

    public static class a extends g.c {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private h.e f4511a;

        public a(@Nullable h.e eVar) {
            this.f4511a = eVar;
        }

        public void a(int i10) {
            h.e eVar = this.f4511a;
            if (eVar != null) {
                eVar.lambda$callbackFailAsync$1(i10);
            }
        }

        public void b(@NonNull Typeface typeface) {
            h.e eVar = this.f4511a;
            if (eVar != null) {
                eVar.lambda$callbackSuccessAsync$0(typeface);
            }
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            f4509a = new n();
        } else if (i10 >= 28) {
            f4509a = new m();
        } else if (i10 >= 26) {
            f4509a = new l();
        } else if (i10 < 24 || !k.j()) {
            f4509a = new j();
        } else {
            f4509a = new k();
        }
    }

    @NonNull
    public static Typeface a(@NonNull Context context, @Nullable Typeface typeface, int i10) {
        if (context != null) {
            return Typeface.create(typeface, i10);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    @Nullable
    public static Typeface b(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull g.b[] bVarArr, int i10) {
        return f4509a.b(context, cancellationSignal, bVarArr, i10);
    }

    @Nullable
    public static Typeface c(@NonNull Context context, @NonNull e.b bVar, @NonNull Resources resources, int i10, @Nullable String str, int i11, int i12, @Nullable h.e eVar, @Nullable Handler handler, boolean z10) {
        Typeface typeface;
        boolean z11;
        int i13;
        e.b bVar2 = bVar;
        h.e eVar2 = eVar;
        Handler handler2 = handler;
        if (bVar2 instanceof e.C0041e) {
            e.C0041e eVar3 = (e.C0041e) bVar2;
            Typeface g10 = g(eVar3.c());
            if (g10 != null) {
                if (eVar2 != null) {
                    eVar2.callbackSuccessAsync(g10, handler2);
                }
                return g10;
            }
            if (!z10 ? eVar2 != null : eVar3.a() != 0) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z10) {
                i13 = eVar3.d();
            } else {
                i13 = -1;
            }
            Context context2 = context;
            typeface = g.c(context2, eVar3.b(), i12, z11, i13, h.e.getHandler(handler), new a(eVar2));
            Resources resources2 = resources;
            int i14 = i12;
        } else {
            Context context3 = context;
            Resources resources3 = resources;
            typeface = f4509a.a(context, (e.c) bVar2, resources, i12);
            if (eVar2 != null) {
                if (typeface != null) {
                    eVar2.callbackSuccessAsync(typeface, handler2);
                } else {
                    eVar2.callbackFailAsync(-3, handler2);
                }
            }
        }
        if (typeface != null) {
            f4510b.put(e(resources, i10, str, i11, i12), typeface);
        }
        return typeface;
    }

    @Nullable
    public static Typeface d(@NonNull Context context, @NonNull Resources resources, int i10, String str, int i11, int i12) {
        Typeface d10 = f4509a.d(context, resources, i10, str, i12);
        if (d10 != null) {
            f4510b.put(e(resources, i10, str, i11, i12), d10);
        }
        return d10;
    }

    private static String e(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }

    @Nullable
    public static Typeface f(@NonNull Resources resources, int i10, @Nullable String str, int i11, int i12) {
        return f4510b.get(e(resources, i10, str, i11, i12));
    }

    private static Typeface g(@Nullable String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface create = Typeface.create(str, 0);
        Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
        if (create == null || create.equals(create2)) {
            return null;
        }
        return create;
    }
}
